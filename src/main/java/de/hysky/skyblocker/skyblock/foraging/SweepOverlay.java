package de.hysky.skyblocker.skyblock.foraging;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.jetbrains.annotations.VisibleForTesting;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.BlockItemTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.item.ItemCooldowns;
import de.hysky.skyblocker.skyblock.tabhud.util.PlayerListManager;
import de.hysky.skyblocker.utils.BlockPosSet;
import de.hysky.skyblocker.utils.Constants;
import de.hysky.skyblocker.utils.SkyBlockIcons;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.render.LevelRenderExtractionCallback;
import de.hysky.skyblocker.utils.render.primitive.PrimitiveCollector;

public class SweepOverlay {
	private static final Logger LOGGER = LoggerFactory.getLogger(SweepOverlay.class);
	private static final Minecraft CLIENT = Minecraft.getInstance();
	private static float[] colorComponents = new float[4];
	private static final int MAX_BASIC_WOOD_CUT = 36;
	private static final Pattern SWEEP_VALUE_PATTERN = Pattern.compile(String.format("Sweep:\\s*(?:[∮%s])*(\\d+)", SkyBlockIcons.SWEEP));
	private static boolean sweepStatNoticeShown = false;
	private static final Set<String> VALID_AXES = Set.of(
			"JUNGLE_AXE", "TREECAPITATOR_AXE", "FIG_AXE", "FIGSTONE_AXE", "HELIX_CHOPPER",
			"ROOKIE_AXE", "PROMISING_AXE", "SWEET_AXE", "EFFICIENT_AXE"
	);
	private static final Set<String> THROWABLE_AXES = Set.of(
			"JUNGLE_AXE", "TREECAPITATOR_AXE", "FIG_AXE", "FIGSTONE_AXE", "HELIX_CHOPPER"
	);

	private static final BlockPos[] NEIGHBOR_OFFSETS = {
			new BlockPos(-1, -1, -1), new BlockPos(-1, -1, 0), new BlockPos(-1, -1, 1),
			new BlockPos(-1, 0, -1), new BlockPos(-1, 0, 0), new BlockPos(-1, 0, 1),
			new BlockPos(-1, 1, -1), new BlockPos(-1, 1, 0), new BlockPos(-1, 1, 1),

			new BlockPos(0, -1, -1), new BlockPos(0, -1, 0), new BlockPos(0, -1, 1),
			new BlockPos(0, 0, -1), new BlockPos(0, 0, 1),
			new BlockPos(0, 1, -1), new BlockPos(0, 1, 0), new BlockPos(0, 1, 1),

			new BlockPos(1, -1, -1), new BlockPos(1, -1, 0), new BlockPos(1, -1, 1),
			new BlockPos(1, 0, -1), new BlockPos(1, 0, 0), new BlockPos(1, 0, 1),
			new BlockPos(1, 1, -1), new BlockPos(1, 1, 0), new BlockPos(1, 1, 1)
	};

	private static final Map<Block, Float> TOUGHNESS_MAP = Map.of(
			Blocks.STRIPPED_SPRUCE_LOG, 10f,
			Blocks.STRIPPED_SPRUCE_WOOD, 10f,
			Blocks.MANGROVE_LOG, 50f,
			Blocks.MANGROVE_WOOD, 50f,
			Blocks.STRIPPED_BIRCH_LOG, 150f,
			Blocks.STRIPPED_BIRCH_WOOD, 150f,
			Blocks.STRIPPED_MANGROVE_LOG, 150f,
			Blocks.STRIPPED_MANGROVE_WOOD, 150f
	);
	@VisibleForTesting
	protected static final Map<String, List<Integer>> REQUIRED_SWEEP_VALUES = Map.ofEntries(
			Map.entry("FIG", List.of(7, 9, 11, 16, 21, 26, 34, 42, 50, 62, 74, 86, 102, 118, 134, 154, 174, 194, 214, 234)),
			Map.entry("MANGROVE", List.of(50, 55, 60, 75, 90, 105, 130, 155, 180, 230, 280, 330, 405, 480, 555, 655, 755, 855, 955, 1055)),
			Map.entry("HELIX", List.of(150, 160, 170, 200, 230, 260, 320, 380, 440, 540, 640, 740, 890, 1040, 1190, 1390, 1590, 1790, 1990, 2190))
			);

	@Init
	public static void init() {
		configCallback(SkyblockerConfigManager.get().foraging.sweepOverlay.sweepOverlayColor);
		LevelRenderExtractionCallback.EVENT.register(SweepOverlay::extractRendering);
	}

	public static boolean isValidAxe(ItemStack itemStack) {
		return VALID_AXES.contains(itemStack.getSkyblockId());
	}

	private static boolean isValidLocation() {
		return Utils.isInForagingIsland() || Utils.isInHub() || Utils.isInPrivateIsland();
	}

	/**
	 * Entry point from the world renderer. Displays colored boxes around
	 * logs that will be destroyed when sweeping.
	 * <p>
	 * If a throwable axe is equipped and the "Thrown Ability Overlay" option
	 * is enabled, a ray trace up to 50 blocks is performed to highlight logs
	 * at the target point. This ray-cast overlay is skipped while the axe's
	 * ability is on cooldown.
	 */
	private static void extractRendering(PrimitiveCollector collector) {
		var config = SkyblockerConfigManager.get().foraging.sweepOverlay;
		if (!isValidLocation() || !config.enableSweepOverlay || CLIENT.player == null || CLIENT.level == null) {
			return;
		}

		ItemStack heldItem = CLIENT.player.getMainHandItem();
		String itemId = heldItem.getSkyblockId();
		boolean isValidAxe = VALID_AXES.contains(itemId);
		boolean isThrowableAxe = THROWABLE_AXES.contains(itemId);
		if (!isValidAxe && !isThrowableAxe) {
			return;
		}

		BlockHitResult blockHitResult = null;
		boolean isThrown = false;

		if (isValidAxe && CLIENT.hitResult != null && CLIENT.hitResult.getType() == HitResult.Type.BLOCK
				&& CLIENT.hitResult instanceof BlockHitResult hitResult) {
			blockHitResult = hitResult;
		} else if (isThrowableAxe && config.enableThrownAbilityOverlay && !ItemCooldowns.isOnCooldown(heldItem)) {
			// Cast a ray up to 50 blocks for throwable axes
			Vec3 start = CLIENT.player.getEyePosition(1.0f);
			Vec3 look = CLIENT.player.getViewVector(1.0f);
			double lookPitch = CLIENT.player.getXRot();
			HitResult hitResult = thrownAxe(start, look, lookPitch, 50);
			if (hitResult != null && hitResult.getType() == HitResult.Type.BLOCK && hitResult instanceof BlockHitResult rayHitResult) {
				blockHitResult = rayHitResult;
				isThrown = true;
			}
		}

		if (blockHitResult != null) {
			BlockState state = CLIENT.level.getBlockState(blockHitResult.getBlockPos());
			if (isLog(state)) {
				submitConnectedLogs(collector, blockHitResult, state, isThrown);
			}
		}
	}

	/**
	 * Predict where a throwing axe is going to hit when thrown given the starting variables. Taking gravity into account.
	 *
	 * @param start       start position
	 * @param look        direction vector
	 * @param lookPitch   throwing pitch
	 * @param maxDistance maximum search distance
	 * @return hit result when found wood else null
	 */
	private static @Nullable BlockHitResult thrownAxe(Vec3 start, Vec3 look, Double lookPitch, int maxDistance) {
		if (CLIENT.level == null) return null;
		int max_distance = maxDistance;
		for (int i = 0; i < max_distance; i++) {
			Vec3 pos = start.add(look.scale(i));
			//add gravity
			double angle = Math.abs(lookPitch / 90);
			double gravity = ((1 - angle) * (2.65 + 2.51827 * angle - 2.43475 * Math.pow(angle, 2) + 1.22748 * Math.pow(angle, 3))) / 1000;

			pos = pos.subtract(0, gravity * Math.pow(i, 2), 0);
			BlockPos block = BlockPos.containing(pos);
			BlockState state = CLIENT.level.getBlockState(block);
			if (isLog(state)) {
				return new BlockHitResult(pos, Direction.DOWN, block, false);
			}
		}
		//if no hits return null
		return null;
	}

	/**
	 * Checks if a block is a log or wood type that can be chopped.
	 *
	 * @param state the block to check
	 * @return true if the block is a valid log or wood type
	 */
	private static boolean isLog(BlockState state) {
		if (Utils.isInGalatea()) {
			return isFigLog(state) || isMangroveLog(state);
		} else if (Utils.isInTorrhusCanyon()) {
			return isHelixLog(state);
		} else if (Utils.isInHub()) {
			return state.is(Blocks.OAK_LOG) || state.is(Blocks.OAK_WOOD);
		}

		return state.is(BlockTags.LOGS);
	}

	private static boolean isFigLog(BlockState state) {
		return state.is(Blocks.STRIPPED_SPRUCE_LOG) || state.is(Blocks.STRIPPED_SPRUCE_WOOD);
	}

	private static boolean isMangroveLog(BlockState state) {
		return state.is(Blocks.MANGROVE_LOG) || state.is(Blocks.MANGROVE_WOOD);
	}

	private static boolean isHelixLog(BlockState state) {
		return state.is(Blocks.STRIPPED_BIRCH_LOG) || state.is(Blocks.STRIPPED_BIRCH_WOOD) || state.is(Blocks.STRIPPED_MANGROVE_LOG) || state.is(Blocks.STRIPPED_MANGROVE_WOOD);
	}

	/// Checks if the {@code destination} block should be chopped based on the {@code source} block.
	///
	/// With Helix Trees you only chop one colour of wood at a time so this is needed to prevent
	/// the overlay from highlighting the wrong colour of wood.
	private static boolean shouldBeChopped(BlockState source, BlockState destination) {
		if (Utils.isInTorrhusCanyon()) {
			// These tags include non-stripped logs but it doesn't matter since at this point
			// we have already checked for whether they are stripped in #isLog
			TagKey<Block> birchLogs = BlockItemTags.BIRCH_LOGS.block();
			TagKey<Block> mangroveLogs = BlockItemTags.MANGROVE_LOGS.block();

			return (source.is(birchLogs) && destination.is(birchLogs)) || (source.is(mangroveLogs) && destination.is(mangroveLogs));
		}

		return true;
	}

	/**
	 * Retrieves the player's Sweep stat.
	 * <p>
	 * The value is parsed from the tab list when available. If it cannot be
	 * found, an informational chat message is sent once asking the player to
	 * update their tab list using <code>/tablist</code>.
	 *
	 * @return the Sweep stat as a float
	 */
	private static float getSweepStat() {
		if (CLIENT.player == null) {
			return 0.0f;
		}
		if (!PlayerListManager.isPlayerListLoaded()) return 0.0f;

		List<String> playerList = PlayerListManager.getPlayerStringList();
		for (String entry : playerList) {
			Matcher matcher = SWEEP_VALUE_PATTERN.matcher(entry);
			if (matcher.find()) {
				try {
					return Float.parseFloat(matcher.group(1));
				} catch (NumberFormatException e) {
					LOGGER.warn("Failed to parse Sweep stat from tab list: {}. Error: {}", entry, e.getMessage());
				}
			}
		}
		if (!sweepStatNoticeShown && Utils.isInForagingIsland() && CLIENT.player != null) {
			CLIENT.player.sendSystemMessage(Constants.PREFIX.get().append(
					Component.translatable("skyblocker.config.foraging.sweepOverlay.sweepStatMissingMessage")
							.withStyle(ChatFormatting.RED)));
			sweepStatNoticeShown = true;
		}

		return 0.0f;
	}

	/**
	 * Calculates the maximum number of logs that can be chopped based on Sweep stat and toughness.
	 * A hard cap of {@value #MAX_BASIC_WOOD_CUT} logs is enforced.
	 *
	 * @param sweepStat the player's Sweep stat
	 * @param toughness the toughness of the log
	 * @return the maximum number of logs that can be broken
	 */
	private static int calculateMaxWood(float sweepStat, float toughness, BlockState state) {
		if (Utils.isInPark() || Utils.isInHub()) {
			return (int) Math.min(1 + sweepStat, MAX_BASIC_WOOD_CUT);
		}

		List<Integer> sweepValues = List.of();

		if (Utils.isInGalatea()) {
			if (isFigLog(state)) {
				sweepValues = REQUIRED_SWEEP_VALUES.get("FIG");
			} else if (isMangroveLog(state)) {
				sweepValues = REQUIRED_SWEEP_VALUES.get("MANGROVE");
			}
		} else if (Utils.isInTorrhusCanyon() && isHelixLog(state)) {
			sweepValues = REQUIRED_SWEEP_VALUES.get("HELIX");
		}

		return calculateMaxWood(sweepStat, sweepValues);
	}

	@VisibleForTesting
	protected static int calculateMaxWood(float sweepStat, List<Integer> sweepValues) {
		final int maxLogs = sweepValues.size();
		int logs = maxLogs;

		for (int i = 0; i < maxLogs; i++) {
			int requiredSweep = sweepValues.get(i);

			if (sweepStat < requiredSweep) {
				logs -= maxLogs - i;
				break;
			}
		}

		return logs;
	}

	/**
	 * Gets the toughness value for a given block state.
	 *
	 * @param state the block state
	 * @return the toughness value, defaulting to 1.0 if not specified
	 */
	private static float getToughness(BlockState state) {
		return TOUGHNESS_MAP.getOrDefault(state.getBlock(), 1.0f);
	}

	/**
	 * Highlights all logs connected to the targeted block. A breadth-first
	 * search continues until the calculated maximum wood count is reached.
	 * <p>
	 * When triggered via a thrown axe, the overlay is drawn with a dimmer
	 * color and the blocks broken is halved.
	 *
	 * @param blockHitResult the block hit result from the crosshair or ray cast
	 * @param state          the block state of the targeted block
	 * @param isThrown       true if the hit comes from a ray cast (throwable axe)
	 */
	private static void submitConnectedLogs(PrimitiveCollector collector, BlockHitResult blockHitResult, BlockState state, boolean isThrown) {
		BlockPos startPos = blockHitResult.getBlockPos();
		Level world = CLIENT.level;
		if (world == null) return;
		float sweepStat = getSweepStat();
		if (sweepStat <= 0) return;

		// Adjust color for ray-cast hits (dimmer: multiply RGB by 0.7, keep alpha)
		float[] renderColor = colorComponents;
		if (isThrown) {
			renderColor = new float[]{
					colorComponents[0] * 0.7f,
					colorComponents[1] * 0.7f,
					colorComponents[2] * 0.7f,
					colorComponents[3]
			};
		}

		BlockPosSet visited = new BlockPosSet();
		ArrayDeque<BlockPos> queue = new ArrayDeque<>();
		int woodCount = 0;
		float toughness = getToughness(state);
		int maxWood = calculateMaxWood(sweepStat, toughness, state);
		if (isThrown) {
			maxWood /= 2;
		}

		queue.add(startPos);
		visited.add(startPos);

		while (woodCount < maxWood && !queue.isEmpty()) {
			BlockPos pos = queue.poll();
			BlockState currentState = world.getBlockState(pos);
			if (!isLog(currentState)) continue;

			woodCount++;
			collector.submitFilledBox(pos, renderColor, renderColor[3], false);

			for (BlockPos offset : NEIGHBOR_OFFSETS) {
				BlockPos neighbor = pos.offset(offset);
				if (visited.contains(neighbor) || queue.contains(neighbor)) continue;

				BlockState neighborState = world.getBlockState(neighbor);

				if (isLog(world.getBlockState(neighbor)) && shouldBeChopped(currentState, neighborState)) {
					queue.add(neighbor);
					visited.add(neighbor);
				}
			}
		}
	}

	public static void configCallback(Color color) {
		colorComponents = color.getRGBComponents(null);
	}
}
