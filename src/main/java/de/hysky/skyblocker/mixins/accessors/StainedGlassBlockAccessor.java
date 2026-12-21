package de.hysky.skyblocker.mixins.accessors;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.StainedGlassBlock;
import net.minecraft.world.level.block.StainedGlassPaneBlock;

@Mixin({ StainedGlassBlock.class, StainedGlassPaneBlock.class })
public interface StainedGlassBlockAccessor {
	@Accessor("color")
	DyeColor getColorField();
}
