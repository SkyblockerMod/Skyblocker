package de.hysky.skyblocker.skyblock.profileviewer.dungeons;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import de.hysky.skyblocker.SkyblockerMod;

public class DungeonFloorRunsWidget {
	private static final Font textRenderer = Minecraft.getInstance().font;
	private static final Identifier TEXTURE = SkyblockerMod.id("textures/gui/profile_viewer/dungeons_body.png");

	private static final String[] DUNGEONS = {"catacombs", "master_catacombs"};
	private JsonObject dungeonsStats;

	public DungeonFloorRunsWidget(JsonObject pProfile) {
		try {
			dungeonsStats = pProfile.getAsJsonObject("dungeons").getAsJsonObject("dungeon_types");
		} catch (Exception _) {}
	}

	public void extractRenderState(GuiGraphicsExtractor graphics, int x, int y) {
		graphics.blit(GuiPipeline.TEXTURED, TEXTURE, x, y, 0, 0, 109, 110, 109, 110);
		graphics.text(textRenderer, Component.literal("Floor Runs").withStyle(ChatFormatting.BOLD), x + 6, y + 4, Color.WHITE.getRGB(), true);

		int columnX = x + 4;
		int elementY = y + 15;
		for (String dungeon : DUNGEONS) {
			JsonObject dungeonData;
			try {
				dungeonData = dungeonsStats.getAsJsonObject(dungeon).getAsJsonObject("tier_completions");
				List<Map.Entry<String, JsonElement>> entries = new ArrayList<>(dungeonData.entrySet());
				entries.sort(Comparator.comparing(Map.Entry::getKey));

				for (Map.Entry<String, JsonElement> entry : entries) {
					if (entry.getKey().equals("total")) continue;

					String textToRender = String.format((dungeon.equals("catacombs") ? "§aF" : "§cM") + "%s§r %s", entry.getKey(), entry.getValue().getAsInt());
					graphics.text(textRenderer, textToRender, columnX + 2, elementY + 2, Color.WHITE.getRGB(), true);
					if (!entry.getKey().equals("0") && graphics.mouseX() >= columnX && graphics.mouseX() <= columnX + 40 && graphics.mouseY() >= elementY && graphics.mouseY() <= elementY + 9) {
						List<Component> tooltipText = new ArrayList<>();
						tooltipText.add(Component.literal("Personal Bests").withStyle(ChatFormatting.BOLD, ChatFormatting.LIGHT_PURPLE));

						JsonObject fastestTimes = dungeonsStats.getAsJsonObject(dungeon).getAsJsonObject("fastest_time_s");
						if (fastestTimes != null && fastestTimes.has(entry.getKey())) {
							tooltipText.add(Component.literal("S Run:  " + formatTime(fastestTimes.get(entry.getKey()).getAsLong())).withStyle(ChatFormatting.GOLD));
						}

						fastestTimes = dungeonsStats.getAsJsonObject(dungeon).getAsJsonObject("fastest_time_s_plus");
						if (fastestTimes != null && fastestTimes.has(entry.getKey())) {
							tooltipText.add(Component.literal("S+ Run: " + formatTime(fastestTimes.get(entry.getKey()).getAsLong())).withStyle(ChatFormatting.GOLD));
						}

						fastestTimes = dungeonsStats.getAsJsonObject(dungeon).getAsJsonObject("fastest_time");
						if (fastestTimes != null && fastestTimes.has(entry.getKey()) && tooltipText.size() == 1) {
							tooltipText.add(Component.literal("Completion:  " + formatTime(fastestTimes.get(entry.getKey()).getAsLong())).withStyle(ChatFormatting.GOLD));
						}

						graphics.setComponentTooltipForNextFrame(textRenderer, tooltipText, graphics.mouseX(), graphics.mouseY());
					}

					elementY += 11;
				}
				columnX += 52;
				elementY = y + 26;
			} catch (Exception _) {
				return;
			}
		}
	}

	private String formatTime(long milliseconds) {
		long seconds = milliseconds / 1000;
		long minutes = seconds / 60;
		seconds %= 60;
		return String.format("%2d:%02d", minutes, seconds);
	}
}
