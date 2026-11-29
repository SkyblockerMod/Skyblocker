package de.hysky.skyblocker.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ItemActivation;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.client.renderer.state.level.BlockBreakingRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.dwarven.BlockBreakPrediction;
import de.hysky.skyblocker.skyblock.special.SpecialEffects;
import de.hysky.skyblocker.utils.render.state.ItemActivationTextRenderState;

@Mixin(LevelExtractor.class)
public class LevelExtractorMixin {
	@Shadow
	@Final
	private Minecraft minecraft;

	@WrapOperation(method = "extractBlockDestroyAnimation", at = @At(value = "NEW", target = "(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Lnet/minecraft/client/renderer/state/level/BlockBreakingRenderState;"))
	private BlockBreakingRenderState skyblocker$addBlockBreakingProgressRenderState(BlockPos pos, BlockState state, int progress, Operation<BlockBreakingRenderState> original) {
		if (SkyblockerConfigManager.get().mining.blockBreakPrediction.enabled) {
			int pingModifiedProgress = BlockBreakPrediction.getBlockBreakPrediction(pos, progress);
			return new BlockBreakingRenderState(pos, state, pingModifiedProgress);

		}
		//if the setting is not enabled do not modify anything
		else {
			return original.call(pos, state, progress);
		}
	}

	@Inject(method = "extractPlayerState", at = @At(value = "FIELD", target = "Lnet/minecraft/client/renderer/state/level/PlayerRenderState;itemActivation:Lnet/minecraft/client/renderer/state/level/PlayerRenderState$ItemActivationRenderState;", opcode = Opcodes.PUTFIELD, shift = At.Shift.AFTER))
	private void skyblocker$extractItemActivationText(CallbackInfo ci, @Local(name = "state") PlayerRenderState state, @Local(name = "activation") ItemActivation activation) {
		if (!ItemStack.matches(SpecialEffects.ITEM.get(), activation.item())) {
			return;
		}

		FormattedCharSequence text = activation.item().getHoverName().getVisualOrderText();
		int width = this.minecraft.font.width(text);
		ItemActivationTextRenderState activationTextRenderState = new ItemActivationTextRenderState(text, width);

		state.setData(SpecialEffects.RENDER_STATE_KEY, activationTextRenderState);
	}
}
