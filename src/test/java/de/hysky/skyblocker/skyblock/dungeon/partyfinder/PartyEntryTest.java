package de.hysky.skyblocker.skyblock.dungeon.partyfinder;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import net.minecraft.ChatFormatting;
import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;
import net.minecraft.server.Bootstrap;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PartyEntryTest {
	@BeforeAll
	public static void setup() {
		SharedConstants.tryDetectVersion();
		Bootstrap.bootStrap();
	}

	@Test
	void testKnownLockReasons() {
		assertTrue(PartyEntry.isLockReason(Component.literal("Requires Catacombs Level 32!")));
		assertTrue(PartyEntry.isLockReason(Component.literal("§cRequires a Class at Level 29!")));
		assertTrue(PartyEntry.isLockReason(Component.literal("Complete previous floor first!")));
	}

	@Test
	void testRedLockReasons() {
		Component red = Component.literal("Something new!").withStyle(ChatFormatting.RED);
		assertTrue(PartyEntry.isLockReason(red));
		assertTrue(PartyEntry.isLockReason(Component.empty().append(red)));
		assertTrue(PartyEntry.isLockReason(Component.empty().append("").append(red)));
	}

	@Test
	void testOtherLines() {
		assertFalse(PartyEntry.isLockReason(Component.empty()));
		assertFalse(PartyEntry.isLockReason(Component.literal("Click to join!").withStyle(ChatFormatting.YELLOW)));
		assertFalse(PartyEntry.isLockReason(Component.literal("Note: Requires Catacombs Level 32!")));
		// A member
		assertFalse(PartyEntry.isLockReason(Component.empty().append(Component.literal(" Steve: Mage (30)").withStyle(ChatFormatting.RED))));
	}
}
