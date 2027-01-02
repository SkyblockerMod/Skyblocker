package de.hysky.skyblocker.skyblock.dungeon.partyfinder;

import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import net.minecraft.SharedConstants;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.server.Bootstrap;

import de.hysky.skyblocker.config.configs.DungeonsConfig;
import de.hysky.skyblocker.config.configs.DungeonsConfig.MinimumCompletion;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DungeonStatsTest {
	private static final String UUID = "069a79f444e94726a5befca90e38aaf5";
	/** F7: S in 5:00 and S+ in 6:40. F6: completed. F5: only S. M7: nothing. */
	private static final String PROFILES = """
			{"success": true, "profiles": [
				{"selected": false, "members": {"%1$s": {"dungeons": {"dungeon_types": {}}}}},
				{"members": {
					"other": {"dungeons": {}},
					"%1$s": {"leveling": {"experience": 1}, "accessory_bag_storage": {"highest_magical_power": 700, "selected_power": "x"}, "dungeons": {"secrets": 5, "dungeon_types": {
						"catacombs": {
							"tier_completions": {"5": 2, "6": 3.0, "7": 10, "total": 15},
							"fastest_time_s": {"5": 200000, "7": 300000, "best": 200000},
							"fastest_time_s_plus": {"7": 400000},
							"best_runs": {"7": [{"timestamp": 1}]}
						},
						"master_catacombs": {}
					}}}
				}, "selected": true}
			]}
			""".formatted(UUID);

	@BeforeAll
	public static void setup() {
		SharedConstants.tryDetectVersion();
		Bootstrap.bootStrap();
	}

	private static String check(int floor, boolean masterMode, MinimumCompletion minimumCompletion, int maximumTime) {
		DungeonsConfig.PartyRequirements requirements = new DungeonsConfig.PartyRequirements();
		requirements.minimumCompletion = minimumCompletion;
		requirements.maximumTime = maximumTime;
		return getKey(DungeonStats.parse(PROFILES, UUID).orElseThrow().getUnmetRequirement("Steve", new DungeonFloor(floor, masterMode), requirements));
	}

	private static String getKey(DungeonStats.@Nullable UnmetRequirement unmet) {
		if (unmet == null) return "";
		String key = ((TranslatableContents) unmet.message().getContents()).getKey();
		return key.substring(key.lastIndexOf('.') + 1);
	}

	@Test
	void testMagicalPower() {
		DungeonStats stats = DungeonStats.parse(PROFILES, UUID).orElseThrow();
		DungeonFloor floor = new DungeonFloor(7, false);
		DungeonsConfig.PartyRequirements requirements = new DungeonsConfig.PartyRequirements();
		assertTrue(requirements.isEmpty());
		requirements.minimumMagicalPower = 700;
		assertFalse(requirements.isEmpty());
		assertEquals("", getKey(stats.getUnmetRequirement("Steve", floor, requirements)));
		requirements.minimumMagicalPower = 710;
		assertEquals("notEnoughMagicalPower", getKey(stats.getUnmetRequirement("Steve", floor, requirements)));
		// Unknown magical power is not an unmet requirement
		assertEquals("", getKey(new DungeonStats(null, null, null).getUnmetRequirement("Steve", floor, requirements)));
	}

	@Test
	void testReasons() {
		DungeonStats stats = DungeonStats.parse(PROFILES, UUID).orElseThrow();
		DungeonsConfig.PartyRequirements requirements = new DungeonsConfig.PartyRequirements();
		requirements.minimumCompletion = MinimumCompletion.S_PLUS;
		requirements.maximumTime = 360;
		assertEquals("S+ on F7 (6:40/6:00)", stats.getUnmetRequirement("Steve", new DungeonFloor(7, false), requirements).reason());
		assertEquals("No S+ on F6", stats.getUnmetRequirement("Steve", new DungeonFloor(6, false), requirements).reason());
		assertEquals("No completion on M7", stats.getUnmetRequirement("Steve", new DungeonFloor(7, true), requirements).reason());
	}

	@Test
	void testCompletion() {
		assertEquals("", check(6, false, MinimumCompletion.COMPLETED, 900));
		assertEquals("notCompleted", check(4, false, MinimumCompletion.COMPLETED, 900));
		assertEquals("notCompleted", check(7, true, MinimumCompletion.COMPLETED, 900));
		assertEquals("", check(7, true, MinimumCompletion.NONE, 120));
	}

	@Test
	void testScore() {
		assertEquals("", check(7, false, MinimumCompletion.S_PLUS, 900));
		assertEquals("", check(5, false, MinimumCompletion.S, 900));
		assertEquals("noScore", check(5, false, MinimumCompletion.S_PLUS, 900));
		assertEquals("noScore", check(6, false, MinimumCompletion.S, 900));
	}

	@Test
	void testTime() {
		assertEquals("", check(7, false, MinimumCompletion.S_PLUS, 400));
		assertEquals("tooSlow", check(7, false, MinimumCompletion.S_PLUS, 395));
		assertEquals("", check(7, false, MinimumCompletion.S, 300));
		assertEquals("tooSlow", check(7, false, MinimumCompletion.S, 295));
		// The time doesn't matter without a score
		assertEquals("", check(7, false, MinimumCompletion.COMPLETED, 120));
	}

	@Test
	void testMissingData() {
		assertTrue(DungeonStats.parse("{\"success\": true, \"profiles\": null}", UUID).isEmpty());
		assertTrue(DungeonStats.parse(PROFILES, "other").isEmpty());
		assertTrue(DungeonStats.parse("{}", UUID).isEmpty());
	}

	@Test
	void testTimeFormat() {
		assertEquals("9:05", DungeonStats.formatTime(545));
	}
}
