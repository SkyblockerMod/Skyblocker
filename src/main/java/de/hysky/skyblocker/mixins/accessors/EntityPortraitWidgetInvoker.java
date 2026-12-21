package de.hysky.skyblocker.mixins.accessors;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.client.gui.screens.social.EntityPortraitWidget;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;

@Mixin(EntityPortraitWidget.class)
public interface EntityPortraitWidgetInvoker {

	@Invoker
	static EntityRenderState invokeExtractRenderState(Entity entity) {
		throw new UnsupportedOperationException();
	}
}
