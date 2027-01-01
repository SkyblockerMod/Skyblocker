package de.hysky.skyblocker.skyblock.slayers;

import java.util.EnumSet;
import java.util.Objects;
import java.util.Set;

import org.jspecify.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;

import de.hysky.skyblocker.annotations.RegisterWidget;
import de.hysky.skyblocker.skyblock.tabhud.util.Ico;
import de.hysky.skyblocker.skyblock.tabhud.widget.ElementBasedWidget;
import de.hysky.skyblocker.skyblock.tabhud.widget.element.ElementCollector;
import de.hysky.skyblocker.skyblock.tabhud.widget.element.Elements;
import de.hysky.skyblocker.skyblock.tabhud.widget.element.TextureTextElement;
import de.hysky.skyblocker.utils.Formatters;
import de.hysky.skyblocker.utils.Location;

@RegisterWidget
public class SlayerHudWidget extends ElementBasedWidget {
	private static final Set<Location> AVAILABLE_LOCATIONS = EnumSet.of(Location.CRIMSON_ISLE, Location.HUB, Location.SPIDERS_DEN, Location.THE_END, Location.THE_PARK, Location.THE_RIFT, Location.GALATEA);
	private static final Minecraft CLIENT = Minecraft.getInstance();
	private static final int TEXTURE_SIZE = 16;
	private static @Nullable SlayerHudWidget instance;

	public SlayerHudWidget() {
		super(Component.literal("Slayer").withStyle(ChatFormatting.DARK_PURPLE, ChatFormatting.BOLD), TextColor.DARK_PURPLE.getValue(), new Information("hud_slayer", Component.literal("Slayer HUD"), AVAILABLE_LOCATIONS));
		instance = this;
		update();
	}

	@Override
	public boolean shouldUpdateBeforeRendering() {
		return true;
	}

	public static SlayerHudWidget getInstance() {
		return Objects.requireNonNull(instance, "SlayerHudWidget not initialized");
	}

	@Override
	public boolean shouldRender() {
		return SlayerManager.isInSlayerQuest();
	}

	@Override
	public void updateContent() {
		SlayerManager.SlayerQuest slayerQuest = SlayerManager.getSlayerQuest();
		if (CLIENT.player == null || slayerQuest == null) return;

		SlayerType slayerType = slayerQuest.slayerType;
		SlayerTier slayerTier = slayerQuest.slayerTier;
		int level = slayerQuest.level;
		int bossesNeeded = slayerQuest.bossesNeeded;

		Component slayerName = Component.literal(slayerType.bossName + " " + slayerTier).withStyle(slayerTier.color);
		addElement(new TextureTextElement(slayerName, slayerType.texture, TEXTURE_SIZE, TEXTURE_SIZE));

		if (level == slayerType.maxLevel) {
			addElement(Elements.iconTextComponent(Ico.EXPERIENCE_BOTTLE, Component.literal("XP: ").append(Component.translatable("skyblocker.slayer.hud.levelMaxed").withStyle(ChatFormatting.GREEN))));
		} else if (level >= 0) {
			int nextMilestone = slayerType.levelMilestones[level];
			int currentXP = nextMilestone - slayerQuest.xpRemaining;
			addSimpleIcoText(Ico.EXPERIENCE_BOTTLE, "XP: ", ChatFormatting.LIGHT_PURPLE, Formatters.INTEGER_NUMBERS.format(currentXP) + "/" + Formatters.INTEGER_NUMBERS.format(nextMilestone));

			if (bossesNeeded > 0) {
				addElement(Elements.iconTextComponent(Ico.NETHER_STAR, Component.translatable("skyblocker.slayer.hud.levelUpIn", Component.literal(Formatters.INTEGER_NUMBERS.format(bossesNeeded)).withStyle(ChatFormatting.LIGHT_PURPLE))));
			}
		}
	}

	@Override
	protected void updateConfigContent(ElementCollector collector) {
		SlayerType slayerType = SlayerType.REVENANT;
		SlayerTier slayerTier = SlayerTier.V;

		Component slayerName = Component.literal(slayerType.bossName + " " + slayerTier).withStyle(slayerTier.color);
		collector.addElement(new TextureTextElement(slayerName, slayerType.texture, TEXTURE_SIZE, TEXTURE_SIZE));
		collector.addSimpleIcoText(Ico.EXPERIENCE_BOTTLE, "XP: ", ChatFormatting.LIGHT_PURPLE, "100,000/400,000");
		collector.addElement(Elements.iconTextComponent(Ico.NETHER_STAR, Component.translatable("skyblocker.slayer.hud.levelUpIn", Component.literal("200").withStyle(ChatFormatting.LIGHT_PURPLE))));
	}
}
