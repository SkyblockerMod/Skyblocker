package de.hysky.skyblocker.skyblock.auction.widgets;

import com.mojang.blaze3d.platform.InputConstants;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Updatable;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import de.hysky.skyblocker.skyblock.auction.SlotClickHandler;

// This is kinda excessive, but I thought it was a good idea
public class SliderWidget<E extends Enum<E> & SliderWidget.OptionInfo> extends AbstractWidget implements Updatable {
	private final SlotClickHandler clickSlot;
	private int button = InputConstants.MOUSE_BUTTON_LEFT;
	private int slotId = -1;

	protected E current;

	float posProgress;

	/**
	 * @param x             x position
	 * @param y             y position
	 * @param width         width
	 * @param height        height
	 * @param message       probably useless, just put the widget name
	 * @param clickSlot     the parent AuctionsBrowser
	 * @param defaultOption the default option <strong>should be the one at ordinal 0</strong>
	 */
	public SliderWidget(int x, int y, int width, int height, Component message, SlotClickHandler clickSlot, E defaultOption) {
		super(x, y, width, height, message);
		this.clickSlot = clickSlot;
		this.current = defaultOption;
		posProgress = current.getOffset();
	}

	@Override
	public void update(DeltaTracker deltaTracker) {
		if (posProgress < current.getOffset()) {
			posProgress += deltaTracker.getGameTimeDeltaTicks() * 5;
			if (posProgress > current.getOffset()) posProgress = current.getOffset();
		} else if (posProgress > current.getOffset()) {
			posProgress -= deltaTracker.getGameTimeDeltaTicks() * 5;
			if (posProgress < current.getOffset()) posProgress = current.getOffset();
		}
	}

	@Override
	protected void extractWidgetRenderState(GuiGraphicsExtractor graphics) {
		graphics.pose().pushMatrix();
		graphics.pose().translate(getX(), getY());

		int x = current.isVertical() ? 0 : Math.round(posProgress);
		int y = current.isVertical() ? Math.round(posProgress) : 0;

		int optionWidth = current.getOptionSize()[0];
		int optionHeight = current.getOptionSize()[1];

		graphics.blitSprite(GuiPipeline.TEXTURED, current.getBackTexture(), 0, 0, getWidth(), getHeight());
		if (isHovered()) {
			graphics.blitSprite(GuiPipeline.TEXTURED, current.getHoverTexture(), x, y, optionWidth, optionHeight);
		} else {
			graphics.blitSprite(GuiPipeline.TEXTURED, current.getOptionTexture(), x, y, optionWidth, optionHeight);
		}
		graphics.pose().popMatrix();
	}

	@Override
	public void onClick(MouseButtonEvent click, boolean doubled) {
		if (slotId == -1) return;
		clickSlot.click(slotId, button);
		super.onClick(click, doubled);
	}

	@Override
	protected boolean isValidClickButton(MouseButtonInfo input) {
		this.button = input.button();
		return super.isValidClickButton(input) || button == InputConstants.MOUSE_BUTTON_RIGHT;
	}

	public void setSlotId(int slotId) {
		this.slotId = slotId;
	}

	public void setCurrent(E current) {
		this.current = current;
	}

	@Override
	protected void updateWidgetNarration(NarrationElementOutput builder) {
	}

	public interface OptionInfo {
		boolean isVertical();

		/**
		 * @return The current option's position offset from the first option's position
		 */
		int getOffset();

		int[] getOptionSize();

		Identifier getOptionTexture();

		Identifier getBackTexture();

		Identifier getHoverTexture();

	}
}
