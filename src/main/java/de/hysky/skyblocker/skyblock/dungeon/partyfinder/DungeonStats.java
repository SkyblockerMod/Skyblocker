package de.hysky.skyblocker.skyblock.dungeon.partyfinder;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Semaphore;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.gson.annotations.SerializedName;
import com.mojang.logging.LogUtils;
import com.mojang.util.UndashedUuid;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

import net.minecraft.network.chat.Component;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.config.configs.DungeonsConfig;
import de.hysky.skyblocker.utils.Http;

/**
 * The floor completions and personal bests of a player.
 *
 * <p>{@link de.hysky.skyblocker.utils.ProfileUtils} isn't used because it keeps the whole profiles in memory,
 * which is too much for every player in the party finder.</p>
 */
record DungeonStats(@Nullable Floors catacombs, @SerializedName("master_catacombs") @Nullable Floors masterCatacombs) {
	private static final Logger LOGGER = LogUtils.getLogger();
	/**
	 * The time limit is off when it's set to this value.
	 */
	static final int NO_TIME_LIMIT = 900;
	private static final int MAX_CONCURRENT_REQUESTS = 8;
	private static final long RATE_LIMIT_PAUSE = Duration.ofMinutes(1L).toMillis();
	private static final Semaphore REQUESTS = new Semaphore(MAX_CONCURRENT_REQUESTS);
	private static final Cache<UUID, CompletableFuture<Optional<DungeonStats>>> CACHE = CacheBuilder.newBuilder()
			.expireAfterWrite(Duration.ofHours(1L))
			.build();
	private static volatile long pausedUntil = 0;

	/**
	 * Loads the stats from the currently selected profile of a player.
	 *
	 * @return the stats, or empty if they are unknown. Failed requests are tried again the next time.
	 */
	static CompletableFuture<Optional<DungeonStats>> load(UUID uuid) {
		CompletableFuture<Optional<DungeonStats>> cached = CACHE.getIfPresent(uuid);
		if (cached != null) return cached;

		CompletableFuture<Optional<DungeonStats>> future = CompletableFuture.supplyAsync(() -> request(uuid), SkyblockerMod.VIRTUAL_THREAD_EXECUTOR);
		CACHE.put(uuid, future);
		future.thenAccept(stats -> {
			if (stats.isEmpty()) CACHE.invalidate(uuid);
		});
		return future;
	}

	private static Optional<DungeonStats> request(UUID uuid) {
		REQUESTS.acquireUninterruptibly();
		try {
			if (System.currentTimeMillis() < pausedUntil) return Optional.empty();
			String undashedUuid = UndashedUuid.toString(uuid);
			try (Http.ApiResponse response = Http.sendHypixelRequest("skyblock/profiles", "?uuid=" + undashedUuid)) {
				if (response.ratelimited()) pausedUntil = System.currentTimeMillis() + RATE_LIMIT_PAUSE;
				if (response.ok()) return parse(response.content(), undashedUuid);
			}
		} catch (Exception e) {
			LOGGER.error("[Skyblocker Party Finder] Failed to load the dungeon stats of {}", uuid, e);
		} finally {
			REQUESTS.release();
		}
		return Optional.empty();
	}

	/**
	 * @param json         the response of the {@code skyblock/profiles} endpoint
	 * @param undashedUuid the uuid of the player
	 */
	static Optional<DungeonStats> parse(String json, String undashedUuid) {
		Profiles response = SkyblockerMod.GSON.fromJson(json, Profiles.class);
		if (response == null || response.profiles == null) return Optional.empty();
		return response.profiles.stream()
				.filter(profile -> profile.selected && profile.members != null)
				.findFirst()
				.map(profile -> profile.members.get(undashedUuid))
				.map(Member::dungeons)
				.map(Dungeons::stats);
	}

	/**
	 * Compares the stats with the requirements from the config.
	 *
	 * @param floor the floor number, 0 for the entrance
	 * @return the first requirement which isn't met, or {@code null} if all of them are
	 */
	@Nullable Component getUnmetRequirement(String playerName, int floor, boolean masterMode, DungeonsConfig.PartyRequirements requirements) {
		DungeonsConfig.MinimumCompletion minimum = requirements.minimumCompletion;
		if (minimum == DungeonsConfig.MinimumCompletion.NONE) return null;

		String floorName = floor == 0 ? "E" : (masterMode ? "M" : "F") + floor;
		Floors floors = masterMode ? masterCatacombs : catacombs;
		String key = String.valueOf(floor);
		if (floors == null || getValue(floors.completions, key) == 0) return Component.translatable("skyblocker.partyFinder.partyCard.notCompleted", playerName, floorName);
		if (minimum == DungeonsConfig.MinimumCompletion.COMPLETED) return null;

		double time = getValue(floors.fastestTimeSPlus, key);
		if (minimum == DungeonsConfig.MinimumCompletion.S) {
			double sTime = getValue(floors.fastestTimeS, key);
			if (time == 0 || sTime != 0 && sTime < time) time = sTime;
		}
		if (time == 0) return Component.translatable("skyblocker.partyFinder.partyCard.noScore", playerName, minimum.toString(), floorName);
		if (requirements.maximumTime < NO_TIME_LIMIT && time > requirements.maximumTime * 1000d) {
			return Component.translatable("skyblocker.partyFinder.partyCard.tooSlow", playerName, minimum.toString(), formatTime((int) (time / 1000)), formatTime(requirements.maximumTime));
		}
		return null;
	}

	static String formatTime(int seconds) {
		return "%d:%02d".formatted(seconds / 60, seconds % 60);
	}

	private static double getValue(@Nullable Map<String, Double> values, String key) {
		return values == null ? 0 : values.getOrDefault(key, 0d);
	}

	/**
	 * Times are in milliseconds and the keys are floor numbers.
	 */
	record Floors(@SerializedName("tier_completions") @Nullable Map<String, Double> completions,
				@SerializedName("fastest_time_s") @Nullable Map<String, Double> fastestTimeS,
				@SerializedName("fastest_time_s_plus") @Nullable Map<String, Double> fastestTimeSPlus) {}

	private record Profiles(@Nullable List<Profile> profiles) {}

	private record Profile(boolean selected, @Nullable Map<String, Member> members) {}

	private record Member(@Nullable Dungeons dungeons) {}

	private record Dungeons(@SerializedName("dungeon_types") @Nullable DungeonStats stats) {}
}
