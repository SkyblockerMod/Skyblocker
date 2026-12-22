package de.hysky.skyblocker.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.client.gui.components.inventory.SlotGroup;

@Mixin(SlotGroup.class)
public interface SlotGroupInvoker {
	@Invoker("updateBounds")
	void invokeUpdateBounds();
}
