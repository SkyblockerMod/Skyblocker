package de.hysky.skyblocker.mixins.accessors;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {
	@Accessor("leftPos")
	int getX();

	@Accessor("topPos")
	int getY();

	@Accessor("leftPos")
	void setX(int x);

	@Accessor("topPos")
	void setY(int y);

	@Accessor
	int getImageWidth();

	@Accessor
	int getImageHeight();

	@Accessor("menu")
	@Mutable
	void setHandler(AbstractContainerMenu handler);

	@Invoker
	void invokeUpdateSlotWidgets();
}
