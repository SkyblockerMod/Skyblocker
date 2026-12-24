package de.hysky.skyblocker.skyblock;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;

import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.utils.Utils;

public final class HideStatusEffectOverlay {
	@Init
	public static void init() {
		// Fabric API for 26.4 applies a replacer once, when the HUD layer is created, so check the conditions while rendering
		HudElementRegistry.replaceElement(VanillaHudElements.MOB_EFFECTS, hudElement -> graphics -> {
			if (!Utils.isOnSkyblock() || !SkyblockerConfigManager.get().uiAndVisuals.hideStatusEffectOverlay) hudElement.extractRenderState(graphics);
		});
	}
}
