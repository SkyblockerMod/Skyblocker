package de.hysky.skyblocker.skyblock.dwarven.profittrackers.corpse;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CorpseLootResourcefulTest {
	private static final String NOTICE = "LUCKY! Your Resourceful perk saved your key from being consumed!";

	@Test
	void savedKeySurvivesSerialization() {
		JsonObject input = JsonParser.parseString("{\"corpseType\":\"vanguard\",\"rewards\":[],\"timestamp\":0,\"profit\":0,\"keySaved\":true}").getAsJsonObject();
		CorpseLoot loot = CorpseLoot.CODEC.parse(JsonOps.INSTANCE, input).getOrThrow();
		JsonObject output = CorpseLoot.CODEC.encodeStart(JsonOps.INSTANCE, loot).getOrThrow().getAsJsonObject();
		Assertions.assertTrue(output.has("keySaved"));
		Assertions.assertTrue(output.get("keySaved").getAsBoolean());
		Assertions.assertEquals(0, loot.keyPrice());
	}

	@Test
	void oldHistoryDefaultsToKeyConsumed() {
		JsonObject input = JsonParser.parseString("{\"corpseType\":\"vanguard\",\"rewards\":[],\"timestamp\":0,\"profit\":0}").getAsJsonObject();
		Assertions.assertFalse(CorpseLoot.CODEC.parse(JsonOps.INSTANCE, input).getOrThrow().keySaved());
	}

	@Test
	void associatesOnlyTheNextMatchingLootHeader() {
		ResourcefulMessageTracker tracker = new ResourcefulMessageTracker();
		Assertions.assertFalse(tracker.onMessage(NOTICE, 1));
		Assertions.assertFalse(tracker.onMessage("▬▬▬▬▬▬", 2));
		Assertions.assertTrue(tracker.onMessage("  VANGUARD CORPSE LOOT!", 3));
		Assertions.assertFalse(tracker.onMessage("  VANGUARD CORPSE LOOT!", 4));
		tracker.onMessage(NOTICE, 5);
		tracker.onMessage("Unrelated message", 6);
		Assertions.assertFalse(tracker.onMessage("  VANGUARD CORPSE LOOT!", 7));
		tracker.onMessage(NOTICE, 8);
		Assertions.assertFalse(tracker.onMessage("  VANGUARD CORPSE LOOT!", 6_000_000_008L));
	}
}
