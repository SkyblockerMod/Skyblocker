package de.hysky.skyblocker.skyblock.dungeon.partyfinder;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;

import de.hysky.skyblocker.config.configs.DungeonsConfig.DuplicateToKeep;
import de.hysky.skyblocker.skyblock.dungeon.DungeonClass;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GroupMemberTest {
	@BeforeAll
	public static void setup() {
		SharedConstants.tryDetectVersion();
		Bootstrap.bootStrap();
	}

	private static void check(boolean joinedStays, String reason, DuplicateToKeep toKeep, int joinedLevel, int currentLevel, @Nullable Integer joinedMagicalPower, @Nullable Integer currentMagicalPower, boolean replaceable) {
		GroupMember joined = new GroupMember("Joined", DungeonClass.ARCHER, joinedLevel, true);
		GroupMember current = new GroupMember("Current", DungeonClass.ARCHER, currentLevel, replaceable);
		assertEquals(new GroupMember.Comparison(joinedStays, reason), GroupMember.compare(joined, current, toKeep, joinedMagicalPower, currentMagicalPower));
	}

	@Test
	void testFirst() {
		check(false, "Duplicate Archer", DuplicateToKeep.FIRST, 40, 20, 900, 100, true);
	}

	@Test
	void testClassLevel() {
		check(true, "Duplicate Archer (Level 20/40), sorry!", DuplicateToKeep.HIGHER_CLASS_LEVEL, 40, 20, null, null, true);
		check(false, "Duplicate Archer (Level 20/40), sorry!", DuplicateToKeep.HIGHER_CLASS_LEVEL, 20, 40, null, null, true);
		// The first player stays on a tie
		check(false, "Duplicate Archer (Level 30/30)", DuplicateToKeep.HIGHER_CLASS_LEVEL, 30, 30, null, null, true);
	}

	@Test
	void testMagicalPower() {
		check(true, "Duplicate Archer (MP 500/800), sorry!", DuplicateToKeep.HIGHER_MAGICAL_POWER, 20, 40, 800, 500, true);
		// The class level is compared if the magical power is unknown
		check(false, "Duplicate Archer (Level 20/40), sorry!", DuplicateToKeep.HIGHER_MAGICAL_POWER, 20, 40, 800, null, true);
	}

	@Test
	void testNotReplaceable() {
		check(false, "Duplicate Archer", DuplicateToKeep.HIGHER_CLASS_LEVEL, 40, 20, null, null, false);
		check(false, "Duplicate Archer (Level 10/20), sorry!", DuplicateToKeep.HIGHER_CLASS_LEVEL, 10, 20, null, null, false);
	}

	@Test
	void testOnlyMissesOptional() {
		List<DungeonClass> noTank = List.of(DungeonClass.ARCHER, DungeonClass.BERSERK, DungeonClass.HEALER, DungeonClass.MAGE);
		List<DungeonClass> noTankAndHealer = List.of(DungeonClass.ARCHER, DungeonClass.BERSERK, DungeonClass.MAGE);
		assertTrue(GroupMember.onlyMissesOptional(noTank, List.of(DungeonClass.TANK)));
		assertTrue(GroupMember.onlyMissesOptional(noTank, List.of(DungeonClass.TANK, DungeonClass.HEALER)));
		assertTrue(GroupMember.onlyMissesOptional(noTankAndHealer, List.of(DungeonClass.TANK, DungeonClass.HEALER)));
		// The party still waits for a healer
		assertFalse(GroupMember.onlyMissesOptional(noTankAndHealer, List.of(DungeonClass.TANK)));
		assertFalse(GroupMember.onlyMissesOptional(noTank, List.of(DungeonClass.HEALER)));
		assertFalse(GroupMember.onlyMissesOptional(noTank, List.of()));
		assertFalse(GroupMember.onlyMissesOptional(DungeonClass.PLAYABLE, List.of()));
	}

	@Test
	void testFloor() {
		assertEquals("CATACOMBS_FLOOR_SEVEN", DungeonFloor.parse("The Catacombs", "Floor VII").instanceName());
		assertEquals("MASTER_CATACOMBS_FLOOR_ONE", DungeonFloor.parse("Master Mode The Catacombs", "Floor I").instanceName());
		assertEquals("CATACOMBS_ENTRANCE", DungeonFloor.parse("The Catacombs", "Entrance").instanceName());
		assertEquals("M7", DungeonFloor.parse("Master Mode The Catacombs", "Floor VII").toString());
		assertNull(DungeonFloor.parse("The Catacombs", "Any"));
		assertNull(DungeonFloor.parse("Kuudra", "Floor VII"));
		assertNull(DungeonFloor.parse("", ""));
	}
}
