package de.hysky.skyblocker.skyblock.dungeon.partyfinder;

import org.jspecify.annotations.Nullable;

import de.hysky.skyblocker.utils.RomanNumerals;

/**
 * A floor of the Catacombs.
 *
 * @param number the floor number, 0 for the entrance
 */
record DungeonFloor(int number, boolean masterMode) {
	private static final String[] INSTANCE_NAMES = {"ENTRANCE", "FLOOR_ONE", "FLOOR_TWO", "FLOOR_THREE", "FLOOR_FOUR", "FLOOR_FIVE", "FLOOR_SIX", "FLOOR_SEVEN"};

	/**
	 * @param dungeon the name of the dungeon in the party finder menus, such as {@code Master Mode The Catacombs}
	 * @param floor   the name of the floor in the party finder menus, such as {@code Floor VII} or {@code Entrance}
	 * @return the floor, or {@code null} if it isn't one of the Catacombs
	 */
	static @Nullable DungeonFloor parse(String dungeon, String floor) {
		if (!dungeon.contains("Catacombs")) return null;
		boolean masterMode = dungeon.contains("Master Mode");
		if (floor.equals("Entrance")) return new DungeonFloor(0, masterMode);

		String numeral = floor.replace("Floor ", "");
		if (!RomanNumerals.isValidRomanNumeral(numeral)) return null;
		int number = RomanNumerals.romanToDecimal(numeral);
		return number > 0 && number < INSTANCE_NAMES.length ? new DungeonFloor(number, masterMode) : null;
	}

	/**
	 * @return the name for the {@code /joininstance} command
	 */
	String instanceName() {
		return (masterMode ? "MASTER_CATACOMBS_" : "CATACOMBS_") + INSTANCE_NAMES[number];
	}

	@Override
	public String toString() {
		return number == 0 ? "E" : (masterMode ? "M" : "F") + number;
	}
}
