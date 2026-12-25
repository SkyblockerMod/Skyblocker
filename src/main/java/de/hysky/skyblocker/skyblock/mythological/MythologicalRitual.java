package de.hysky.skyblocker.skyblock.mythological;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Pattern;

import com.mojang.brigadier.Command;
import it.unimi.dsi.fastutil.ints.IntSet;
import org.apache.commons.math3.geometry.euclidean.threed.Line;
import org.apache.commons.math3.geometry.euclidean.threed.Vector3D;
import org.jspecify.annotations.Nullable;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.events.ParticleEvents;
import de.hysky.skyblocker.utils.ColorUtils;
import de.hysky.skyblocker.utils.Location;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.command.argumenttypes.blockpos.ClientBlockPosArgumentType;
import de.hysky.skyblocker.utils.command.argumenttypes.blockpos.ClientPosArgument;
import de.hysky.skyblocker.utils.render.LevelRenderExtractionCallback;
import de.hysky.skyblocker.utils.render.RenderHelper;
import de.hysky.skyblocker.utils.render.primitive.PrimitiveCollector;
import de.hysky.skyblocker.utils.scheduler.Scheduler;
import de.hysky.skyblocker.utils.waypoint.Waypoint;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.argument;
import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class MythologicalRitual {
	private static final Component ESTIMATION_TEXT = Component.literal("ESTIMATED");
	private static final AABB ISLAND_BOX = new AABB(-285, 30, -210, 210, 150, 205);
	private static final Pattern GRIFFIN_BURROW_DUG = Pattern.compile("(?<message>You dug out a Griffin Burrow!|You finished the Griffin burrow chain!) \\((?<index>\\d+)/(?<length>\\d+)\\)");
	private static final IntSet EXPECTED_ARROW_COLORS = IntSet.of(ARGB.color(1, 0, 0), ARGB.color(127, 128, 0), ARGB.color(255, 1, 0));
	private static final float[] ORANGE_COLOR_COMPONENTS = ColorUtils.getFloatComponents(DyeColor.ORANGE);
	private static final float[] RED_COLOR_COMPONENTS = ColorUtils.getFloatComponents(DyeColor.RED);
	private static final Set<String> SPADES = Set.of("ANCESTRAL_SPADE", "ARCHAIC_SPADE", "DEIFIC_SPADE");
	private static final GrassCache GRASS_CACHE = new GrassCache();

	private static long lastEchoTime;
	private static final Map<BlockPos, GriffinBurrow> griffinBurrows = new HashMap<>();
	private static @Nullable BlockPos lastDugBurrowPos;
	private static GriffinBurrow previousBurrow = new GriffinBurrow(BlockPos.ZERO);
	/**
	 * The line in the direction of the next burrow estimated by the echo ability.
	 */
	private static org.apache.commons.math3.geometry.euclidean.threed.@Nullable Line echoBurrowLineEstimation;
	private static Vec3 @Nullable[] echoBurrowLine;
	/**
	 * The positions of the last two echo burrow particles.
	 */
	private static @Nullable Vec3 @Nullable[] echoBurrowDirection;

	@Init
	public static void init() {
		LevelRenderExtractionCallback.EVENT.register(MythologicalRitual::extractRendering);
		AttackBlockCallback.EVENT.register(MythologicalRitual::onAttackBlock);
		UseBlockCallback.EVENT.register(MythologicalRitual::onUseBlock);
		UseItemCallback.EVENT.register(MythologicalRitual::onUseItem);
		ClientReceiveMessageEvents.ALLOW_GAME.register(MythologicalRitual::onChatMessage);
		ClientPlayConnectionEvents.JOIN.register((_, _, _) -> reset());
		ClientCommandRegistrationCallback.EVENT.register((dispatcher, _) -> dispatcher.register(literal(SkyblockerMod.NAMESPACE).then(literal("diana")
				.then(literal("clearGriffinBurrows").executes(_ -> {
					reset();
					return Command.SINGLE_SUCCESS;
				}))
				.then(literal("clearGriffinBurrow")
						.then(argument("position", ClientBlockPosArgumentType.blockPos()).executes(context -> {
							griffinBurrows.remove(context.getArgument("position", ClientPosArgument.class).toAbsoluteBlockPos(context.getSource()));
							return Command.SINGLE_SUCCESS;
						}))
				)
		)));
		ParticleEvents.FROM_SERVER.register(MythologicalRitual::onParticle);
		ClientChunkEvents.CHUNK_LOAD.register(MythologicalRitual::onChunkLoad);
		// So it's not synced with the 50 other things that are on a 1-second delay
		Scheduler.INSTANCE.schedule(() -> Scheduler.INSTANCE.scheduleCyclic(MythologicalRitual::onTick, 40), 6);

		// Put a root burrow so echo detection works without a previous burrow
		previousBurrow.confirmed = TriState.DEFAULT;
		griffinBurrows.put(BlockPos.ZERO, previousBurrow);
	}

	private static void onParticle(ClientboundLevelParticlesPacket packet) {
		if (isActive()) {
			switch (packet.particle().getType()) {
				case ParticleType<?> type when ParticleTypes.CRIT.equals(type) || ParticleTypes.ENCHANT.equals(type) -> handleBurrowParticle(packet);
				case ParticleType<?> type when ParticleTypes.DUST.equals(type) -> handleNextBurrowParticle(packet);
				case ParticleType<?> type when ParticleTypes.DRIPPING_LAVA.equals(type) && packet.count() == 2 -> handleEchoBurrowParticle(packet);
				default -> {}
			}
		}
	}

	/**
	 * Updates the crit and enchant particle counts and initializes the burrow if both counts are greater or equal to 5.
	 */
	private static void handleBurrowParticle(ClientboundLevelParticlesPacket packet) {
		BlockPos pos = BlockPos.containing(packet.x(), packet.y(), packet.z()).below();
		if (Minecraft.getInstance().level == null || !Minecraft.getInstance().level.getBlockState(pos).is(Blocks.GRASS_BLOCK)) {
			return;
		}
		GriffinBurrow burrow = griffinBurrows.computeIfAbsent(pos, GriffinBurrow::new);
		if (ParticleTypes.CRIT.equals(packet.particle().getType())) burrow.critParticle++;
		if (ParticleTypes.ENCHANT.equals(packet.particle().getType())) burrow.enchantParticle++;
		if (burrow.critParticle >= 5 && burrow.enchantParticle >= 5 && burrow.confirmed == TriState.FALSE) {
			griffinBurrows.get(pos).init();
		}
	}
	// 3.922E-3  0.000E+0  0.000E+0
	// 1.000E+0  3.922E-3  0.000E+0
	// 4.980E-1  5.020E-1  0.000E+0

	/**
	 * Updates the regression of the burrow (if a burrow exists), tries to {@link #estimateNextBurrow(GriffinBurrow) estimate the next burrow}, and updates the line in the direction of the next burrow.
	 */
	private static void handleNextBurrowParticle(ClientboundLevelParticlesPacket packet) {
		if (lastDugBurrowPos == null) return;
		GriffinBurrow burrow = griffinBurrows.get(lastDugBurrowPos);
		if (burrow == null) {
			return;
		}
		Vec3 dugCenter = Vec3.atCenterOf(burrow.pos);
		double diffX = packet.x() - dugCenter.x();
		double diffY = packet.y() - dugCenter.y() - 1.5;
		double diffZ = packet.z() - dugCenter.z();
		double squaredDistance = diffX * diffX + diffZ * diffZ;
		if (squaredDistance < 0.01 || squaredDistance > 0.8 || Math.abs(diffY) > 1) return;
		if (!(packet.particle() instanceof DustParticleOptions dustOptions) || !EXPECTED_ARROW_COLORS.contains(ARGB.colorFromVector3f(dustOptions.getColor()))) return;
		if (burrow.dustParticle++ > 15) return;
		burrow.arrowDirection = burrow.arrowDirection.add(diffX, diffY, diffZ);

		Vec3 nextBurrowDirection = burrow.arrowDirection.normalize();
		Vector3D p1 = aVec(dugCenter);
		burrow.arrowLine = new Line(p1, p1.add(aVec(nextBurrowDirection)), 0.0001);

		if (burrow.dustParticle == 16) {
			Vector3D o = burrow.arrowLine.getOrigin();
			Vector3D d = burrow.arrowLine.getDirection();
			Vec3 origin = mVec(o);
			Vec3 direction = mVec(d);
			Vec3 end = origin.add(direction.scale(400));
			findNextBurrowOnLine(burrow, origin, end, List.of());
		}

		// Save the line of the next burrow and try to estimate the next burrow
		estimateNextBurrow(burrow);

		// Fill line in the direction of the next burrow
		if (burrow.nextBurrowLine == null) {
			burrow.nextBurrowLine = new Vec3[400];
		}
		fillLineOneDirection(burrow.nextBurrowLine, dugCenter.add(0, 1.5, 0), nextBurrowDirection);
	}

	/**
	 * Saves the echo particle in {@link GriffinBurrow#echoBurrowDirection}, if the player used echo within 10 seconds.
	 * Tries to {@link #estimateNextBurrow(GriffinBurrow) estimate the next burrow} and updates the line through the two echo burrow particles if there is already a particle saved in {@link GriffinBurrow#echoBurrowDirection}.
	 */
	private static void handleEchoBurrowParticle(ClientboundLevelParticlesPacket packet) {
		if (System.currentTimeMillis() > lastEchoTime + 10_000) {
			return;
		}
		if (Minecraft.getInstance().level != null && !Minecraft.getInstance().level.getBlockState(BlockPos.containing(packet.x(), packet.y() - 0.25, packet.z())).isAir()) return;

		if (echoBurrowDirection == null) {
			echoBurrowDirection = new Vec3[2];
		}
		echoBurrowDirection[0] = echoBurrowDirection[1];
		echoBurrowDirection[1] = new Vec3(packet.x(), packet.y(), packet.z());
		if (echoBurrowDirection[0] == null) {
			return;
		}
		if (echoBurrowDirection[0].distanceToSqr(echoBurrowDirection[1]) < 0.001 * 0.001) return;

		// Save the line of the echo burrow and try to estimate the next burrow
		Vector3D pos1 = aVec(echoBurrowDirection[0]);
		Vector3D pos2 = aVec(echoBurrowDirection[1]);
		echoBurrowLineEstimation = new Line(pos1, pos2, 0.0001);
		estimateNextBurrow(previousBurrow);

		// Fill line in the direction of the echo burrow
		Vec3 direction = echoBurrowDirection[1].subtract(echoBurrowDirection[0]).normalize();
		if (echoBurrowLine == null) {
			echoBurrowLine = new Vec3[1001];
		}
		fillLine(echoBurrowLine, echoBurrowDirection[0], direction);
	}

	// -285 -210
	//  210 205

	/**
	 * Tries to estimate the position of the next burrow
	 * by intersecting the line of the next burrow and
	 * the line of the echo burrow and saves the result in the burrow.
	 * @param burrow The burrow to estimate the next burrow for
	 */
	private static void estimateNextBurrow(GriffinBurrow burrow) {
		if (burrow.arrowLine == null || echoBurrowLineEstimation == null) {
			return;
		}
		BlockPos pos;
		if (burrow.possibleNextBurrows.isEmpty()) {
			pos = BlockPos.containing(mVec(burrow.arrowLine.closestPoint(echoBurrowLineEstimation)));
		} else {
			pos = burrow.possibleNextBurrows.stream().min(Comparator.comparingDouble(block -> echoBurrowLineEstimation.distance(aVec(Vec3.atBottomCenterOf(block))))).orElseThrow();
		}
		byte b = GRASS_CACHE.get(pos);
		if (b == Byte.MAX_VALUE) {
			burrow.nextBurrowEstimatedPos = pos.atY(0);
		} else {
			burrow.nextBurrowEstimatedPos = pos.atY(b - Byte.MIN_VALUE);
		}
	}

	private static void findNextBurrowOnLine(GriffinBurrow burrow, Vec3 origin, Vec3 end, Collection<PossibleBurrowLocation> initialLocations) {
		List<PossibleBurrowLocation> possibleBurrowLocations = new ArrayList<>(initialLocations);
		TraverseResult result = BlockGetter.traverseBlocks(origin, end, new Object(), (_, pos) -> {
			Objects.requireNonNull(burrow.arrowLine);
			Objects.requireNonNull(Minecraft.getInstance().level);
			if (!ISLAND_BOX.intersects(pos)) return Finished.UNIT;
			if (burrow.pos.getX() == pos.getX() && burrow.pos.getZ() == pos.getZ()) return null;
			ChunkPos chunkPos = ChunkPos.containing(pos);
			if (!GRASS_CACHE.hasPositionCachedOrTryGet(pos, Minecraft.getInstance().level)) {
				Vec3 center = Vec3.atCenterOf(pos);
				Vector3D start = burrow.arrowLine.pointAt(burrow.arrowLine.getAbscissa(aVec(center)));
				return new Continue(mVec(start), chunkPos);
			}
			byte b = GRASS_CACHE.get(pos);

			Vec3 pointToCheck = Vec3.atCenterOf(pos);
			if (pos.getY() + Byte.MIN_VALUE != b) return null;

			double distance = burrow.arrowLine.distance(aVec(pointToCheck));
			if (distance > 0.015) return null;
			if (possibleBurrowLocations.isEmpty() || possibleBurrowLocations.removeIf(location -> Mth.equal(distance, 0d) || location.distanceToLine() / distance >= 1.1)) {
				possibleBurrowLocations.add(new PossibleBurrowLocation(pos.immutable(), distance));
			}

			return null;
		}, _ -> Finished.UNIT);
		switch (result) {
			case Continue(Vec3 start, ChunkPos waitingOn) -> {
				if (Minecraft.getInstance().player == null) break;
				burrow.pendingRayCast = new PendingRayCast(start, end, waitingOn, possibleBurrowLocations);
				burrow.possibleNextBurrows = possibleBurrowLocations.stream().map(PossibleBurrowLocation::pos).toList();
				burrow.nextBurrowEstimatedPos = burrow.possibleNextBurrows.isEmpty() ? BlockPos.containing(start) : burrow.possibleNextBurrows.getFirst();
			}
			case Finished _ -> {
				if (Minecraft.getInstance().player == null) break;
				if (possibleBurrowLocations.isEmpty()) {
					Minecraft.getInstance().player.sendSystemMessage(Component.literal("Found nothing :("));
				} else if (possibleBurrowLocations.size() == 1) {
					burrow.possibleNextBurrows = List.of(possibleBurrowLocations.getFirst().pos());
					burrow.nextBurrowEstimatedPos = possibleBurrowLocations.getFirst().pos();
					Minecraft.getInstance().player.sendSystemMessage(Component.literal("Found estimated burrow: " + burrow.nextBurrowEstimatedPos.toShortString()));
				} else {
					burrow.possibleNextBurrows = possibleBurrowLocations.stream().map(PossibleBurrowLocation::pos).toList();
					Minecraft.getInstance().player.sendSystemMessage(Component.literal("Found multiple burrows: " + burrow.possibleNextBurrows.stream().map(Vec3i::toShortString).toList()));
				}
			}
		}
	}

	private static Vector3D aVec(Vec3 vec3) {
		return new Vector3D(vec3.x(), vec3.y(), vec3.z());
	}

	private static Vec3 mVec(Vector3D vector3D) {
		return new Vec3(vector3D.getX(), vector3D.getY(), vector3D.getZ());
	}

	/**
	 * Fills the {@link Vec3} array to form a line centered on {@code start} with step sizes of {@code direction}
	 * @param line The line to fill
	 * @param start The center of the line
	 * @param direction The step size of the line
	 */
	static void fillLine(Vec3[] line, Vec3 start, Vec3 direction) {
		assert line.length % 2 == 1;
		int middle = line.length / 2;
		line[middle] = start;
		for (int i = 0; i < middle; i++) {
			line[middle + 1 + i] = line[middle + i].add(direction);
			line[middle - 1 - i] = line[middle - i].subtract(direction);
		}
	}

	static void fillLineOneDirection(Vec3[] line, Vec3 start, Vec3 direction) {
		line[0] = start;
		for (int i = 1; i < line.length; i++) {
			line[i] = line[i - 1].add(direction);
		}
	}

	public static void extractRendering(PrimitiveCollector collector) {
		if (isActive()) {
			if (echoBurrowLine != null) {
				collector.submitLinesFromPoints(echoBurrowLine, ORANGE_COLOR_COMPONENTS, 0.5f, 5f, false);
			}
			for (GriffinBurrow burrow : griffinBurrows.values()) {
				if (burrow.shouldRender()) {
					burrow.extractRendering(collector);
				}
				if (burrow.confirmed != TriState.FALSE) {
					if (burrow.nextBurrowLine != null) {
						collector.submitLinesFromPoints(burrow.nextBurrowLine, ORANGE_COLOR_COMPONENTS, 0.5f, 5f, false);
					}
					if (burrow.nextBurrowEstimatedPos != null && burrow.confirmed == TriState.DEFAULT) {
						collector.submitFilledBoxWithBeaconBeam(burrow.nextBurrowEstimatedPos, RED_COLOR_COMPONENTS, 0.5f, true);
						Vec3 pos = Vec3.upFromBottomCenterOf(burrow.nextBurrowEstimatedPos, 1);
						float scale = Math.max((float) RenderHelper.getCamera().position().distanceTo(pos) / 10, 1);
						collector.submitText(ESTIMATION_TEXT, pos, scale / 2f, true);
					}
				}
			}
		}
	}

	public static InteractionResult onAttackBlock(Player player, Level world, InteractionHand hand, BlockPos pos, Direction direction) {
		return onInteractBlock(pos);
	}

	public static InteractionResult onUseBlock(Player player, Level world, InteractionHand hand, BlockHitResult hitResult) {
		return onInteractBlock(hitResult.getBlockPos());
	}

	private static InteractionResult onInteractBlock(BlockPos pos) {
		if (isActive() && griffinBurrows.containsKey(pos)) {
			lastDugBurrowPos = pos;
		}
		return InteractionResult.PASS;
	}

	public static InteractionResult onUseItem(Player player, Level world, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		if (isActive() && SPADES.contains(stack.getSkyblockId())) {
			lastEchoTime = System.currentTimeMillis();
		}
		return InteractionResult.PASS;
	}

	private static void onChunkLoad(ClientLevel level, LevelChunk chunk) {
		if (isActive() && ISLAND_BOX.intersects(chunkAABB(chunk))) {
			GRASS_CACHE.calculateCache(chunk);
		}
	}

	private static void onTick() {
		if (isActive() && Minecraft.getInstance().level != null) {
			PendingRayCast rayCast = previousBurrow.pendingRayCast;
			if (rayCast != null && GRASS_CACHE.hasPositionCached(previousBurrow.pendingRayCast.waitingOn)) {
				findNextBurrowOnLine(previousBurrow, rayCast.start, rayCast.end, rayCast.locations);
				previousBurrow.pendingRayCast = null;
			}
		}
	}

	private static AABB chunkAABB(ChunkAccess chunk) {
		ChunkPos pos = chunk.getPos();
		return new AABB(pos.getMinBlockX(), chunk.getMinY(), pos.getMinBlockZ(), pos.getMaxBlockX() + 1, chunk.getMaxY(), pos.getMaxBlockZ() + 1);
	}

	@SuppressWarnings("SameReturnValue")
	public static boolean onChatMessage(Component message, boolean overlay) {
		if (isActive() && GRIFFIN_BURROW_DUG.matcher(message.getString()).matches()) {
			echoBurrowLine = null;
			echoBurrowLineEstimation = null;
			previousBurrow.confirmed = TriState.FALSE;
			if (lastDugBurrowPos == null) return true;
			previousBurrow = griffinBurrows.get(lastDugBurrowPos);
			previousBurrow.confirmed = TriState.DEFAULT;
		}

		return true;
	}

	private static boolean isActive() {
		return SkyblockerConfigManager.get().helpers.mythologicalRitual.enableMythologicalRitualHelper && Utils.getLocation() == Location.HUB;
	}

	private static void reset() {
		echoBurrowLine = null;
		GRASS_CACHE.clear();
		griffinBurrows.clear();
		lastDugBurrowPos = null;
		previousBurrow = new GriffinBurrow(BlockPos.ZERO);

		// Put a root burrow so echo detection works without a previous burrow
		previousBurrow.confirmed = TriState.DEFAULT;
		griffinBurrows.put(BlockPos.ZERO, previousBurrow);
	}

	private static class GriffinBurrow extends Waypoint {
		private int critParticle;
		private int enchantParticle;
		private int dustParticle;
		/**
		 * The state of the burrow where {@link TriState#FALSE} means the burrow has been dug, is not the last dug burrow, and should not be rendered,
		 * {@link TriState#DEFAULT} means the burrow is not confirmed by particles or
		 * has been dug but is the last dug burrow and has to render the line pointing to the next burrow and the line from echo burrow, and
		 * {@link TriState#TRUE} means the burrow is confirmed by particles and is waiting to be dug.
		 */
		private TriState confirmed = TriState.FALSE;
		private Vec3 arrowDirection = Vec3.ZERO;
		private Vec3 @Nullable[] nextBurrowLine;
		private @Nullable BlockPos nextBurrowEstimatedPos;
		private List<BlockPos> possibleNextBurrows = List.of();
		private @Nullable PendingRayCast pendingRayCast = null;
		private @Nullable Line arrowLine;

		private GriffinBurrow(BlockPos pos) {
			super(pos, Type.WAYPOINT, ORANGE_COLOR_COMPONENTS, 0.25f);
		}

		private void init() {
			confirmed = TriState.TRUE;
		}

		/**
		 * @return {@code true} only if the burrow is confirmed by particles and is waiting to be dug
		 */
		@Override
		public boolean shouldRender() {
			return super.shouldRender() && confirmed == TriState.TRUE;
		}
	}

	private record PossibleBurrowLocation(BlockPos pos, double distanceToLine) {}
	private sealed interface TraverseResult permits Finished, Continue {}
	private record Finished() implements TraverseResult {
		private static final Finished UNIT = new Finished();
	}
	private record Continue(Vec3 start, ChunkPos waitingOn) implements TraverseResult {}
	private record PendingRayCast(Vec3 start, Vec3 end, ChunkPos waitingOn, List<PossibleBurrowLocation> locations) {}
}
