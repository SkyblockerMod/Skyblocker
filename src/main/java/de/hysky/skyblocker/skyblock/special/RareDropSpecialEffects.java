package de.hysky.skyblocker.skyblock.special;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;

import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.itemlist.ItemRepository;
import de.hysky.skyblocker.utils.FlexibleItemStack;
import de.hysky.skyblocker.utils.SkyBlockIcons;
import de.hysky.skyblocker.utils.Utils;

public class RareDropSpecialEffects {
	private static final Logger LOGGER = LoggerFactory.getLogger(RareDropSpecialEffects.class);
	private static final Pattern MAGIC_FIND_PATTERN = Pattern.compile("^(?!.*:)(?:RARE|VERY RARE|CRAZY RARE|INSANE) DROP!\\s+\\(?(?<item>.+?)\\)?(?:\\s+\\(\\+\\d+%? ?"+SkyBlockIcons.MAGIC_FIND+" Magic Find\\))?$");
	private static final Pattern OVERBLOOM_PATTERN = Pattern.compile("^RARE CROP!\\s+(?<crop>[\\w\\s]+)\\s+\\(\\+\\d+(?:\\.\\d+)?" + SkyBlockIcons.OVERBLOOM + "\\).*");

	@Init
	public static void init() {
		ClientReceiveMessageEvents.ALLOW_GAME.register(RareDropSpecialEffects::displayRareDropEffect);
	}

	private static boolean displayRareDropEffect(Component message, boolean overlay) {
		if (Utils.isOnSkyblock() && SkyblockerConfigManager.get().general.specialEffects.rareDropEffects && !overlay) {

			try {
				String stringForm = message.getString();
				Matcher magicFindMatcher = MAGIC_FIND_PATTERN.matcher(stringForm);

				if (magicFindMatcher.matches()) {
					triggerDropEffect(magicFindMatcher.group("item"));

					return true;
				}

				Matcher overbloomMatcher = OVERBLOOM_PATTERN.matcher(stringForm);

				if (overbloomMatcher.matches()) {
					triggerDropEffect(overbloomMatcher.group("crop"));
				}
			} catch (Exception e) { //In case there's a regex failure or something else bad happens
				LOGGER.error("[Skyblocker Special Effects] An unexpected exception was encountered: ", e);
			}
		}

		return true;
	}

	private static void triggerDropEffect(String itemName) {
		FlexibleItemStack stack = getStackFromName(itemName);

		if (stack != null && stack.getStack() != null && !stack.getStack().isEmpty()) {
			SpecialEffects.displaySpecialEffect(stack.getStackOrThrow(), ParticleTypes.SCRAPE);
		}
	}

	private static @Nullable FlexibleItemStack getStackFromName(String itemName) {
		String itemId = switch (itemName) {
			//Mythological Ritual
			case "Enchanted Book (Chimera I)" -> "ULTIMATE_CHIMERA;1";
			case "Fateful Stinger" -> "FATEFUL_STINGER";
			case "Manti-core" -> "MANTI_CORE";
			case "Minos Relic" -> "MINOS_RELIC";
			case "Shimmering Wool" -> "SHIMMERING_WOOL";

			//Slayer
			//Zombie
			case "Scythe Blade" -> "SCYTHE_BLADE";
			case "Shredded Sinew" -> "SHARD_OF_THE_SHREDDED";
			case "Severed Hand" -> "SEVERED_HAND";
			case "Warden Heart" -> "WARDEN_HEART";
			//Spider
			case "Shriveled Wasp" -> "SHRIVELED_WASP";
			case "Digested Mosquito" -> "DIGESTED_MOSQUITO";
			case "Ensnared Snail" -> "ENSNARED_SNAIL";
			case "Primordial Eye" -> "PRIMORDIAL_EYE";
			//Wolf
			case "Nature Spirit" -> "NATURE_SPIRIT";
			case "Pointy Eye" -> "POINTY_EYE";
			case "Soul of the Omega" -> "SOUL_OF_THE_OMEGA";
			case "Plasma Nucleus" -> "PLASMA_NUCLEUS";
			//Enderman
			case "End Stone Idol" -> "END_STONE_IDOL";
			case "Judgement Core" -> "JUDGEMENT_CORE";
			//Blaze
			case "High Class Archfiend Dice" -> "HIGH_CLASS_ARCHFIEND_DICE";
			case "Sharpness VII" -> "SHARPNESS;7";

			//Fishing
			case "Prince's Crown Jewel" -> " PRINCES_CROWN_JEWEL";
			case "Pocket-sized Igloo" -> "POCKET_SIZED_IGLOO";
			case "Radioactive Vial" -> "RADIOACTIVE_VIAL";
			case "Tiki Mask" -> "TIKI_MASK";
			case "Titanoboa Shed" -> "TITANOBOA_SHED";
			//Farming
			case "Ray of Helios" -> "RAY_OF_HELIOS";
			default -> "NONE";
		};
		if ("NONE".equals(itemId)) return null;
		FlexibleItemStack stack = ItemRepository.getItemStack(itemId);
		if (stack == null) {
			LOGGER.warn("[Skyblocker Special Effects] Couldn't find item '{}' (id: '{}'). NEU Repo Files imported: {}", itemName, itemId, ItemRepository.filesImported());
		}

		return stack;
	}
}
