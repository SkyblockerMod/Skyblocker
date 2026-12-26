package de.hysky.skyblocker.skyblock.item.background.adders;

import it.unimi.dsi.fastutil.ints.Int2ReferenceOpenHashMap;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.ItemStack;

import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.dungeon.SalvageHelper;
import de.hysky.skyblocker.skyblock.item.SkyblockItemRarity;
import de.hysky.skyblocker.skyblock.item.background.ColoredItemBackground;
import de.hysky.skyblocker.utils.container.ContainerSolverManager;

public class ItemRarityBackground extends ColoredItemBackground<SkyblockItemRarity> {
	@Override
	public boolean isEnabled() {
		// The salvage helper colors salvageable items by rarity, so backgrounds on other items would be confusing
		return SkyblockerConfigManager.get().general.itemInfoDisplay.itemRarityBackgrounds
				&& !(ContainerSolverManager.getCurrentSolver() instanceof SalvageHelper);
	}

	@Override
	protected SkyblockItemRarity getColorKey(ItemStack stack, Int2ReferenceOpenHashMap<SkyblockItemRarity> cache) {
		return stack.getSkyblockRarity();
	}

	@Override
	protected void extract(GuiGraphicsExtractor context, int x, int y, SkyblockItemRarity rarity) {
		if (rarity == SkyblockItemRarity.UNKNOWN) return;
		boolean useLegacy = SkyblockerConfigManager.get().general.itemInfoDisplay.itemRarityBackgroundsLegacyColors;
		context.blitSprite(RenderPipelines.GUI_TEXTURED, getSprite(), x, y, 16, 16,
				ARGB.color(
						SkyblockerConfigManager.get().general.itemInfoDisplay.itemBackgroundOpacity,
						useLegacy ? rarity.legacyColor : rarity.color
				)
		);
	}
}
