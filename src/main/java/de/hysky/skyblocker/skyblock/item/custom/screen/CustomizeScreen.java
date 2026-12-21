package de.hysky.skyblocker.skyblock.item.custom.screen;

import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;

import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import org.apache.commons.lang3.function.Consumers;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.tabs.MenuTabBar;
import net.minecraft.client.gui.components.tabs.TabManager;
import net.minecraft.client.gui.components.tabs.TabNavigationBar;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.compatibility.CatharsisCompatibility;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.config.configs.GeneralConfig;
import de.hysky.skyblocker.mixins.accessors.AbstractContainerScreenAccessor;
import de.hysky.skyblocker.skyblock.item.custom.CustomArmorAnimatedDyes;
import de.hysky.skyblocker.skyblock.item.custom.CustomArmorTrims;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.scheduler.Scheduler;

public class CustomizeScreen extends Screen {
	static final Logger LOGGER = LogUtils.getLogger();
	static final Minecraft CLIENT = Minecraft.getInstance();

	private final @Nullable Screen previousScreen;
	private final Map<String, PreviousConfig> previousConfigs = new Object2ObjectOpenHashMap<>();

	private final TabManager tabManager = new TabManager(this::addRenderableWidget, this::removeWidget);
	private final boolean item;
	private TabNavigationBar tabNavigation;

	private final LinearLayout footerLayout = LinearLayout.horizontal().spacing(5);
	private ArmorTab armorTab;


	@Init
	public static void initThings() {
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, _) -> dispatcher.register(
				ClientCommands.literal(SkyblockerMod.NAMESPACE).then(ClientCommands.literal("custom").executes(Scheduler.queueOpenScreenCommand(() -> new CustomizeScreen(null, false))))
		));
		ScreenEvents.AFTER_INIT.register((_, screen, _, _) -> {
			if (Utils.isOnSkyblock() && SkyblockerConfigManager.get().uiAndVisuals.showCustomizeButton && screen instanceof InventoryScreen inventoryScreen && !CatharsisCompatibility.isGuiElementHidden("skyblocker:customizeButton")) {
				CustomizeButton button = new CustomizeButton(
						((AbstractContainerScreenAccessor) inventoryScreen).getX() + 63,
						((AbstractContainerScreenAccessor) inventoryScreen).getY() + 10
				);
				Screens.getWidgets(inventoryScreen).add(button);
				inventoryScreen.registerRecipeBookToggleCallback(() -> button.setPosition(
						((AbstractContainerScreenAccessor) inventoryScreen).getX() + 63,
						((AbstractContainerScreenAccessor) inventoryScreen).getY() + 10
				));
			}
		});
	}

	public CustomizeScreen(@Nullable Screen previousScreen, boolean item) {
		super((Math.random() < 0.01 ? Component.translatable("skyblocker.customization.titleSecret") : Component.translatable("skyblocker.customization.title")).withStyle(ChatFormatting.GRAY).withStyle(style -> style.withShadowColor(0)));
		this.previousScreen = previousScreen;
		this.item = item;
	}

	public void backupConfigs(ItemStack stack) {
		String uuid = stack.getUuid();
		if (uuid.isEmpty() || previousConfigs.containsKey(uuid)) return;
		GeneralConfig general = SkyblockerConfigManager.get().general;
		PreviousConfig previousConfig = new PreviousConfig(
				general.customArmorTrims.containsKey(uuid) ? Optional.of(general.customArmorTrims.get(uuid)) : Optional.empty(),
				general.customDyeColors.containsKey(uuid) ? OptionalInt.of(general.customDyeColors.getInt(uuid)) : OptionalInt.empty(),
				general.customAnimatedDyes.containsKey(uuid) ? Optional.of(general.customAnimatedDyes.get(uuid)) : Optional.empty(),
				general.customHelmetTextures.containsKey(uuid) ? Optional.of(general.customHelmetTextures.get(uuid)) : Optional.empty(),
				general.customItemNames.containsKey(uuid) ? Optional.of(general.customItemNames.get(uuid)) : Optional.empty(),
				general.customGlint.containsKey(uuid) ? Optional.of(general.customGlint.getBoolean(uuid)) : Optional.empty(),
				general.customItemModel.containsKey(uuid) ? Optional.of(general.customItemModel.get(uuid)) : Optional.empty(),
				general.customArmorModel.containsKey(uuid) ? Optional.of(general.customArmorModel.get(uuid)) : Optional.empty()
				);
		previousConfigs.put(uuid, previousConfig);
	}

	@Override
	public void tick() {
		armorTab.tick();
	}

	@Override
	protected void init() {
		super.init();

		armorTab = new ArmorTab(this);
		tabNavigation = MenuTabBar.builder(tabManager, width)
				.addTab(Component.translatable("skyblocker.customization.armor"), armorTab)
				.addTab(Component.translatable("skyblocker.customization.item"), new ItemTab(this))
				.build();
		int i = tabNavigation.getRectangle().bottom();
		tabNavigation.arrangeElements(width);
		tabManager.setTabArea(new ScreenRectangle(0, i, width, height - i - 30));
		tabNavigation.selectTab(item ? 1 : 0, false);
		addRenderableWidget(tabNavigation);

		addRenderableWidget(footerLayout.addChild(Button.builder(Component.translatable("gui.cancel"), _ -> cancel()).build()));
		addRenderableWidget(footerLayout.addChild(Button.builder(Component.translatable("gui.done"), _ -> onClose()).build()));
		footerLayout.arrangeElements();
		repositionElements();
	}

	@Override
	public void added() {
		super.added();
		if (armorTab != null) {
			armorTab.recreate();
		}
	}

	private void cancel() {
		SkyblockerConfigManager.updateOnly(config -> {
			previousConfigs.forEach((uuid, previousConfig) -> {
				previousConfig.armorTrimId().ifPresentOrElse(
						trim -> config.general.customArmorTrims.put(uuid, trim),
						() -> config.general.customArmorTrims.remove(uuid)
				);
				previousConfig.color().ifPresentOrElse(
						i -> config.general.customDyeColors.put(uuid, i),
						() -> config.general.customDyeColors.removeInt(uuid)
				);
				previousConfig.animatedDye().ifPresentOrElse(
						animatedDye -> config.general.customAnimatedDyes.put(uuid, animatedDye),
						() -> config.general.customAnimatedDyes.remove(uuid)
				);
				previousConfig.helmetTexture().ifPresentOrElse(
						tex -> config.general.customHelmetTextures.put(uuid, tex),
						() -> config.general.customHelmetTextures.remove(uuid)
				);
				previousConfig.itemName().ifPresentOrElse(
						text -> config.general.customItemNames.put(uuid, text),
						() -> config.general.customItemNames.remove(uuid)
				);
				previousConfig.glint().ifPresentOrElse(
						b -> config.general.customGlint.put(uuid, b.booleanValue()),
						() -> config.general.customGlint.removeBoolean(uuid)
				);
				previousConfig.itemModel().ifPresentOrElse(
						identifier -> config.general.customItemModel.put(uuid, identifier),
						() -> config.general.customItemModel.remove(uuid)
				);
				previousConfig.armorModel().ifPresentOrElse(
						identifier -> config.general.customArmorModel.put(uuid, identifier),
						() -> config.general.customArmorModel.remove(uuid)
				);
			});
		});
		onClose();
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
		boolean b = super.mouseClicked(click, doubled);
		if (!b) setFocused(null);
		return b;
	}

	@Override
	protected void repositionElements() {
		int i = tabNavigation.getRectangle().bottom();
		tabNavigation.arrangeElements(width);
		footerLayout.setPosition((width - footerLayout.getWidth()) / 2, height - footerLayout.getHeight() - 5);
		tabManager.setTabArea(new ScreenRectangle(0, i, width, footerLayout.getY() - i - 2));
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		super.extractRenderState(graphics);
		//context.drawCenteredTextWithShadow(textRenderer, getTitle(), this.width / 2, footerLayout.getY() + footerLayout.getHeight() + 2, Colors.WHITE);
	}

	@Override
	public boolean isPauseScreen() {
		return false;
	}

	@Override
	public void removed() {
		super.removed();
		armorTab.close();
		CustomArmorAnimatedDyes.cleanTrackers();
	}

	@Override
	public void onClose() {
		minecraft.gui.setScreen(previousScreen);
		SkyblockerConfigManager.update(Consumers.nop());
	}

	private record PreviousConfig(Optional<CustomArmorTrims.ArmorTrimId> armorTrimId,
								OptionalInt color,
								Optional<CustomArmorAnimatedDyes.AnimatedDye> animatedDye,
								Optional<String> helmetTexture,
								Optional<Component> itemName,
								Optional<Boolean> glint,
								Optional<Identifier> itemModel,
								Optional<Identifier> armorModel
								) {}

	private static class CustomizeButton extends AbstractWidget {
		// thanks to @yuflow
		private static final Identifier TEXTURE = SkyblockerMod.id("armor_customization_screen/button");

		private CustomizeButton(int x, int y) {
			super(x, y, 10, 10, Component.empty());
		}

		@Override
		protected void extractWidgetRenderState(GuiGraphicsExtractor graphics) {
			graphics.blitSprite(GuiPipeline.TEXTURED, TEXTURE, getX(), getY(), getWidth(), getHeight(), isHovered() ? 0xFFFAFA96 : 0x80FFFFFF);
			this.handleCursor(graphics);
		}

		@Override
		public void onClick(MouseButtonEvent click, boolean doubled) {
			CLIENT.gui.setScreen(new CustomizeScreen(CLIENT.gui.screen(), false));
		}

		@Override
		protected void updateWidgetNarration(NarrationElementOutput builder) {}
	}
}
