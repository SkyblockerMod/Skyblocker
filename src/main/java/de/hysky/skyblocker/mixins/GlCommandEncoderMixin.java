package de.hysky.skyblocker.mixins;

import java.nio.ByteBuffer;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.backend.opengl.DirectStateAccess;
import com.mojang.renderpearl.backend.opengl.GlBuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import de.hysky.skyblocker.mixins.accessors.DirectStateAccessInvoker;

@Mixin(targets = "com.mojang.renderpearl.backend.opengl.GlCommandEncoder")
public class GlCommandEncoderMixin {

	@WrapWithCondition(method = "writeToBuffer", at = @At(value = "INVOKE", target = "Lcom/mojang/renderpearl/backend/opengl/DirectStateAccess;bufferSubData(IJLjava/nio/ByteBuffer;I)V"))
	private static boolean skyblocker$replaceBufferData(DirectStateAccess manager, int buffer, long offset, ByteBuffer data, int usage, @Local(name = "slice") GpuBufferSlice slice) {
		// Buffers made with glBufferStorage (canPersistentMap) are immutable, so glBufferData on them is GL_INVALID_OPERATION
		if (offset == 0 && slice.length() == slice.buffer().size() && !((GlBuffer) slice.buffer()).canPersistentMap) {
			((DirectStateAccessInvoker) manager).invokeBufferData(buffer, data, slice.buffer().usage());

			return false;
		}

		return true;
	}
}
