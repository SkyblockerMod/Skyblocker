package de.hysky.skyblocker.skyblock.special;

import java.lang.ref.WeakReference;

import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.client.Minecraft;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;

import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.utils.render.state.ItemActivationTextRenderState;

public class SpecialEffects {
	private static final Minecraft CLIENT = Minecraft.getInstance();
	public static final RenderStateDataKey<ItemActivationTextRenderState> RENDER_STATE_KEY = RenderStateDataKey.create(() -> "Skyblocker Item Activation Text");
	public static WeakReference<ItemStack> ITEM = new WeakReference<>(ItemStack.EMPTY);

	protected static void displaySpecialEffect(ItemStack stack, SimpleParticleType particle) {
		ITEM = new WeakReference<>(SkyblockerConfigManager.get().general.specialEffects.displayItemName ? stack : ItemStack.EMPTY);
		if (CLIENT.player != null) {
			CLIENT.player.displayItemActivation(stack);
			CLIENT.particleEngine.createTrackingEmitter(CLIENT.player, particle, 30);
			CLIENT.player.playSound(SoundEvents.UI_TOAST_CHALLENGE_COMPLETE, 1, 1f);
		}
	}
}
