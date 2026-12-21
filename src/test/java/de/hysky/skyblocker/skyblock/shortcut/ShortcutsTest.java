package de.hysky.skyblocker.skyblock.shortcut;

import java.util.List;
import java.util.Map;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.serialization.JsonOps;
import it.unimi.dsi.fastutil.objects.Object2ObjectMaps;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import net.minecraft.SharedConstants;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.server.Bootstrap;

import de.hysky.skyblocker.SkyblockerMod;

public class ShortcutsTest {
	private static final String SHORTCUTS_JSON_OLD = "{\"commands\":{\"/s\":\"/skyblock\"},\"commandArgs\":{\"/pa\":\"/p accept\"}}";
	private static final String SHORTCUTS_JSON = "{\"commands\":{\"/s\":\"/skyblock\"},\"commandArgs\":{\"/pa\":\"/p accept\"},\"keyBindings\":{\"key.keyboard.k\":\"/skyblock\"}}";
	private static final String SHORTCUTS_JSON_KEY_COMBO = "{\"commands\":{\"/s\":\"/skyblock\"},\"commandArgs\":{\"/pa\":\"/p accept\"},\"keyBindings\":{\"key.keyboard.s + key.keyboard.k\":\"/skyblock\",\"key.keyboard.p + key.keyboard.v\":\"/pv\"}}";

	@BeforeAll
	public static void setup() {
		SharedConstants.tryDetectVersion();
		Bootstrap.bootStrap();
	}

	@Test
	void testShortcutsParse() {
		Shortcuts.ShortcutsRecord expected = new Shortcuts.ShortcutsRecord(Object2ObjectMaps.singleton("/s", "/skyblock"), Object2ObjectMaps.singleton("/pa", "/p accept"), Object2ObjectMaps.singleton(new ShortcutKeyBinding(List.of(fromKeyCode(InputConstants.KEY_K, -1))), "/skyblock"));
		Shortcuts.ShortcutsRecord shortcuts = Shortcuts.ShortcutsRecord.CODEC.parse(JsonOps.INSTANCE, SkyblockerMod.GSON.fromJson(SHORTCUTS_JSON, JsonObject.class)).getOrThrow();

		Assertions.assertEquals(expected, shortcuts);
	}

	@Test
	void testShortcutsParseKeyCombo() {
		Shortcuts.ShortcutsRecord expected = new Shortcuts.ShortcutsRecord(Object2ObjectMaps.singleton("/s", "/skyblock"), Object2ObjectMaps.singleton("/pa", "/p accept"), new Object2ObjectOpenHashMap<>(Map.of(new ShortcutKeyBinding(List.of(fromKeyCode(InputConstants.KEY_S, -1), fromKeyCode(InputConstants.KEY_K, -1))), "/skyblock", new ShortcutKeyBinding(List.of(fromKeyCode(InputConstants.KEY_P, -1), fromKeyCode(InputConstants.KEY_V, -1))), "/pv")));
		Shortcuts.ShortcutsRecord shortcuts = Shortcuts.ShortcutsRecord.CODEC.parse(JsonOps.INSTANCE, SkyblockerMod.GSON.fromJson(SHORTCUTS_JSON_KEY_COMBO, JsonObject.class)).getOrThrow();

		Assertions.assertEquals(expected, shortcuts);
	}

	@Test
	void testShortcutsEncode() {
		Shortcuts.ShortcutsRecord shortcuts = new Shortcuts.ShortcutsRecord(Object2ObjectMaps.singleton("/s", "/skyblock"), Object2ObjectMaps.singleton("/pa", "/p accept"), Object2ObjectMaps.singleton(new ShortcutKeyBinding(List.of(fromKeyCode(InputConstants.KEY_K, -1))), "/skyblock"));
		String shortcutsJson = SkyblockerMod.GSON_COMPACT.toJson(Shortcuts.ShortcutsRecord.CODEC.encodeStart(JsonOps.INSTANCE, shortcuts).getOrThrow());

		Assertions.assertEquals(SHORTCUTS_JSON, shortcutsJson);
	}

	@Test
	void testShortcutsEncodeKeyCombo() {
		Shortcuts.ShortcutsRecord shortcuts = new Shortcuts.ShortcutsRecord(Object2ObjectMaps.singleton("/s", "/skyblock"), Object2ObjectMaps.singleton("/pa", "/p accept"), new Object2ObjectOpenHashMap<>(Map.of(new ShortcutKeyBinding(List.of(fromKeyCode(InputConstants.KEY_S, -1), fromKeyCode(InputConstants.KEY_K, -1))), "/skyblock", new ShortcutKeyBinding(List.of(fromKeyCode(InputConstants.KEY_P, -1), fromKeyCode(InputConstants.KEY_V, -1))), "/pv")));
		JsonElement shortcutsJson = Shortcuts.ShortcutsRecord.CODEC.encodeStart(JsonOps.INSTANCE, shortcuts).getOrThrow();

		Assertions.assertEquals(SkyblockerMod.GSON.fromJson(SHORTCUTS_JSON_KEY_COMBO, JsonObject.class), shortcutsJson); // Convert to json to prevent issues with hash map iteration order
	}

	@Test
	void testShortcutsModify() {
		Shortcuts.ShortcutsRecord shortcuts = Shortcuts.ShortcutsRecord.CODEC.parse(JsonOps.INSTANCE, SkyblockerMod.GSON.fromJson(SHORTCUTS_JSON_OLD, JsonObject.class)).getOrThrow();
		shortcuts.keyBindings().put(new ShortcutKeyBinding(List.of(fromKeyCode(InputConstants.KEY_S, -1), fromKeyCode(InputConstants.KEY_K, -1))), "/skyblock");
		shortcuts.keyBindings().put(new ShortcutKeyBinding(List.of(fromKeyCode(InputConstants.KEY_P, -1), fromKeyCode(InputConstants.KEY_V, -1))), "/pv");
		JsonElement shortcutsJson = Shortcuts.ShortcutsRecord.CODEC.encodeStart(JsonOps.INSTANCE, shortcuts).getOrThrow();

		Assertions.assertEquals(SkyblockerMod.GSON.fromJson(SHORTCUTS_JSON_KEY_COMBO, JsonObject.class), shortcutsJson); // Convert to json to prevent issues with hash map iteration order
	}

	@Test
	void testPressedKeysNoLeakOnKeyRepeat() {
		InputConstants.Key w = fromKeyCode(InputConstants.KEY_W, -1);
		InputConstants.Key leftMouse = InputConstants.Type.MOUSE.getOrCreate(InputConstants.MOUSE_BUTTON_LEFT);

		Shortcuts.setKeyPressed(w, true);
		for (int i = 0; i < 10; i++) {
			Shortcuts.setKeyPressed(leftMouse, true);
			Shortcuts.setKeyPressed(w, true); // key repeat
			Shortcuts.setKeyPressed(leftMouse, false);
		}
		Shortcuts.setKeyPressed(w, false);

		Assertions.assertEquals(List.of(), Shortcuts.pressedKeys);
	}

	private static InputConstants.Key fromKeyCode(int key, int scancode) {
		return InputConstants.getKey(new KeyEvent(key, scancode, 0, false));
	}
}
