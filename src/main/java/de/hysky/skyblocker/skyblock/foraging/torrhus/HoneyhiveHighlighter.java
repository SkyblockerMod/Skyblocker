package de.hysky.skyblocker.skyblock.foraging.torrhus;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.blockentity.AbstractSignRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.foraging.AbstractBlockHighlighter;
import de.hysky.skyblocker.utils.ColorUtils;
import de.hysky.skyblocker.utils.Utils;

public final class HoneyhiveHighlighter extends AbstractBlockHighlighter {
	private static final HoneyhiveHighlighter INSTANCE = new HoneyhiveHighlighter();

	private HoneyhiveHighlighter() {
		// Beehives attached to protected trees aren't Honeyhives and can be identifed since they're attached above via a Birch Fence
		BiPredicate<ClientLevel, BlockPos> posPredicate = (level, pos) -> !level.getBlockState(pos.above()).is(Blocks.BIRCH_FENCE);
		Predicate<BlockState> statePredicate = state -> state.is(Blocks.BEE_NEST) && state.getValueOrElse(BeehiveBlock.HONEY_LEVEL, 0) == BeehiveBlock.MAX_HONEY_LEVELS;

		super(posPredicate, statePredicate, ColorUtils.getFloatComponents(AbstractSignRenderer.BRIGHT_TEXT_COLORS.blue()));
	}

	@Init
	public static void initClass() {
		INSTANCE.init();
	}

	@Override
	protected boolean shouldProcess() {
		return Utils.isInTorrhusCanyon() && SkyblockerConfigManager.get().foraging.torrhusCanyon.enableHoneyhiveHighlighter;
	}
}
