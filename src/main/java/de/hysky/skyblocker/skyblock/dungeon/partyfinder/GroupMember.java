package de.hysky.skyblocker.skyblock.dungeon.partyfinder;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;

import de.hysky.skyblocker.config.configs.DungeonsConfig.DuplicateToKeep;
import de.hysky.skyblocker.skyblock.dungeon.DungeonClass;

/**
 * Another player in the party.
 *
 * @param classLevel  0 if it is unknown
 * @param replaceable whether a better player with the same class can take the place of this one.
 *                    Players who were invited or already did a run with the party always stay.
 */
record GroupMember(String name, DungeonClass dungeonClass, int classLevel, boolean replaceable) {
	/**
	 * Decides which one of two players with the same class stays in the party.
	 *
	 * @param joined            the player who just joined
	 * @param current           the player who was there before
	 * @param joinedMagicalPower  {@code null} if it is unknown, class levels are compared if one of them is
	 * @param currentMagicalPower {@code null} if it is unknown, class levels are compared if one of them is
	 */
	static Comparison compare(GroupMember joined, GroupMember current, DuplicateToKeep toKeep, @Nullable Integer joinedMagicalPower, @Nullable Integer currentMagicalPower) {
		String reason = "Duplicate " + joined.dungeonClass.displayName();
		if (toKeep == DuplicateToKeep.FIRST) return new Comparison(false, reason);

		boolean useMagicalPower = toKeep == DuplicateToKeep.HIGHER_MAGICAL_POWER && joinedMagicalPower != null && currentMagicalPower != null;
		int joinedValue = useMagicalPower ? joinedMagicalPower : joined.classLevel;
		int currentValue = useMagicalPower ? currentMagicalPower : current.classLevel;
		boolean joinedIsBetter = joinedValue > currentValue;
		// The values would look wrong if the better player has to leave
		if (joinedIsBetter && !current.replaceable) return new Comparison(false, reason);

		reason += " (%s %d/%d)".formatted(useMagicalPower ? "MP" : "Level", Math.min(joinedValue, currentValue), Math.max(joinedValue, currentValue));
		if (joinedValue != currentValue) reason += ", sorry!";
		return new Comparison(joinedIsBetter, reason);
	}

	/**
	 * @param taken    the classes that are already in the party
	 * @param optional the classes that the party doesn't wait for
	 * @return whether some classes are missing, but all of them are optional
	 */
	static boolean onlyMissesOptional(Collection<DungeonClass> taken, Collection<DungeonClass> optional) {
		List<DungeonClass> missing = DungeonClass.PLAYABLE.stream().filter(dungeonClass -> !taken.contains(dungeonClass)).toList();
		return !missing.isEmpty() && optional.containsAll(missing);
	}

	/**
	 * @param joinedStays whether the player who just joined replaces the other one
	 * @param reason      why the other player has to leave
	 */
	record Comparison(boolean joinedStays, String reason) {}
}
