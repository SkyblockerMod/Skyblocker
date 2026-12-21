package de.hysky.skyblocker.skyblock.profileviewer2.widgets;

import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;

import de.hysky.skyblocker.skyblock.profileviewer2.LoadingInformation;
import de.hysky.skyblocker.skyblock.profileviewer2.model.ApiProfile;
import de.hysky.skyblocker.skyblock.profileviewer2.model.ProfileMember;
import de.hysky.skyblocker.skyblock.profileviewer2.utils.PrimitiveTypeUtils;
import de.hysky.skyblocker.skyblock.tabhud.util.Ico;
import de.hysky.skyblocker.utils.Formatters;
import de.hysky.skyblocker.utils.data.constants.ConstantData;
import de.hysky.skyblocker.utils.data.constants.EmblemConstants;
import de.hysky.skyblocker.utils.data.constants.EmblemConstants.Emblem;
import de.hysky.skyblocker.utils.render.GuiHelper;

public final class SkillsInfoBoxWidget extends BasicInfoBoxWidget {
	private static final int INFO_OFFSET = 2;
	private final LoadingInformation info;

	public SkillsInfoBoxWidget(int width, int height, LoadingInformation info) {
		super(width, height);
		this.info = info;
	}

	@Override
	protected void extractWidgetRenderState(GuiGraphicsExtractor graphics) {
		super.extractWidgetRenderState(graphics);

		Font font = Minecraft.getInstance().font;
		ApiProfile profile = this.info.profile();
		ProfileMember member = this.info.member();

		final int mouseX = graphics.mouseX();
		final int mouseY = graphics.mouseY();
		final int x = this.getX() + INFO_OFFSET;
		int y = this.getY() + INFO_OFFSET;
		final int textYStep = font.lineHeight + 1;

		List<Component> tooltip = null;

		// Profile name
		graphics.pose().pushMatrix();
		// Offset by 1 upwards so that the painting does not intersect the joined text
		graphics.pose().translate(x, y - 1);
		graphics.pose().scale(0.75f);
		graphics.fakeItem(Ico.PAINTING.getStackOrThrow(), 0, 0);
		graphics.pose().popMatrix();

		// The item is scaled down to 12x12 so we use 12 as the base x offset and offset by 2 more so that there's space between the text and icon
		Component profileText = Component.literal(profile.cuteName).withStyle(ChatFormatting.UNDERLINE);
		graphics.text(font, profileText, x + 12 + 2, y, CommonColors.WHITE);

		// Offset all following elements by 1 to ensure that the joined text does not "clash" with the underline
		y += 1;

		// Joined
		Instant firstJoin = Instant.ofEpochMilli(member.profile.firstJoin);
		int firstJoinYear = Instant.ofEpochMilli(member.profile.firstJoin)
				.atZone(ZoneId.systemDefault())
				.getYear();
		Component joinedText = Component.empty()
				.append(Component.literal("Joined: ").withStyle(ChatFormatting.GREEN))
				.append(String.valueOf(firstJoinYear));
		y += textYStep;
		graphics.text(font, joinedText, x, y, CommonColors.WHITE);

		// Add the date as a tooltip when the text is hovered over
		if (GuiHelper.pointIsInArea(mouseX, mouseY, x, y, x + font.width(joinedText), y + font.lineHeight)) {
			tooltip = List.of(Component.literal(Formatters.DATE_FORMATTER.format(firstJoin)));
		}

		// SkyBlock Emblem
		y += textYStep;
		Optional<Emblem> emblem = ConstantData.getEmblemConstants().fromId(member.levelling.selectedEmblem);
		Component emblemText = Component.empty()
				.append(Component.literal("Emblem: ").withStyle(ChatFormatting.GREEN))
				.append(emblem.map(EmblemConstants.Emblem::display)
						.orElseGet(() -> Component.literal("None")));
		graphics.text(font, emblemText, x, y, CommonColors.WHITE);

		if (emblem.isPresent() && GuiHelper.pointIsInArea(mouseX, mouseY, x, y, x + font.width(emblemText), y + font.lineHeight)) {
			tooltip = List.of(Component.literal(emblem.get().name()));
		}

		// Skill Average
		y += textYStep;
		Component skillAverageText = Component.empty()
				.append(Component.literal("Skill Avg: ").withStyle(ChatFormatting.GREEN))
				.append(Formatters.FLOAT_NUMBERS.format(member.playerData.getSkillAverage(this.info)));
		graphics.text(font, skillAverageText, x, y, CommonColors.WHITE);

		// Purse
		y += textYStep;
		Component purseText = Component.empty()
				.append(Component.literal("Purse: ").withStyle(ChatFormatting.GOLD))
				.append(Formatters.SHORT_DOUBLE_NUMBERS.format(member.currencies.coinsInPurse));
		graphics.text(font, purseText, x, y, CommonColors.WHITE);

		// Bank
		y += textYStep;
		// Sum both the profile bank and the personal bank
		double bank = profile.banking.balance + PrimitiveTypeUtils.coerceDouble(member.profile.personalBankAccount);
		Component bankText = Component.empty()
				.append(Component.literal("Bank: ").withStyle(ChatFormatting.GOLD))
				.append(Formatters.SHORT_DOUBLE_NUMBERS.format(bank));
		graphics.text(font, bankText, x, y, CommonColors.WHITE);

		// Show bank breakdown when the player has a personal bank
		if (GuiHelper.pointIsInArea(mouseX, mouseY, x, y, x + font.width(bankText), y + font.lineHeight) && member.profile.personalBankAccount != null) {
			List<Component> bankTooltip = new ArrayList<>();
			bankTooltip.add(Component.literal("Personal: " + Formatters.INTEGER_NUMBERS.format(PrimitiveTypeUtils.coerceDouble(member.profile.personalBankAccount))).withStyle(ChatFormatting.RED));
			bankTooltip.add(Component.literal("Co-op: " + Formatters.INTEGER_NUMBERS.format(profile.banking.balance)).withStyle(ChatFormatting.GOLD));
			bankTooltip.add(Component.literal("Total: " + Formatters.INTEGER_NUMBERS.format(bank)).withStyle(ChatFormatting.YELLOW));

			tooltip = bankTooltip;
		}

		if (tooltip != null) {
			graphics.setComponentTooltipForNextFrame(font, tooltip, mouseX, mouseY);
		}
	}
}
