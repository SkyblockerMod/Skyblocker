package de.hysky.skyblocker.skyblock.waypoint;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.brigadier.CommandDispatcher;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.config.configs.HelperConfig;
import de.hysky.skyblocker.skyblock.item.HeadTextures;
import de.hysky.skyblocker.utils.BlockPosSet;
import de.hysky.skyblocker.utils.ColorUtils;
import de.hysky.skyblocker.utils.Constants;
import de.hysky.skyblocker.utils.ItemUtils;
import de.hysky.skyblocker.utils.NEURepoManager;
import de.hysky.skyblocker.utils.PosUtils;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.render.LevelRenderExtractionCallback;
import de.hysky.skyblocker.utils.render.RenderHelper;
import de.hysky.skyblocker.utils.render.primitive.PrimitiveCollector;
import de.hysky.skyblocker.utils.waypoint.ProfileAwareWaypoint;
import de.hysky.skyblocker.utils.waypoint.Waypoint;

import static net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal;

public class FairySouls {
	private static final Logger LOGGER = LoggerFactory.getLogger(FairySouls.class);
	private static final Supplier<Waypoint.Type> TYPE_SUPPLIER = () -> SkyblockerConfigManager.get().uiAndVisuals.waypoints.waypointType;
	private static final List<Runnable> AFTER_LOAD_TASKS = new CopyOnWriteArrayList<>();
	private static CompletableFuture<Void> fairySoulsLoaded;
	private static int maxSouls = 0;
	private static final Map<String, Map<BlockPos, ProfileAwareWaypoint>> fairySouls = new HashMap<>();

	/**
	 * The max number of unique entity interactions awaiting a server response before the queue starts dropping old interactions.
	 */
	private static final int INTERACTION_CAPACITY = 4;

	/**
	 * A queue of interactions with fairy souls that have not yet been confirmed by the server. This is used to ensure the correct fairy soul is marked as found when the server responds.
	 */
	private static final ArrayDeque<BlockPos> interactionQueue = new ArrayDeque<>(INTERACTION_CAPACITY);

	@SuppressWarnings("UnusedReturnValue")
	public static CompletableFuture<Void> runAsyncAfterFairySoulsLoad(Runnable runnable) {
		if (fairySoulsLoaded == null) {
			LOGGER.error("[Skyblocker] Fairy Souls have not being initialized yet! Please ensure the Fairy Souls configs is initialized before modules calling this method in SkyblockerMod#onInitializeClient. This error can be safely ignore in a test environment.");
			return CompletableFuture.completedFuture(null);
		}

		// Same logic as the NEU repo tasks
		fairySoulsLoaded.thenRunAsync(runnable, SkyblockerMod.VIRTUAL_THREAD_EXECUTOR).exceptionally(e -> {
			LOGGER.error("[Skyblocker Fairy Souls] Encountered unknown exception while running after load task", e);
			return null;
		}).thenRun(() -> AFTER_LOAD_TASKS.add(runnable)); // Add to the list after so it doesn't get executed twice.

		return fairySoulsLoaded.thenRunAsync(runnable);
	}

	public static int getFairySoulsSize(@Nullable String location) {
		return location == null ? maxSouls : fairySouls.get(location).size();
	}

	@Init
	public static void init() {
		loadFairySouls();
		ClientLifecycleEvents.CLIENT_STOPPING.register(FairySouls::saveFoundFairySouls);
		ClientCommandRegistrationCallback.EVENT.register(FairySouls::registerCommands);
		LevelRenderExtractionCallback.EVENT.register(FairySouls::extractRendering);
		ClientReceiveMessageEvents.ALLOW_GAME.register(FairySouls::onChatMessage);
		ClientPlayConnectionEvents.INIT.register((_, _) -> interactionQueue.clear());
		UseEntityCallback.EVENT.register(FairySouls::onEntityInteract);
		AttackEntityCallback.EVENT.register(FairySouls::onEntityInteract);
	}

	private static InteractionResult onEntityInteract(Player player, Level level, InteractionHand interactionHand, Entity entity, @Nullable EntityHitResult entityHitResult) {
		// Don't check if souls are loaded here just in case they load after the interaction but before the server's response, however unlikely that is.
		// That case is handled in the chat message listener instead.
		if (!(entity instanceof ArmorStand armorStand) || !armorStand.isInvisible()) return InteractionResult.PASS;

		ItemStack head = armorStand.getItemBySlot(EquipmentSlot.HEAD);
		if (!HeadTextures.FAIRY_SOUL.equals(ItemUtils.getHeadTexture(head))) return InteractionResult.PASS;
		if (!interactionQueue.isEmpty() && interactionQueue.contains(armorStand.blockPosition())) return InteractionResult.PASS;

		if (interactionQueue.size() >= INTERACTION_CAPACITY) {
			BlockPos old = interactionQueue.removeFirst();
			LOGGER.warn("[Skyblocker] Fairy soul interaction queue is full, ignoring old interaction with fairy soul at {}", old);
		}
		// Offset by 2 in y as the fairy soul locations are for the head of the armor stand, which is 2 blocks above the feet of the armor stand which is where the entity's block position is.
		BlockPos soulPos = armorStand.blockPosition().offset(0, 2, 0);

		LOGGER.debug("[Skyblocker] Adding interaction with fairy soul at {}", soulPos);
		interactionQueue.addLast(soulPos);

		return InteractionResult.PASS;
	}

	private static void loadFairySouls() {
		fairySoulsLoaded = NEURepoManager.runAsyncAfterLoad(() -> {
			maxSouls = NEURepoManager.getConstants().getFairySouls().getMaxSouls();
			NEURepoManager.getConstants().getFairySouls().getSoulLocations().forEach((location, fairiesForLocation) -> fairySouls.put(location, fairiesForLocation.stream().map(coordinate -> new BlockPos(coordinate.getX(), coordinate.getY(), coordinate.getZ())).collect(Collectors.toUnmodifiableMap(pos -> pos, pos -> new FairySoul(pos, TYPE_SUPPLIER, ColorUtils.getFloatComponents(DyeColor.GREEN), ColorUtils.getFloatComponents(DyeColor.RED))))));
			LOGGER.debug("[Skyblocker] Loaded {} fairy souls across {} locations", fairySouls.values().stream().mapToInt(Map::size).sum(), fairySouls.size());

			try (BufferedReader reader = Files.newBufferedReader(SkyblockerMod.CONFIG_DIR.resolve("found_fairy_souls.json"))) {
				for (Map.Entry<String, JsonElement> foundFairiesForProfileJson : JsonParser.parseReader(reader).getAsJsonObject().asMap().entrySet()) {
					for (Map.Entry<String, JsonElement> foundFairiesForLocationJson : foundFairiesForProfileJson.getValue().getAsJsonObject().asMap().entrySet()) {
						Map<BlockPos, ProfileAwareWaypoint> fairiesForLocation = fairySouls.get(foundFairiesForLocationJson.getKey());
						for (JsonElement foundFairy : foundFairiesForLocationJson.getValue().getAsJsonArray().asList()) {
							ProfileAwareWaypoint waypoint = fairiesForLocation.get(PosUtils.parsePosString(foundFairy.getAsString()));
							if (waypoint == null) {
								LOGGER.warn("[Skyblocker] Ignored found fairy soul at {}", foundFairy.getAsString());
							} else {
								waypoint.setFound(foundFairiesForProfileJson.getKey());
							}
						}
					}
				}
				LOGGER.debug("[Skyblocker] Loaded found fairy souls");
			} catch (NoSuchFileException _) {
			} catch (IOException e) {
				LOGGER.error("[Skyblocker] Failed to load found fairy souls", e);
			}
			LOGGER.info("[Skyblocker] Loaded {} fairy souls across {} locations", fairySouls.values().stream().mapToInt(Map::size).sum(), fairySouls.size());
		// Same logic as the NEU repo tasks
		}).thenRunAsync(() -> {
			AFTER_LOAD_TASKS.forEach(task -> CompletableFuture.runAsync(task, SkyblockerMod.VIRTUAL_THREAD_EXECUTOR).exceptionally(e -> {
				LOGGER.error("[Skyblocker Fairy Souls] Encountered unknown exception while running after load task", e);
				return null;
			}));
		}, SkyblockerMod.VIRTUAL_THREAD_EXECUTOR);
	}

	private static void saveFoundFairySouls(Minecraft client) {
		Map<String, Map<String, BlockPosSet>> foundFairies = new HashMap<>();
		for (Map.Entry<String, Map<BlockPos, ProfileAwareWaypoint>> fairiesForLocation : fairySouls.entrySet()) {
			for (ProfileAwareWaypoint fairySoul : fairiesForLocation.getValue().values()) {
				for (String profile : fairySoul.foundProfiles) {
					foundFairies.computeIfAbsent(profile, _ -> new HashMap<>());
					foundFairies.get(profile).computeIfAbsent(fairiesForLocation.getKey(), _ -> new BlockPosSet());
					foundFairies.get(profile).get(fairiesForLocation.getKey()).add(fairySoul.pos);
				}
			}
		}

		try (BufferedWriter writer = Files.newBufferedWriter(SkyblockerMod.CONFIG_DIR.resolve("found_fairy_souls.json"))) {
			JsonObject foundFairiesJson = new JsonObject();
			for (Map.Entry<String, Map<String, BlockPosSet>> foundFairiesForProfile : foundFairies.entrySet()) {
				JsonObject foundFairiesForProfileJson = new JsonObject();
				for (Map.Entry<String, BlockPosSet> foundFairiesForLocation : foundFairiesForProfile.getValue().entrySet()) {
					JsonArray foundFairiesForLocationJson = new JsonArray();
					for (BlockPos foundFairy : foundFairiesForLocation.getValue().iterateMut()) {
						foundFairiesForLocationJson.add(PosUtils.getPosString(foundFairy));
					}
					foundFairiesForProfileJson.add(foundFairiesForLocation.getKey(), foundFairiesForLocationJson);
				}
				foundFairiesJson.add(foundFairiesForProfile.getKey(), foundFairiesForProfileJson);
			}
			SkyblockerMod.GSON.toJson(foundFairiesJson, writer);
			LOGGER.info("[Skyblocker] Saved found fairy souls");
		} catch (IOException e) {
			LOGGER.error("[Skyblocker] Failed to write found fairy souls to file", e);
		}
	}

	private static void registerCommands(CommandDispatcher<FabricClientCommandSource> dispatcher, CommandBuildContext registryAccess) {
		dispatcher.register(literal(SkyblockerMod.NAMESPACE)
				.then(literal("fairySouls")
						.then(literal("markAllInCurrentIslandFound").executes(context -> {
							FairySouls.markAllFairiesOnCurrentIslandFound();
							context.getSource().sendFeedback(Constants.PREFIX.get().append(Component.translatable("skyblocker.fairySouls.markAllFound")));
							return 1;
						}))
						.then(literal("markAllInCurrentIslandMissing").executes(context -> {
							FairySouls.markAllFairiesOnCurrentIslandMissing();
							context.getSource().sendFeedback(Constants.PREFIX.get().append(Component.translatable("skyblocker.fairySouls.markAllMissing")));
							return 1;
						}))));
	}

	private static void extractRendering(PrimitiveCollector collector) {
		HelperConfig.FairySouls fairySoulsConfig = SkyblockerConfigManager.get().helpers.fairySouls;

		if (fairySoulsConfig.enableFairySoulsHelper && (fairySoulsConfig.highlightOnBingo || !Utils.isOnBingo()) && fairySoulsLoaded.isDone() && fairySouls.containsKey(Utils.getLocationRaw())) {
			for (Waypoint fairySoul : fairySouls.get(Utils.getLocationRaw()).values()) {
				boolean fairySoulNotFound = fairySoul.shouldRender();
				if (!fairySoulsConfig.highlightFoundSouls && !fairySoulNotFound || fairySoulsConfig.highlightOnlyNearbySouls && fairySoul.pos.distToCenterSqr(RenderHelper.getCamera().position()) > 2500) {
					continue;
				}
				fairySoul.extractRendering(collector);
			}
		}
	}

	private static boolean onChatMessage(Component text, boolean overlay) {
		if (overlay) return true;

		String message = ChatFormatting.stripFormatting(text.getString());
		if (message.equals("You have already found that Fairy Soul!") || message.equals("SOUL! You found a Fairy Soul!")) {
			BlockPos pos = interactionQueue.pollFirst();
			if (pos == null) {
				// This isn't considered an error as there are non-waypoint fairy souls that can be found in the game, such as fishing or garden visitors.
				return true;
			}

			if (!fairySoulsLoaded.isDone()) {
				LOGGER.error("[Skyblocker] Received fairy soul found message but fairy souls have not finished loading yet.");
				return true;
			}

			Map<BlockPos, ProfileAwareWaypoint> fairiesOnCurrentIsland = fairySouls.get(Utils.getLocationRaw());
			if (fairiesOnCurrentIsland == null) {
				LOGGER.error("[Skyblocker] Received fairy soul found message but there are no fairy souls loaded on the current island. NEU repo probably failed to load.");
				return true;
			}

			ProfileAwareWaypoint fairySoul = fairiesOnCurrentIsland.get(pos);
			if (fairySoul == null) {
				LOGGER.error("[Skyblocker] Received fairy soul found message but there is no fairy soul at {}.", pos);
				return true;
			}
			LOGGER.debug("[Skyblocker] Marking fairy soul at {} as found", pos);
			fairySoul.setFound();
		}

		return true;
	}

	public static void markAllFairiesOnCurrentIslandFound() {
		Map<BlockPos, ProfileAwareWaypoint> fairiesForLocation = fairySouls.get(Utils.getLocationRaw());
		if (fairiesForLocation != null) {
			fairiesForLocation.values().forEach(ProfileAwareWaypoint::setFound);
		}
	}

	public static void markAllFairiesOnCurrentIslandMissing() {
		Map<BlockPos, ProfileAwareWaypoint> fairiesForLocation = fairySouls.get(Utils.getLocationRaw());
		if (fairiesForLocation != null) {
			fairiesForLocation.values().forEach(ProfileAwareWaypoint::setMissing);
		}
	}

	private static class FairySoul extends ProfileAwareWaypoint {
		private FairySoul(BlockPos pos, Supplier<Type> typeSupplier, float[] missingColor, float[] foundColor) {
			super(pos, typeSupplier, missingColor, foundColor);
		}

		/**
		 * Less strict than the check {@link FairySouls#extractRendering(PrimitiveCollector)} since this only needs to ensure found fairy souls are rendered if the config is enabled.
		 */
		@Override
		public boolean shouldRender() {
			return super.shouldRender() || SkyblockerConfigManager.get().helpers.fairySouls.highlightFoundSouls;
		}
	}
}
