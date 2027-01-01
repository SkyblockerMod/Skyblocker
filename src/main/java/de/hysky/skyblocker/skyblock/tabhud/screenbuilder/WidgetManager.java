package de.hysky.skyblocker.skyblock.tabhud.screenbuilder;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.Window;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import org.joml.Matrix3x2fStack;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringRepresentable;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.config.backup.ConfigBackupManager;
import de.hysky.skyblocker.config.datafixer.ConfigDataFixer;
import de.hysky.skyblocker.skyblock.foraging.galatea.SweepDetailsHudWidget;
import de.hysky.skyblocker.skyblock.tabhud.TabHud;
import de.hysky.skyblocker.skyblock.tabhud.config.OtherOptionsScreen;
import de.hysky.skyblocker.skyblock.tabhud.config.WidgetsConfigurationScreen;
import de.hysky.skyblocker.skyblock.tabhud.screenbuilder.pipeline.PositionRule;
import de.hysky.skyblocker.skyblock.tabhud.util.PlayerListManager;
import de.hysky.skyblocker.skyblock.tabhud.widget.DungeonPlayerWidget;
import de.hysky.skyblocker.skyblock.tabhud.widget.HudWidget;
import de.hysky.skyblocker.skyblock.tabhud.widget.PlaceholderWidget;
import de.hysky.skyblocker.utils.CodecUtils;
import de.hysky.skyblocker.utils.Location;
import de.hysky.skyblocker.utils.ScreenUtils;
import de.hysky.skyblocker.utils.Utils;

/**
 * Pretty much the entry point for anything widget related. Decides which screen should be rendered.
 */
public class WidgetManager {
	@SuppressWarnings("deprecation")
	public static final Set<Location> ALLOWED_LOCATIONS = Collections.unmodifiableSet(EnumSet.complementOf(EnumSet.of(Location.UNKNOWN, Location.BLAZING_FORTRESS)));
	public static final Logger LOGGER = LogUtils.getLogger();
	private static final Identifier FANCY_TAB_HUD = SkyblockerMod.id("fancy_tab_hud");
	private static final Identifier FANCY_TAB = SkyblockerMod.id("fancy_tab");

	private static final int DEFAULTS_VERSION = 2;
	private static final String DEFAULTS_VERSION_KEY = "_defaults_version";
	public static final Path FILE = SkyblockerMod.CONFIG_DIR.resolve("hud_widgets.json");

	public static final ScreenBuilder SCREEN_BUILDER = new ScreenBuilder();

	private static Config CONFIG = new Config();

	public static final Map<String, HudWidget> WIDGET_INSTANCES = new HashMap<>();

	private static boolean hasFancyTab = false;

	public static ScreenConfig getScreenConfig(Location screenId) {
		return CONFIG.screenConfigs().computeIfAbsent(screenId, _ -> new ScreenConfig());
	}

	public static CopyTracker getCopyTracker() {
		return CONFIG.copyTracker();
	}

	public static boolean hasFancyTab() {
		return hasFancyTab;
	}

	public static HudWidget getWidgetOrPlaceholder(String id) {
		return WIDGET_INSTANCES.computeIfAbsent(id, PlaceholderWidget::new);
	}

	public static boolean isWidgetInCurrentScreen(HudWidget widget) {
		return SCREEN_BUILDER.contains(widget);
	}

	public static boolean isWidgetInCurrentLayer(HudWidget widget) {
		return currentLayer != null && SCREEN_BUILDER.get(currentLayer).contains(widget);
	}

	public static List<HudWidget> getWidgetsAvailableIn(Location location) {
		return WIDGET_INSTANCES.values().stream().filter(w -> w.getInformation().available().test(location)).toList();
	}

	private static @Nullable Location currentLocation;
	private static @Nullable ScreenLayer currentLayer;

	// we probably want this to run pretty early?
	@Init(priority = -1)
	public static void init() {
		ClientLifecycleEvents.CLIENT_STARTED.register(_ -> {

			instantiateWidgets();
			for (int i = 1; i < 6; i++) {
				DungeonPlayerWidget widget = new DungeonPlayerWidget(i);
				addWidgetInstance(widget);
			}
			loadConfig();

			PlayerListManager.registerTabListener(WidgetManager::onPlayerListUpdate);
		});

		ClientLifecycleEvents.CLIENT_STOPPING.register(_ -> saveConfig());

		// Renders the hud (always on screen) widgets.
		HudElementRegistry.attachElementBefore(VanillaHudElements.DEMO_TIMER, FANCY_TAB_HUD, (context, _) -> extractRenderState(context, true));
		// Renders the tab widgets
		HudElementRegistry.attachElementBefore(VanillaHudElements.PLAYER_LIST, FANCY_TAB, (context, _) -> extractRenderState(context, false));
	}

	private static void extractRenderState(GuiGraphicsExtractor context, boolean hud) {
		if (!Utils.isOnSkyblock()) return;
		Minecraft client = Minecraft.getInstance();

		Screen screen = ScreenUtils.getUnderlyingScreen(client.gui.screen());
		if (screen instanceof WidgetsConfigurationScreen || screen instanceof OtherOptionsScreen) return;
		Window window = client.getWindow();
		float scale = SkyblockerConfigManager.get().uiAndVisuals.tabHud.tabHudScale / 100f;
		Matrix3x2fStack matrices = context.pose();
		matrices.pushMatrix();
		matrices.scale(scale, scale);
		WidgetManager.extractRenderState(context, (int) (window.getGuiScaledWidth() / scale), (int) (window.getGuiScaledHeight() / scale), hud);
		matrices.popMatrix();
	}

	public static void onPlayerListUpdate() {
		boolean fancyTab = SkyblockerConfigManager.get().uiAndVisuals.tabHud.tabHudEnabled;
		if (!fancyTab && hasFancyTab) {
			SCREEN_BUILDER.clearFancyTab();
			hasFancyTab = false;
		} else if (fancyTab) {
			SCREEN_BUILDER.updateFancyTab();
			hasFancyTab = true;
		}
	}

	/**
	 * Top level render method.
	 * Renders the appropriate LayerBuilder with the screen's dimensions and updates it when its LayerConfig is changed.
	 *
	 * @param hud true to only render the hud (always on screen) widgets, false to only render the tab widgets.
	 */
	private static void extractRenderState(GuiGraphicsExtractor context, int w, int h, boolean hud) {
		Minecraft client = Minecraft.getInstance();
		ScreenLayer layer;
		// Figure out which layer should be used
		if (client.options.keyPlayerList.isDown()) {
			if (hud || TabHud.shouldRenderVanilla()) return;
			if (TabHud.toggleSecondary.isDown()) {
				layer = ScreenLayer.SECONDARY_TAB;
			} else {
				layer = ScreenLayer.MAIN_TAB;
			}
		} else if (hud) {
			layer = ScreenLayer.HUD;
		} else return;

		Location location = Utils.getLocation();

		if (currentLocation != location) {
			currentLocation = location;
			SCREEN_BUILDER.setConfig(getScreenConfig(currentLocation));
			currentLayer = null; // force second condition to trigger
		}
		if (currentLayer != layer) {
			currentLayer = layer;
			SCREEN_BUILDER.get(layer).update();
		}
		SCREEN_BUILDER.get(currentLayer).extractRenderStates(context, w, h, false);
	}

	public static void loadConfig() {
		AtomicReference<@Nullable String> error = new AtomicReference<>();
		try (BufferedReader reader = Files.newBufferedReader(FILE)) {
			JsonElement input = JsonParser.parseReader(reader);
			int prevVersion = input.getAsJsonObject().has("version") ? input.getAsJsonObject().get("version").getAsInt() : 1;

			CONFIG = Config.DATA_FIXING_CODEC.decode(JsonOps.INSTANCE, input).resultOrPartial(error::set).orElseThrow().getFirst();
			if (error.get() != null) { // separate it to not run when the config fully cannot load
				LOGGER.error("[Skyblocker] Failed to load part of the HUD config", new RuntimeException(error.get()));
				showErrorToast();
				ConfigBackupManager.backupConfig(ConfigBackupManager.ConfigType.HUD_WIDGETS);
			}
			// Backup if version is different
			if (CONFIG.version != prevVersion) {
				ConfigBackupManager.backupConfig(ConfigBackupManager.ConfigType.HUD_WIDGETS);
			}
			// Do not fill defaults if migrating from old config
			if (CONFIG.defaultsVersion > 0) {
				fillDefaultConfig(CONFIG.defaultsVersion);
			}
			// clean up widgets that are in islands they shouldn't be in
			for (Map.Entry<Location, ScreenConfig> entry : CONFIG.screenConfigs.entrySet()) {
				entry.getValue().allLayers().forEach(layer -> layer.widgets().keySet().removeIf(id -> WIDGET_INSTANCES.containsKey(id) && !WIDGET_INSTANCES.get(id).getInformation().available().test(entry.getKey())));
			}
			// clean up widgets that are parented to a widget that isn't the layer
			CONFIG.screenConfigs.values().stream().flatMap(ScreenConfig::allLayers).map(LayerConfig::widgets).forEach(map -> {
				for (Map.Entry<String, WidgetConfig> entry : map.entrySet()) {
					Optional<PositionRule> position = entry.getValue().position();
					if (position.isEmpty()) continue;
					if (position.get().parent().isPresent() && !map.containsKey(position.get().parent().get())) {
						entry.setValue(entry.getValue().withPosition(rule -> rule.withParent(null)));
					}
				}
			});
		} catch (NoSuchFileException _) {
			// Fill default config
			fillDefaultConfig(0);
		} catch (Exception e) {
			LOGGER.error("[Skyblocker] Failed to HUD load config: {}", error.get(), e);
			showErrorToast();
			ConfigBackupManager.backupConfig(ConfigBackupManager.ConfigType.HUD_WIDGETS);
		}
	}

	private static void showErrorToast() {
		SystemToast.add(Minecraft.getInstance().gui.toastManager(), new SystemToast.SystemToastId(), Component.literal("Error reading Skyblocker HUD Config"), Component.literal("Check your logs!"));
	}

	/**
	 * When adding something do not forget to bump {@link WidgetManager#DEFAULTS_VERSION}!
	 */
	private static void fillDefaultConfig(int comingFromVersion) {
		EditableScreenBuilder editableScreenBuilder = new EditableScreenBuilder();
		LayerBuilderEditor hud = editableScreenBuilder.getEditor(ScreenLayer.HUD);
		if (comingFromVersion < 1) {
			// Mining related stuff
			HudWidget commissions = getWidgetOrPlaceholder("commissions");
			HudWidget powders = getWidgetOrPlaceholder("powders");
			EnumSet<Location> miningLocations = EnumSet.of(Location.CRYSTAL_HOLLOWS, Location.DWARVEN_MINES, Location.GLACITE_MINESHAFTS);
			getCopyTracker().hud().getOrCreate(commissions.getInternalID()).group(miningLocations);
			getCopyTracker().hud().getOrCreate(powders.getInternalID()).group(miningLocations);

			PositionRule commsRule = new PositionRule(
					Optional.empty(),
					new PositionRule.Point(PositionRule.VerticalPoint.BOTTOM, PositionRule.HorizontalPoint.LEFT),
					new PositionRule.Point(PositionRule.VerticalPoint.TOP, PositionRule.HorizontalPoint.LEFT),
					5,
					5
			);
			PositionRule powderRule = new PositionRule(
					"commissions",
					new PositionRule.Point(PositionRule.VerticalPoint.BOTTOM, PositionRule.HorizontalPoint.LEFT),
					new PositionRule.Point(PositionRule.VerticalPoint.TOP, PositionRule.HorizontalPoint.LEFT),
					0,
					2
			);
			editableScreenBuilder.setConfig(getScreenConfig(Location.DWARVEN_MINES));
			hud.add(commissions, commsRule);
			hud.add(powders, powderRule);
			hud.serializeConfig();


			editableScreenBuilder.setConfig(getScreenConfig(Location.CRYSTAL_HOLLOWS));
			hud.add(commissions, commsRule);
			hud.add(powders, powderRule);
			hud.add(getWidgetOrPlaceholder("hud_crystals"), new PositionRule(
					Optional.empty(),
					new PositionRule.Point(PositionRule.VerticalPoint.TOP, PositionRule.HorizontalPoint.RIGHT),
					new PositionRule.Point(PositionRule.VerticalPoint.TOP, PositionRule.HorizontalPoint.RIGHT),
					-5,
					-5
			));
			hud.serializeConfig();

			editableScreenBuilder.setConfig(getScreenConfig(Location.GLACITE_MINESHAFTS));
			hud.add(commissions, commsRule);
			hud.add(powders, powderRule);
			hud.serializeConfig();

			// Sweep details
			HudWidget sweepDetails = getWidgetOrPlaceholder("sweep_details");
			for (Location location : SweepDetailsHudWidget.LOCATIONS) {
				editableScreenBuilder.setConfig(getScreenConfig(location));
				hud.add(sweepDetails);
				hud.serializeConfig();
			}
			getCopyTracker().hud().getOrCreate(sweepDetails.getInternalID()).group(SweepDetailsHudWidget.LOCATIONS);

			// Galatea
			editableScreenBuilder.setConfig(getScreenConfig(Location.GALATEA));
			hud.add(getWidgetOrPlaceholder("hud_treeprogress"), new PositionRule(
					"sweep_details",
					new PositionRule.Point(PositionRule.VerticalPoint.BOTTOM, PositionRule.HorizontalPoint.LEFT),
					new PositionRule.Point(PositionRule.VerticalPoint.TOP, PositionRule.HorizontalPoint.LEFT),
					0,
					2
			));
			hud.serializeConfig();

			// Garden
			editableScreenBuilder.setConfig(getScreenConfig(Location.GARDEN));
			hud.add(getWidgetOrPlaceholder("hud_farming"));
			hud.serializeConfig();

			// The end
			editableScreenBuilder.setConfig(getScreenConfig(Location.THE_END));
			hud.add(getWidgetOrPlaceholder("hud_end"));
			hud.serializeConfig();

			editableScreenBuilder.setConfig(getScreenConfig(Location.DUNGEON));
			hud.add(getWidgetOrPlaceholder("dungeon_splits"), new PositionRule(
					Optional.empty(),
					new PositionRule.Point(PositionRule.VerticalPoint.CENTER, PositionRule.HorizontalPoint.LEFT),
					new PositionRule.Point(PositionRule.VerticalPoint.CENTER, PositionRule.HorizontalPoint.LEFT),
					5,
					0)
			);
			hud.serializeConfig();
		}
		if (comingFromVersion < 2) {
			// Safari
			editableScreenBuilder.setConfig(getScreenConfig(Location.SAFARI));
			hud.add(getWidgetOrPlaceholder("hud_critters"));
			hud.serializeConfig();
		}
	}

	public static void removeAll() {
		CONFIG.screenConfigs().values().stream().flatMap(ScreenConfig::allLayers).map(LayerConfig::widgets).forEach(Map::clear);
		CONFIG.copyTracker().hud().map().clear();
		CONFIG.copyTracker().tab().map().clear();
		CONFIG.copyTracker().secondaryTab().map().clear();
		if (currentLayer != null) SCREEN_BUILDER.get(currentLayer).update();
	}

	public static void saveConfig() {
		try (BufferedWriter writer = Files.newBufferedWriter(FILE)) {
			SkyblockerMod.GSON.toJson(Config.DATA_FIXING_CODEC.encodeStart(JsonOps.INSTANCE, CONFIG).getOrThrow(), writer);
			LOGGER.info("[Skyblocker] Saved hud widget config");
		} catch (IOException e) {
			LOGGER.error("[Skyblocker] Failed to save hud widget config", e);
		}
	}


	/**
	 * Filled at compile item with ASM.
	 * Do not fill this method or change the signature unless you know what you're doing
	 */
	private static void instantiateWidgets() {}

	/**
	 * Called by the ASM generated code to add a widget instance to the map.
	 * Do not change the signature unless you know what you're doing.
	 */
	public static void addWidgetInstance(HudWidget widget) {
		HudWidget put = WIDGET_INSTANCES.put(widget.getInternalID(), widget);
		if (put != null && !(put instanceof PlaceholderWidget)) LOGGER.warn("[Skyblocker] Duplicate hud widget found: {}", widget);
		if (currentLayer != null && Minecraft.getInstance().level != null) SCREEN_BUILDER.get(currentLayer).update();
	}

	public enum ScreenLayer implements StringRepresentable {
		MAIN_TAB,
		SECONDARY_TAB,
		HUD;

		public static final Codec<ScreenLayer> CODEC = StringRepresentable.fromEnum(ScreenLayer::values);

		@Override
		public String toString() {
			return switch (this) {
				case MAIN_TAB -> "Main Tab";
				case SECONDARY_TAB -> "Secondary Tab";
				case HUD -> "HUD";
			};
		}

		@Override
		public String getSerializedName() {
			return name().toLowerCase(Locale.ENGLISH);
		}
	}

	public record Config(Map<Location, ScreenConfig> screenConfigs, CopyTracker copyTracker, int version, int defaultsVersion) {
		public static final Codec<Config> CODEC = RecordCodecBuilder.create(instance -> instance.group(
				CodecUtils.mutableOptional(Codec.unboundedMap(Location.CODEC, ScreenConfig.CODEC).fieldOf("configs"), Object2ObjectOpenHashMap::new).forGetter(Config::screenConfigs),
				CopyTracker.CODEC.fieldOf("copies").forGetter(Config::copyTracker),
				Codec.INT.fieldOf("version").forGetter(Config::version),
				Codec.INT.optionalFieldOf(DEFAULTS_VERSION_KEY, 0).forGetter(_ -> DEFAULTS_VERSION)
		).apply(instance, Config::new));
		public static final Codec<Config> DATA_FIXING_CODEC = ConfigDataFixer.createDataFixingCodec(ConfigDataFixer.HUD_WIDGETS_TYPE, CODEC);

		public Config() {
			this(new Object2ObjectOpenHashMap<>(), new CopyTracker(), 0, 0);
		}
	}
}
