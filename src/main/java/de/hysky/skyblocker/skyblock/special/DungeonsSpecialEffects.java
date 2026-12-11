package de.hysky.skyblocker.skyblock.special;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.mojang.logging.LogUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;

import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.itemlist.ItemRepository;
import de.hysky.skyblocker.utils.FlexibleItemStack;
import de.hysky.skyblocker.utils.Utils;

public class DungeonsSpecialEffects {
	private static final Logger LOGGER = LogUtils.getLogger();
	// Singleplayer (in IDE) Test Command: /tellraw @p "\u0020\u0020\u0020RARE REWARD! Recombobulator 3000"
	private static final Pattern DUNGEON_CHEST_PATTERN = Pattern.compile("^\\s{3,}(?!.*:)(?:RARE REWARD!\\s+)?(?<item>.+)$");

	@Init
	public static void init() {
		ClientReceiveMessageEvents.ALLOW_GAME.register(DungeonsSpecialEffects::displayRareDropEffect);
	}

	private static boolean displayRareDropEffect(Component message, boolean overlay) {
		if (!Utils.isOnSkyblock() || overlay || !SkyblockerConfigManager.get().general.specialEffects.rareDungeonDropEffects) {
			return true;
		}

		try {
			String stringForm = message.getString();
			Matcher matcher = DUNGEON_CHEST_PATTERN.matcher(stringForm);

			if (matcher.matches()) {
				FlexibleItemStack stack = getStackFromName(matcher.group("item"));

				if (stack != null && stack.getStack() != null && !stack.getStackOrThrow().isEmpty()) {
					SpecialEffects.displaySpecialEffect(stack.getStackOrThrow(), ParticleTypes.PORTAL);
				}
			}
		} catch (Exception e) { // In case there's a regex failure or something else bad happens
			LOGGER.error("[Skyblocker Special Effects] An unexpected exception was encountered!", e);
		}

		return true;
	}

	private static @Nullable FlexibleItemStack getStackFromName(String itemName) {
		String itemId = switch (itemName) {
			case "Recombobulator 3000" -> "RECOMBOBULATOR_3000";

			//M3
			case "First Master Star" -> "FIRST_MASTER_STAR";

			//M4
			case "Second Master Star" -> "SECOND_MASTER_STAR";
			case "Spirit Mask" -> "SPIRIT_MASK";

			//M5
			case "Third Master Star" -> "THIRD_MASTER_STAR";
			case "Shadow Fury" -> "SHADOW_FURY";

			//M6
			case "Giant's Sword" -> "GIANTS_SWORD";
			case "Fourth Master Star" -> "FOURTH_MASTER_STAR";
			case "Enchanted Book (Giant Killer VII)" -> "GIANT_KILLER;7";

			//M7
			case "Necron Dye" -> "NECRON_DYE";
			case "Dark Claymore" -> "DARK_CLAYMORE";
			case "Necron's Handle", "Shiny Necron's Handle" -> "NECRON_HANDLE";
			case "Master Skull - Tier 5" -> "MASTER_SKULL_TIER_5";
			case "Shadow Warp" -> "SHADOW_WARP_SCROLL";
			case "Wither Shield" -> "WITHER_SHIELD_SCROLL";
			case "Implosion" -> "IMPLOSION_SCROLL";
			case "Fifth Master Star" -> "FIFTH_MASTER_STAR";
			default -> "NONE";
		};

		return ItemRepository.getItemStack(itemId);
	}
}
