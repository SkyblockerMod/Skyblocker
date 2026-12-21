package de.hysky.skyblocker.skyblock.itemlist.recipebook;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;

/**
 * Interface representing the methods needed to interact with the "display" part of a tab in the Skyblock recipe book.
 */
public interface RecipeAreaDisplay {
	void initialize(Minecraft client, int parentLeft, int parentTop);

	void extractRenderState(GuiGraphicsExtractor graphics, int x, int y);

	void extractTooltip(GuiGraphicsExtractor graphics, int x, int y);

	boolean mouseClicked(MouseButtonEvent click, boolean doubled);

	default boolean keyPressed(KeyEvent keyInput) {
		return false;
	}

	default void updateSearchResults(String query, FilterOption filterOption) {
		updateSearchResults(query, filterOption, false);
	}

	void updateSearchResults(String query, FilterOption filterOption, boolean refresh);
}
