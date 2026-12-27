package de.hysky.skyblocker.skyblock.end;

import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.foraging.AbstractBlockHighlighter;
import de.hysky.skyblocker.utils.ColorUtils;
import de.hysky.skyblocker.utils.Utils;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;

public class EnderNodes extends AbstractBlockHighlighter {
	public static final EnderNodes INSTANCE = new EnderNodes();

	protected EnderNodes() {
		super((_, pos) -> pos.getX() > -600, state -> state.is(Blocks.DYED_TERRACOTTA.purple()), () -> SkyblockerConfigManager.get().otherLocations.end.enderNodeWaypointType, ColorUtils.getFloatComponents(DyeColor.CYAN));
	}

	@Init
	public static void initClass() {
		INSTANCE.init();
	}

	@Override
	protected boolean shouldProcess() {
		return SkyblockerConfigManager.get().otherLocations.end.enableEnderNodeHelper && Utils.isInTheEnd();
	}
}
