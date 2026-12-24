package de.hysky.skyblocker.skyblock.tabhud;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.KeyMapping;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.tabhud.screenbuilder.WidgetManager;
import de.hysky.skyblocker.utils.Utils;

public class TabHud {
	public static KeyMapping toggleSecondary;
	public static KeyMapping defaultTgl;

	@Init
	public static void init() {
		toggleSecondary = KeyMappingHelper.registerKeyMapping(
				new KeyMapping("key.skyblocker.toggleA",
						InputConstants.Type.KEYBOARD,
						InputConstants.KEY_Z,
						SkyblockerMod.KEYBINDING_CATEGORY));
		defaultTgl = KeyMappingHelper.registerKeyMapping(
				new KeyMapping("key.skyblocker.defaultTgl",
						InputConstants.Type.KEYBOARD,
						InputConstants.KEY_M,
						SkyblockerMod.KEYBINDING_CATEGORY));

		// Fabric API for 26.4 applies a replacer once, when the HUD layer is created, so check the conditions while rendering
		HudElementRegistry.replaceElement(VanillaHudElements.PLAYER_LIST, hudElement -> graphics -> {
			if (!Utils.isOnSkyblock() || TabHud.shouldRenderVanilla() || !WidgetManager.hasFancyTab()) hudElement.extractRenderState(graphics);
		});
	}

	public static boolean shouldRenderVanilla() {
		return defaultTgl.isDown() != SkyblockerConfigManager.get().uiAndVisuals.tabHud.showVanillaTabByDefault;
	}

	public static float getScaleFactor() {
		return SkyblockerConfigManager.get().uiAndVisuals.tabHud.tabHudScale / 100f;
	}
}
