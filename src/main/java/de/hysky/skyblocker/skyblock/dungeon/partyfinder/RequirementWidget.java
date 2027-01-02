package de.hysky.skyblocker.skyblock.dungeon.partyfinder;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;
import net.minecraft.util.Mth;

import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.config.configs.DungeonsConfig;

/**
 * A requirement for the players of a party which is checked by the mod instead of Hypixel.
 * Looks like {@link OptionDropdownWidget} and {@link RangedValueWidget}.
 */
abstract class RequirementWidget extends AbstractWidget {
	private static final int BOX_Y = 10;
	private static final int BOX_HEIGHT = 15;

	private RequirementWidget(int x, int y, int width, String translationKey) {
		super(x, y, width, BOX_Y + BOX_HEIGHT, Component.translatable(translationKey));
		setTooltip(Tooltip.create(Component.translatable(translationKey + ".@Tooltip")));
	}

	protected static DungeonsConfig.PartyRequirements getRequirements() {
		return SkyblockerConfigManager.get().dungeons.partyRequirements;
	}

	protected abstract String getValueText();

	/**
	 * @return how much of the box is filled, from 0 to 1
	 */
	protected float getFill() {
		return 0;
	}

	@Override
	protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
		Font font = Minecraft.getInstance().font;
		int boxTop = getY() + BOX_Y;
		graphics.text(font, getMessage().copy().withStyle(ChatFormatting.GOLD), getX() + 2, getY() + 1, CommonColors.WHITE, false);
		graphics.fill(getX(), boxTop, getRight(), boxTop + BOX_HEIGHT, active ? 0xFFF0F0F0 : CommonColors.GRAY);
		graphics.fill(getX() + 1, boxTop + 1, getRight() - 1, boxTop + BOX_HEIGHT - 1, CommonColors.BLACK);
		graphics.fill(getX() + 1, boxTop + 1, getX() + 1 + (int) ((width - 2) * getFill()), boxTop + BOX_HEIGHT - 1, 0xFF404040);
		graphics.text(font, getValueText(), getX() + 4, boxTop + 4, active ? CommonColors.WHITE : CommonColors.GRAY, true);
	}

	@Override
	protected void updateWidgetNarration(NarrationElementOutput builder) {
		defaultButtonNarrationText(builder);
	}

	static class MinimumCompletion extends RequirementWidget {
		MinimumCompletion(int x, int y, int width) {
			super(x, y, width, "skyblocker.config.dungeons.partyRequirements.minimumCompletion");
		}

		@Override
		protected String getValueText() {
			return getRequirements().minimumCompletion.toString();
		}

		@Override
		public void onClick(MouseButtonEvent click, boolean doubled) {
			DungeonsConfig.MinimumCompletion[] values = DungeonsConfig.MinimumCompletion.values();
			DungeonsConfig.MinimumCompletion next = values[(getRequirements().minimumCompletion.ordinal() + 1) % values.length];
			SkyblockerConfigManager.update(config -> config.dungeons.partyRequirements.minimumCompletion = next);
		}
	}

	/**
	 * The config is only saved when the mouse is released.
	 */
	private abstract static class Slider extends RequirementWidget {
		private final int min;
		private final int max;
		private final int step;
		protected int value;

		private Slider(int x, int y, int width, String translationKey, int min, int max, int step, int value) {
			super(x, y, width, translationKey);
			this.min = min;
			this.max = max;
			this.step = step;
			this.value = value;
		}

		@Override
		protected float getFill() {
			return (float) (value - min) / (max - min);
		}

		private void setFromMouse(double mouseX) {
			double progress = Mth.clamp((mouseX - getX()) / width, 0, 1);
			value = min + (int) Math.round(progress * (max - min) / step) * step;
		}

		@Override
		public void onClick(MouseButtonEvent click, boolean doubled) {
			setFromMouse(click.x());
		}

		@Override
		protected void onDrag(MouseButtonEvent click, double offsetX, double offsetY) {
			setFromMouse(click.x());
		}
	}

	static class MaximumTime extends Slider {
		MaximumTime(int x, int y, int width) {
			super(x, y, width, "skyblocker.config.dungeons.partyRequirements.maximumTime", 120, DungeonStats.NO_TIME_LIMIT, 5, getRequirements().maximumTime);
		}

		@Override
		protected String getValueText() {
			return value >= DungeonStats.NO_TIME_LIMIT ? Component.translatable("skyblocker.partyFinder.noTimeLimit").getString() : DungeonStats.formatTime(value);
		}

		@Override
		protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
			// Only S and S+ runs have a time
			active = getRequirements().minimumCompletion.compareTo(DungeonsConfig.MinimumCompletion.S) >= 0;
			super.extractWidgetRenderState(graphics, mouseX, mouseY, a);
		}

		@Override
		public void onRelease(MouseButtonEvent click) {
			SkyblockerConfigManager.update(config -> config.dungeons.partyRequirements.maximumTime = value);
		}
	}

	static class MinimumMagicalPower extends Slider {
		MinimumMagicalPower(int x, int y, int width) {
			super(x, y, width, "skyblocker.config.dungeons.partyRequirements.minimumMagicalPower", 0, 2000, 10, getRequirements().minimumMagicalPower);
		}

		@Override
		protected String getValueText() {
			return value == 0 ? Component.translatable("skyblocker.partyFinder.noMinimum").getString() : String.valueOf(value);
		}

		@Override
		public void onRelease(MouseButtonEvent click) {
			SkyblockerConfigManager.update(config -> config.dungeons.partyRequirements.minimumMagicalPower = value);
		}
	}
}
