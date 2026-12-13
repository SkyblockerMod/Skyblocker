package de.hysky.skyblocker.skyblock.chat.filters;

import org.junit.jupiter.api.Test;

import de.hysky.skyblocker.utils.SkyBlockIcons;

public class SkyMallFilterTest extends ChatFilterTest<SkyMallFilter> {

	SkyMallFilterTest() {
		super(new SkyMallFilter());
	}

	@Test
	void testBuffChanged() {
		assertMatches("New day! Your Sky Mall buff changed!");
	}

	@Test
	void testBuff() {
		assertMatches(String.format("New buff: Gain +100%s Mining Speed.", SkyBlockIcons.MINING_SPEED));
		assertMatches(String.format("New buff: Gain +50%s Mining Fortune.", SkyBlockIcons.MINING_FORTUNE));
		assertMatches("New buff: Gain +15% more Powder while mining.");
		assertMatches("New buff: -20% Pickaxe Ability cooldowns.");
		assertMatches("New buff: 10x chance to find Golden and Diamond Goblins.");
		assertMatches("New buff: Gain 5x Titanium drops.");
		// As of 2026-12-13 this buff's chat message does not end with a period unlike the others .-.
		assertMatches("New buff: Gain 5x Titanium drops");
	}

	@Test
	void testToggleSkyMall() {
		assertMatches("You can disable this messaging by toggling Sky Mall in your /hotm!");
	}
}
