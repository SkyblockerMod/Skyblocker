package de.hysky.skyblocker.skyblock.dungeon;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SelectedDungeonClassTest {
	@BeforeAll
	public static void setup() {
		SharedConstants.tryDetectVersion();
		Bootstrap.bootStrap();
	}

	@Test
	void testTabWidget() {
		assertEquals(DungeonClass.ARCHER, SelectedDungeonClass.fromTab(List.of("Dungeons:", "Catacombs 26: 44.1%", "Archer 29: 45.2%")));
		assertEquals(DungeonClass.MAGE, SelectedDungeonClass.fromTab(List.of("Mage 50: MAX")));
	}

	@Test
	void testTabWithoutSelectedClass() {
		assertEquals(DungeonClass.UNKNOWN, SelectedDungeonClass.fromTab(List.of()));
		assertEquals(DungeonClass.UNKNOWN, SelectedDungeonClass.fromTab(List.of("Dungeons:", "Catacombs 26: 44.1%", "[300] Tank")));
		assertEquals(DungeonClass.UNKNOWN, SelectedDungeonClass.fromTab(List.of("Mage 50: MAX", "Archer 29: 1%")));
	}

	@Test
	void testMessages() {
		assertEquals(DungeonClass.TANK, SelectedDungeonClass.fromMessage("You have selected the Tank Dungeon Class!", "Steve"));
		assertEquals(DungeonClass.HEALER, SelectedDungeonClass.fromMessage("Party Finder > Steve joined the dungeon group! (Healer Level 30)", "Steve"));
		assertEquals(DungeonClass.BERSERK, SelectedDungeonClass.fromMessage("Party Finder > Steve set their class to Berserk Level 28!", "Steve"));
	}

	@Test
	void testMessagesOfOthers() {
		assertEquals(DungeonClass.UNKNOWN, SelectedDungeonClass.fromMessage("Party Finder > Alex joined the dungeon group! (Healer Level 30)", "Steve"));
		assertEquals(DungeonClass.UNKNOWN, SelectedDungeonClass.fromMessage("Party > Steve: You have selected the Tank Dungeon Class!", "Steve"));
	}
}
