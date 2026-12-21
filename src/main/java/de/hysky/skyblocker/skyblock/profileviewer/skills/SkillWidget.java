package de.hysky.skyblocker.skyblock.profileviewer.skills;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.skyblock.profileviewer.utils.LevelFinder;
import de.hysky.skyblocker.skyblock.profileviewer.utils.ProfileViewerUtils;
import de.hysky.skyblocker.skyblock.tabhud.util.Ico;
import de.hysky.skyblocker.utils.FlexibleItemStack;
import de.hysky.skyblocker.utils.Formatters;
import de.hysky.skyblocker.utils.render.GuiHelper;

public class SkillWidget {
	private final String SKILL_NAME;
	private final LevelFinder.LevelInfo SKILL_LEVEL;

	private static final Identifier BAR_FILL = SkyblockerMod.id("bars/bar_fill");
	private static final Identifier BAR_BACK = SkyblockerMod.id("bars/bar_back");

	private final FlexibleItemStack stack;
	private static final Font textRenderer = Minecraft.getInstance().font;
	private static final Map<String, FlexibleItemStack> SKILL_LOGO = Map.ofEntries(
			Map.entry("Combat", Ico.STONE_SWORD),
			Map.entry("Farming", Ico.GOLDEN_HOE),
			Map.entry("Mining", Ico.STONE_PICKAXE),
			Map.entry("Foraging", Ico.JUNGLE_SAPLING),
			Map.entry("Fishing", Ico.FISH_ROD),
			Map.entry("Enchanting", Ico.ENCHANTING_TABLE),
			Map.entry("Alchemy", Ico.BREWING_STAND),
			Map.entry("Taming", Ico.SPAWN_EGG),
			Map.entry("Carpentry", Ico.CRAFTING_TABLE),
			Map.entry("Catacombs", ProfileViewerUtils.createSkull("eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHBzOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzliNTY4OTViOTY1OTg5NmFkNjQ3ZjU4NTk5MjM4YWY1MzJkNDZkYjljMWIwMzg5YjhiYmViNzA5OTlkYWIzM2QifX19")),
			Map.entry("Runecraft", Ico.MAGMA_CREAM),
			Map.entry("Social", Ico.EMERALD)
	);
	private static final Object2IntMap<String> SKILL_CAP = Object2IntMap.ofEntries(
			Object2IntMap.entry("Combat", 60),
			Object2IntMap.entry("Farming", 60),
			Object2IntMap.entry("Mining", 60),
			Object2IntMap.entry("Foraging", 50),
			Object2IntMap.entry("Fishing", 50),
			Object2IntMap.entry("Enchanting", 60),
			Object2IntMap.entry("Alchemy", 50),
			Object2IntMap.entry("Taming", 60),
			Object2IntMap.entry("Carpentry", 50),
			Object2IntMap.entry("Catacombs", 50),
			Object2IntMap.entry("Runecraft", 25),
			Object2IntMap.entry("Social", 25)
	);
	private static final Object2IntMap<String> SOFT_SKILL_CAP = Object2IntMap.ofEntries(
			Object2IntMap.entry("Taming", 50),
			Object2IntMap.entry("Farming", 50)
	);

	private static final Object2IntMap<String> INFINITE = Object2IntMaps.singleton("Catacombs", 0);

	public SkillWidget(String skill, long xp, int playerCap) {
		this.SKILL_NAME = skill;
		this.SKILL_LEVEL = LevelFinder.getLevelInfo(skill, xp);
		if (SKILL_LEVEL.level >= SKILL_CAP.getInt(skill) && !INFINITE.containsKey(skill)) {
			SKILL_LEVEL.fill = 1;
			SKILL_LEVEL.level = SKILL_CAP.getInt(skill);
		}

		this.stack = SKILL_LOGO.getOrDefault(skill, Ico.BARRIER);
		if (playerCap != -1) {
			this.SKILL_LEVEL.level = Math.min(SKILL_LEVEL.level, (SOFT_SKILL_CAP.getInt(this.SKILL_NAME) + playerCap));
		}

	}

	public void extractRenderState(GuiGraphicsExtractor graphics, int x, int y) {
		graphics.item(this.stack.getStackOrThrow(), x + 3, y + 2);
		graphics.text(textRenderer, SKILL_NAME + " " + SKILL_LEVEL.level, x + 31, y + 2, Color.white.hashCode(), false);

		Color fillColor = Color.green;
		if (SKILL_LEVEL.level >= SKILL_CAP.getInt(SKILL_NAME)) {
			fillColor = Color.MAGENTA;
		}

		if ((SOFT_SKILL_CAP.containsKey(SKILL_NAME) && SKILL_LEVEL.level > SOFT_SKILL_CAP.getInt(SKILL_NAME))
				&& SKILL_LEVEL.level < SKILL_CAP.getInt(SKILL_NAME) && SKILL_LEVEL.fill == 1) {
			fillColor = Color.YELLOW;
		}

		graphics.blitSprite(GuiPipeline.TEXTURED, BAR_BACK, x + 30, y + 12, 75, 6);
		GuiHelper.nineSliceColored(graphics, BAR_FILL, x + 30, y + 12, (int) (75 * SKILL_LEVEL.fill), 6, fillColor);

		if (graphics.mouseX() > x + 30 && graphics.mouseX() < x + 105 && graphics.mouseY() > y + 10 && graphics.mouseY() < y + 19) {
			List<Component> tooltipText = new ArrayList<>();
			tooltipText.add(Component.literal(this.SKILL_NAME).withStyle(ChatFormatting.GREEN));
			tooltipText.add(Component.literal("XP: " + Formatters.INTEGER_NUMBERS.format(this.SKILL_LEVEL.xp)).withStyle(ChatFormatting.GOLD));
			graphics.setComponentTooltipForNextFrame(textRenderer, tooltipText, graphics.mouseX(), graphics.mouseY());
		}
	}
}
