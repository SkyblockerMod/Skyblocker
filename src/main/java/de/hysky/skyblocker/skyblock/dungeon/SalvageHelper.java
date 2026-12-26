package de.hysky.skyblocker.skyblock.dungeon;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;

import net.azureaaron.networth.NetworthResult;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.museum.MuseumItemCache;
import de.hysky.skyblocker.utils.ItemUtils;
import de.hysky.skyblocker.utils.container.SimpleContainerSolver;
import de.hysky.skyblocker.utils.networth.NetworthCalculator;
import de.hysky.skyblocker.utils.render.gui.ColorHighlight;

public class SalvageHelper extends SimpleContainerSolver {
	/**
	 * Pattern to match dungeon items that are salvageable, using a negative lookahead to exclude dungeon items.
	 */
	private static final Pattern DUNGEON_SALVAGABLE = Pattern.compile("DUNGEON(?! ITEM)");

	public SalvageHelper() {
		super("^Salvage Items");
	}

	@Override
	public List<ColorHighlight> getColors(Int2ObjectMap<ItemStack> slots) {
		int inventoryStart = slots.size() - Inventory.INVENTORY_SIZE;
		List<ColorHighlight> highlights = new ArrayList<>();
		for (Int2ObjectMap.Entry<ItemStack> entry : slots.int2ObjectEntrySet()) {
			int slot = entry.getIntKey();
			ItemStack stack = entry.getValue();
			if (isSalvageable(stack)) {
				highlights.add(new ColorHighlight(slot, ARGB.color(128, stack.getSkyblockRarity().color)));
			} else if (slot >= inventoryStart && !stack.isEmpty()) {
				// Dim other items in the player's inventory so that the salvageable ones stand out
				highlights.add(ColorHighlight.gray(slot));
			}
		}
		return highlights;
	}

	private boolean isSalvageable(ItemStack stack) {
		return ItemUtils.getLoreLineIfContainsMatch(stack, DUNGEON_SALVAGABLE) != null
				&& isPriceWithinRange(stack)
				&& wasDonatedToMuseum(stack);
	}

	/**
	 * Checks if the price of the item is within the range of 0 to 100,000 coins, which should be safe to salvage.
	 */
	private boolean isPriceWithinRange(ItemStack stack) {
		NetworthResult result = NetworthCalculator.getItemNetworth(stack);
		return result.price() > 0 && result.price() < 100_000;
	}

	private boolean wasDonatedToMuseum(ItemStack stack) {
		if (!SkyblockerConfigManager.get().dungeons.onlyHighlightDonatedItems) return true;

		String itemId = stack.getSkyblockId();
		return MuseumItemCache.hasItemInMuseum(itemId);
	}

	@Override
	public boolean isEnabled() {
		return SkyblockerConfigManager.get().dungeons.salvageHelper;
	}

	@Override
	public boolean chestInventoryOnly() {
		return false;
	}
}
