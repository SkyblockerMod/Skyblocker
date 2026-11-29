package de.hysky.skyblocker.mixins;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.renderer.GameRenderer;

import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.dungeon.DungeonMapTexture;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.render.GuiHelper;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
	@Inject(method = "render", at = @At("HEAD"))
	private void skyblocker$uploadDungeonMapBeforeRenderPasses(CallbackInfo ci) {
		DungeonMapTexture.uploadMapTexture();
	}

	@Inject(method = "close", at = @At("TAIL"))
	private void skyblocker$onGameRendererClose(CallbackInfo ci) {
		GuiHelper.close();
		DungeonMapTexture.close();
	}

	@ModifyReturnValue(method = "nightVisionScale", at = @At("RETURN"))
	private static float onGetNightVisionStrength(float original) {
		if (original == 1.0f && Utils.isOnSkyblock()) {
			var strength = SkyblockerConfigManager.get().uiAndVisuals.nightVisionStrength;
			if (strength == 0.0f) return 0.0f;
			return Math.clamp(strength / 100.0f, 0, 1);
		}
		return original;
	}

	@Inject(method = "render", at = @At(value = "CONSTANT", args = "stringValue=gui"))
	private void skyblocker$onRenderGui(CallbackInfo ci) {
		GuiHelper.updateScreenBlitTexture();
	}

	@Inject(method = "resize", at = @At("TAIL"))
	private void skyblocker$resize(CallbackInfo ci) {
		GuiHelper.onWindowResize();
	}
}
