package de.hysky.skyblocker.mixins.dandelion;

import java.util.Optional;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * Dandelion's text wrapping visits each line with a callback that returns {@code null}. Since 26.4, text made of
 * several parts checks the callback's result after every part, so wrapping a styled config description crashed
 * the config screen. Return an empty {@link Optional} instead, which keeps the visit going as intended.
 */
@Mixin(targets = "net.azureaaron.dandelion.deps.moulconfig.platform.MoulConfigFontRenderer")
public class MoulConfigFontRendererMixin {

	@ModifyReturnValue(method = "lambda$splitText$1", at = @At("RETURN"))
	private static Optional<?> skyblocker$continueVisiting(@Nullable Optional<?> original) {
		return original != null ? original : Optional.empty();
	}
}
