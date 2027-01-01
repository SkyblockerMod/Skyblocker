package de.hysky.skyblocker.skyblock.slayers.boss.sven;

import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.jspecify.annotations.Nullable;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.decoration.ArmorStand;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.annotations.RegisterWidget;
import de.hysky.skyblocker.skyblock.slayers.SlayerManager;
import de.hysky.skyblocker.skyblock.slayers.SlayerType;
import de.hysky.skyblocker.skyblock.tabhud.util.Ico;
import de.hysky.skyblocker.skyblock.tabhud.widget.ElementBasedWidget;
import de.hysky.skyblocker.skyblock.tabhud.widget.element.ElementCollector;
import de.hysky.skyblocker.skyblock.tabhud.widget.element.Elements;
import de.hysky.skyblocker.skyblock.tabhud.widget.element.TextureTextElement;
import de.hysky.skyblocker.utils.Location;

import static de.hysky.skyblocker.skyblock.slayers.SlayerManager.getEntityArmorStands;

@RegisterWidget
public class SvenHud extends ElementBasedWidget {
	protected static final Set<Location> AVAILABLE_LOCATIONS = EnumSet.of(Location.HUB, Location.THE_PARK, Location.GALATEA);
	private static final List<String> ALPHA_PUPS = List.of("Warrior Wolf", "Ranger Wolf", "Howling Wolf", "Explosive Wolf");
	private static final Map<String, Identifier> HEAD_ICON = Map.ofEntries(
			Map.entry("Warrior Wolf", SkyblockerMod.id("textures/gui/profile_viewer/warrior-wolf.png")),
			Map.entry("Ranger Wolf", SkyblockerMod.id("textures/gui/profile_viewer/ranger-wolf.png")),
			Map.entry("Howling Wolf", SkyblockerMod.id("textures/gui/profile_viewer/howling-wolf.png")),
			Map.entry("Explosive Wolf", SkyblockerMod.id("textures/gui/profile_viewer/explosive-wolf.png"))
	);
	private static final ConcurrentHashMap<String, WolfPup> WOLVES = new ConcurrentHashMap<>();
	private static @Nullable ArmorStand bloodFrenzyStand = null;

	public SvenHud() {
		super(Component.literal("Sven Slayer").withStyle(ChatFormatting.DARK_AQUA, ChatFormatting.BOLD), TextColor.DARK_AQUA.getValue(), new Information("sven_slayer", Component.literal("Sven Slayer"), AVAILABLE_LOCATIONS));
	}

	@Override
	public boolean shouldRender() {
		return bloodFrenzyStand != null || !WOLVES.isEmpty();
	}

	@Override
	public boolean shouldUpdateBeforeRendering() {
		return true;
	}

	public static boolean onEntityUpdate(ArmorStand armorStand) {
		SlayerManager.BossFight bossFight = SlayerManager.getBossFight();
		SlayerManager.SlayerQuest quest = SlayerManager.getSlayerQuest();
		if (quest == null || bossFight == null || !quest.slayerType.equals(SlayerType.SVEN)) return false;
		int slayerTier = quest.slayerTier.ordinal();

		// Check Alpha Pups
		// Each tier spawns as many pups as its tier number, except tier 5 which spawns only 4.
		// For example, tier 3 spawns 3 pups. (Note: slayerTier is zero-based)
		if ((slayerTier < 4 && WOLVES.size() < slayerTier + 1) || (slayerTier == 4 && WOLVES.size() < 4)) {
			String entityName = armorStand.getName().getString();
			String username = Minecraft.getInstance().getUser().getName();
			if (entityName.contains(username)) {
				for (ArmorStand stand : getEntityArmorStands(armorStand, 1f, 1.5f, 1f)) {
					String standName = stand.getName().getString();
					String wolfName = ALPHA_PUPS.stream().filter(standName::contains).findAny().orElse(null);
					if (wolfName != null && !WOLVES.containsKey(wolfName)) {
						WOLVES.put(wolfName, new WolfPup(stand, HEAD_ICON.get(wolfName)));
						return true;
					}
				}
			}
		}

		// Check BloodFrenzy ArmorStand
		String text = armorStand.getPlainTextName();
		if (bloodFrenzyStand == null && text.length() == 5 && text.contains(":")) {
			for (ArmorStand stand : getEntityArmorStands(bossFight.armorStand, 1.5f)) {
				if (stand == armorStand) {
					bloodFrenzyStand = armorStand;
					return true;
				}
			}
		}

		return false;
	}

	@Override
	public void updateContent() {
		if (bloodFrenzyStand != null) {
			if (bloodFrenzyStand.isAlive()) {
				int count = 0;
				for (Component sibling : bloodFrenzyStand.getDisplayName().getSiblings()) {
					if (sibling.getString().contains("\uE02F")) {
						String str = sibling.getString().trim();
						count = Character.getNumericValue(str.charAt(str.length() - 1));
						break;
					}
				}
				addElement(Elements.iconTextComponent(Ico.MUTTON, Component.literal("Bloodfrenzy: \uE02F" + count).withColor(TextColor.RED)));
			} else {
				bloodFrenzyStand = null;
			}
		}

		for (Map.Entry<String, WolfPup> entry : WOLVES.entrySet()) {
			WolfPup wolf = entry.getValue();
			if (!wolf.armorStand.isAlive()) {
				WOLVES.remove(entry.getKey());
			} else {
				MutableComponent displayName = Component.empty();
				wolf.armorStand.getDisplayName().getSiblings().stream().skip(6).forEach(displayName::append);
				addElement(new TextureTextElement(displayName, wolf.texture, 16, 16));
			}
		}
	}

	@Override
	protected void updateConfigContent(ElementCollector collector) {
		collector.addElement(Elements.iconTextComponent(Ico.MUTTON, Component.literal("Bloodfrenzy: \uE02F3").withColor(TextColor.RED)));
		Component healthText = Component.literal("625k").withColor(TextColor.GREEN).append("/").append(Component.literal("625k").withColor(TextColor.GREEN)).append(Component.literal("❤").withColor(TextColor.RED));
		collector.addElement(new TextureTextElement(Component.literal("Ranger Wolf ").withColor(TextColor.GREEN).append(healthText), HEAD_ICON.get("Ranger Wolf"), 16, 16));
		collector.addElement(new TextureTextElement(Component.literal("Howling Wolf ").withColor(TextColor.BLUE).append(healthText), HEAD_ICON.get("Howling Wolf"), 16, 16));
		collector.addElement(new TextureTextElement(Component.literal("Warrior Wolf ").withColor(TextColor.RED).append(healthText), HEAD_ICON.get("Warrior Wolf"), 16, 16));
	}

	public record WolfPup(ArmorStand armorStand, Identifier texture) {}
}
