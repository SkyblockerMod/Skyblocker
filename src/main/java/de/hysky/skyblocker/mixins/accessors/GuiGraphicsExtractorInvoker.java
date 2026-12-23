package de.hysky.skyblocker.mixins.accessors;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.render.TextureSetup;

@Mixin(GuiGraphicsExtractor.class)
public interface GuiGraphicsExtractorInvoker {

	@Invoker
	void invokeInnerFill(GuiPipeline pipeline, TextureSetup textureSetup, int x0, int y0, int x1, int y1, int colour1, @Nullable Integer colour2);

	@Accessor
	void setDeferredTooltip(@Nullable Runnable deferredTooltip);
}
