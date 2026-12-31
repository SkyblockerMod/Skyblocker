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

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.component.ResolvableProfile;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.config.configs.DungeonsConfig;
import de.hysky.skyblocker.utils.Http;

/**
 * The floor completions, personal bests and magical power of a player.
 *
 * <p>{@link de.hysky.skyblocker.utils.ProfileUtils} isn't used because it keeps the whole profiles in memory,
 * which is too much for every player in the party finder.</p>
 *
 * @param magicalPower the highest magical power the player ever had, {@code null} if it is unknown
 */
record DungeonStats(@Nullable Floors catacombs, @Nullable Floors masterCatacombs, @Nullable Integer magicalPower) {
	private static final Logger LOGGER = LogUtils.getLogger();
	/**
	 * The time limit is off when it's set to this value.
	 */
	static final int NO_TIME_LIMIT = 900;
	static final Duration CACHE_TIME = Duration.ofHours(1L);
	private static final int MAX_CONCURRENT_REQUESTS = 8;
	private static final long RATE_LIMIT_PAUSE = Duration.ofMinutes(1L).toMillis();
	private static final Semaphore REQUESTS = new Semaphore(MAX_CONCURRENT_REQUESTS);
	private static final Cache<UUID, CachedStats> CACHE = CacheBuilder.newBuilder()
			.expireAfterWrite(CACHE_TIME)
			.build();
	private static volatile long pausedUntil = 0;

	/**
	 * Loads the stats from the currently selected profile of a player.
	 *
	 * @param maxAge how old stats from the cache can be
	 * @return the stats, or empty if they are unknown. Failed requests are tried again the next time.
	 */
	static CompletableFuture<Optional<DungeonStats>> load(UUID uuid, Duration maxAge) {
		// Players that Mojang doesn't know get an offline uuid, which has another version
		if (uuid.version() != 4) return CompletableFuture.completedFuture(Optional.empty());
		CachedStats cached = CACHE.getIfPresent(uuid);
		if (cached != null && System.currentTimeMillis() - cached.time < maxAge.toMillis()) return cached.stats;

		CachedStats loading = new CachedStats(CompletableFuture.supplyAsync(() -> request(uuid), SkyblockerMod.VIRTUAL_THREAD_EXECUTOR), System.currentTimeMillis());
		CACHE.put(uuid, loading);
		loading.stats.thenAccept(stats -> {
			if (stats.isEmpty()) CACHE.asMap().remove(uuid, loading);
		});
		return loading.stats;
	}

	/**
	 * @see #load(UUID, Duration)
	 */
	static CompletableFuture<Optional<DungeonStats>> load(String playerName, Duration maxAge) {
		return Minecraft.getInstance().playerSkinRenderCache().lookup(ResolvableProfile.createUnresolved(playerName))
				.thenCompose(profile -> profile
						.map(entry -> load(entry.gameProfile().id(), maxAge))
						.orElseGet(() -> CompletableFuture.completedFuture(Optional.empty())));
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
				.filter(member -> member.dungeons != null && member.dungeons.types != null)
				.map(member -> new DungeonStats(member.dungeons.types.catacombs, member.dungeons.types.masterCatacombs,
						member.accessoryBag == null ? null : member.accessoryBag.highestMagicalPower));
	}

	/**
	 * Compares the stats with the requirements from the config. Unknown magical power doesn't count as unmet.
	 *
	 * @return the first requirement which isn't met, or {@code null} if all of them are
	 */
	@Nullable UnmetRequirement getUnmetRequirement(String playerName, DungeonFloor floor, DungeonsConfig.PartyRequirements requirements) {
		UnmetRequirement unmetCompletion = getUnmetCompletion(playerName, floor, requirements);
		if (unmetCompletion != null) return unmetCompletion;

		if (magicalPower != null && magicalPower < requirements.minimumMagicalPower) {
			return new UnmetRequirement(Component.translatable("skyblocker.partyFinder.partyCard.notEnoughMagicalPower", playerName, magicalPower, requirements.minimumMagicalPower),
					"MP (%d/%d)".formatted(magicalPower, requirements.minimumMagicalPower));
		}
		return null;
	}

	private @Nullable UnmetRequirement getUnmetCompletion(String playerName, DungeonFloor floor, DungeonsConfig.PartyRequirements requirements) {
		DungeonsConfig.MinimumCompletion minimum = requirements.minimumCompletion;
		if (minimum == DungeonsConfig.MinimumCompletion.NONE) return null;

		Floors floors = floor.masterMode() ? masterCatacombs : catacombs;
		String key = String.valueOf(floor.number());
		if (floors == null || getValue(floors.completions, key) == 0) {
			return new UnmetRequirement(Component.translatable("skyblocker.partyFinder.partyCard.notCompleted", playerName, floor.toString()), "No completion on " + floor);
		}
		if (minimum == DungeonsConfig.MinimumCompletion.COMPLETED) return null;

		String score = minimum == DungeonsConfig.MinimumCompletion.S ? "S" : "S+";
		double time = getValue(floors.fastestTimeSPlus, key);
		if (minimum == DungeonsConfig.MinimumCompletion.S) {
			double sTime = getValue(floors.fastestTimeS, key);
			if (time == 0 || sTime != 0 && sTime < time) time = sTime;
		}
		if (time == 0) {
			return new UnmetRequirement(Component.translatable("skyblocker.partyFinder.partyCard.noScore", playerName, score, floor.toString()), "No %s on %s".formatted(score, floor));
		}
		if (requirements.maximumTime < NO_TIME_LIMIT && time > requirements.maximumTime * 1000d) {
			String playerTime = formatTime((int) (time / 1000));
			String limit = formatTime(requirements.maximumTime);
			return new UnmetRequirement(Component.translatable("skyblocker.partyFinder.partyCard.tooSlow", playerName, score, playerTime, limit),
					"%s on %s (%s/%s)".formatted(score, floor, playerTime, limit));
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
	 * @param message the translated message for the player
	 * @param reason  a short reason for the party chat, which isn't translated since the others may use another language
	 */
	record UnmetRequirement(Component message, String reason) {}

	/**
	 * Times are in milliseconds and the keys are floor numbers.
	 */
	record Floors(@SerializedName("tier_completions") @Nullable Map<String, Double> completions,
				@SerializedName("fastest_time_s") @Nullable Map<String, Double> fastestTimeS,
				@SerializedName("fastest_time_s_plus") @Nullable Map<String, Double> fastestTimeSPlus) {}

	private record CachedStats(CompletableFuture<Optional<DungeonStats>> stats, long time) {}

	private record Profiles(@Nullable List<Profile> profiles) {}

	private record Profile(boolean selected, @Nullable Map<String, Member> members) {}

	private record Member(@Nullable Dungeons dungeons, @SerializedName("accessory_bag_storage") @Nullable AccessoryBag accessoryBag) {}

	private record Dungeons(@SerializedName("dungeon_types") @Nullable DungeonTypes types) {}

	private record DungeonTypes(@Nullable Floors catacombs, @SerializedName("master_catacombs") @Nullable Floors masterCatacombs) {}

	private record AccessoryBag(@SerializedName("highest_magical_power") @Nullable Integer highestMagicalPower) {}
}
