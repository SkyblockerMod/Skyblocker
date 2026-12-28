package de.hysky.skyblocker.skyblock.dungeon;

import java.util.Locale;
import java.util.Map;
import java.util.TreeSet;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.config.configs.DungeonsConfig;
import de.hysky.skyblocker.skyblock.dungeon.secrets.DungeonManager;
import de.hysky.skyblocker.utils.Constants;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.render.LevelRenderExtractionCallback;
import de.hysky.skyblocker.utils.render.primitive.PrimitiveCollector;
import de.hysky.skyblocker.utils.scheduler.MessageScheduler;

public class LividColor {
	private static final Map<Block, ChatFormatting> WOOL_TO_FORMATTING = Map.of(
			Blocks.WOOL.red(), ChatFormatting.RED,
			Blocks.WOOL.yellow(), ChatFormatting.YELLOW,
			Blocks.WOOL.lime(), ChatFormatting.GREEN,
			Blocks.WOOL.green(), ChatFormatting.DARK_GREEN,
			Blocks.WOOL.blue(), ChatFormatting.BLUE,
			Blocks.WOOL.magenta(), ChatFormatting.LIGHT_PURPLE,
			Blocks.WOOL.purple(), ChatFormatting.DARK_PURPLE,
			Blocks.WOOL.gray(), ChatFormatting.GRAY,
			Blocks.WOOL.white(), ChatFormatting.WHITE
	);
	private static final Map<String, ChatFormatting> LIVID_TO_FORMATTING = Map.of(
			"Hockey Livid", ChatFormatting.RED,
			"Arcade Livid", ChatFormatting.YELLOW,
			"Smile Livid", ChatFormatting.GREEN,
			"Frog Livid", ChatFormatting.DARK_GREEN,
			"Scream Livid", ChatFormatting.BLUE,
			"Crossed Livid", ChatFormatting.LIGHT_PURPLE,
			"Purple Livid", ChatFormatting.DARK_PURPLE,
			"Doctor Livid", ChatFormatting.GRAY,
			"Vendetta Livid", ChatFormatting.WHITE
	);
	private static final Supplier<DungeonsConfig.Livid> CONFIG = () -> SkyblockerConfigManager.get().dungeons.livid;
	private static ChatFormatting color = ChatFormatting.AQUA;
	private static Block lastColor = Blocks.AIR;

	private static boolean isInitialized = false;
	/**
	 * The correct livid may change color in M5, so we use the entity id to track the correct original livid.
	 */
	private static int correctLividId = 0;
	private static final IntSet INCORRECT_LIVID_ENTITY_IDS = new IntOpenHashSet();
	private static final long OFFSET_DURATION = 2000;
	private static long toggleTime = 0;

	@Init
	public static void init() {
		ClientPlayConnectionEvents.JOIN.register((_, _, _) -> LividColor.reset());
		LevelRenderExtractionCallback.EVENT.register(LividColor::update);
	}

	private static void update(PrimitiveCollector collector) {
		DungeonsConfig.Livid config = SkyblockerConfigManager.get().dungeons.livid;
		if (!(config.enableLividColorText || config.enableLividColorTitle || config.enableLividColorGlow || config.enableLividColorBoundingBox || config.hideIncorrectLivids)) return;

		Minecraft client = Minecraft.getInstance();

		if (!(Utils.isInDungeons() && DungeonManager.isInBoss() && client.player != null && client.level != null)) return;

		Block currentColor = client.level.getBlockState(new BlockPos(5, 110, 42)).getBlock();
		if (!WOOL_TO_FORMATTING.containsKey(currentColor)) return;
		if (currentColor.equals(lastColor)) {
			// Retry if the correct livid wasn't loaded yet
			if (correctLividId == 0) findCorrectLivid(client.level);
			return;
		}

		if (!isInitialized && client.player.hasEffect(MobEffects.BLINDNESS)) {
			toggleTime = System.currentTimeMillis();
			isInitialized = true;
		} else if (isInitialized && System.currentTimeMillis() - toggleTime >= OFFSET_DURATION) {
			onLividColorFound(client, currentColor);
			if (correctLividId == 0) findCorrectLivid(client.level);
			lastColor = currentColor;
		}

	}

	private static void findCorrectLivid(ClientLevel level) {
		String lividName = LIVID_TO_FORMATTING.entrySet().stream()
				.filter(entry -> entry.getValue() == color)
				.map(Map.Entry::getKey)
				.findFirst()
				.orElse("unknown");
		level.players().stream()
				.filter(entity -> entity.getName().getString().equals(lividName))
				.findFirst()
				.ifPresent(entity -> {
					correctLividId = entity.getId();
					groupIncorrectLivids(level);
				});
	}

	/**
	 * Name tags are separate armor stands spawned after their livid, so each belongs to the livid with the closest lower entity id.
	 */
	private static void groupIncorrectLivids(ClientLevel level) {
		TreeSet<Integer> lividIds = level.players().stream()
				.filter(player -> LIVID_TO_FORMATTING.containsKey(player.getName().getString()))
				.map(Entity::getId)
				.collect(Collectors.toCollection(TreeSet::new));

		for (Entity entity : level.entitiesForRendering()) {
			if (!lividIds.contains(entity.getId()) && !isLividNameTag(entity)) continue;
			Integer lividId = lividIds.floor(entity.getId());
			if (lividId != null && lividId != correctLividId) INCORRECT_LIVID_ENTITY_IDS.add(entity.getId());
		}
	}

	private static boolean isLividNameTag(Entity entity) {
		if (!(entity instanceof ArmorStand && entity.getCustomName() instanceof Component customName)) return false;
		String name = ChatFormatting.stripFormatting(customName.getString()).trim();
		return name.equals("BOSS") || name.contains("Livid ");
	}

	private static void onLividColorFound(Minecraft client, Block color) {
		LividColor.color = WOOL_TO_FORMATTING.get(color);
		String colorString = BuiltInRegistries.BLOCK.getKey(color).getPath();
		colorString = colorString.substring(0, colorString.length() - 5).toUpperCase(Locale.ENGLISH);
		Component message = Component.literal(CONFIG.get().lividColorText.replaceAll("\\[color]", colorString)).withStyle(LividColor.color);
		if (CONFIG.get().enableLividColorText) {
			MessageScheduler.INSTANCE.sendMessageAfterCooldown("/pc " + Constants.PREFIX.get().append(message).getString(), true);
		}
		if (CONFIG.get().enableLividColorTitle) {
			client.gui.hud.resetTitleTimes();
			client.gui.hud.setTitle(message);
		}
	}

	public static boolean allowGlow() {
		return !SkyblockerConfigManager.get().dungeons.livid.enableLividColorGlow || !DungeonManager.getBoss().isFloor(5);
	}

	public static boolean shouldGlow(String name) {
		return SkyblockerConfigManager.get().dungeons.livid.enableLividColorGlow && color == LIVID_TO_FORMATTING.get(name);
	}

	public static boolean shouldDrawBoundingBox(String name) {
		return SkyblockerConfigManager.get().dungeons.livid.enableLividColorBoundingBox && color == LIVID_TO_FORMATTING.get(name);
	}

	public static boolean shouldHide(Entity entity) {
		return SkyblockerConfigManager.get().dungeons.livid.hideIncorrectLivids
				&& INCORRECT_LIVID_ENTITY_IDS.contains(entity.getId())
				// Show everything if the tracked livid is gone or no longer matches the color, so the real boss is never hidden
				&& entity.level().getEntity(correctLividId) instanceof Player correctLivid
				&& LIVID_TO_FORMATTING.get(correctLivid.getName().getString()) == color;
	}

	@SuppressWarnings("DataFlowIssue")
	public static int getGlowColor(String name) {
		if (SkyblockerConfigManager.get().dungeons.livid.enableSolidColor) return SkyblockerConfigManager.get().dungeons.livid.customColor.getRGB();
		if (LIVID_TO_FORMATTING.containsKey(name)) return TextColor.fromLegacyFormat(LIVID_TO_FORMATTING.get(name)).getValue();
		return TextColor.WHITE.getValue();
	}

	public static int getCorrectLividId() {
		return correctLividId;
	}

	private static void reset() {
		lastColor = Blocks.AIR;
		toggleTime = 0;
		isInitialized = false;
		correctLividId = 0;
		INCORRECT_LIVID_ENTITY_IDS.clear();
		color = ChatFormatting.AQUA;
	}
}
