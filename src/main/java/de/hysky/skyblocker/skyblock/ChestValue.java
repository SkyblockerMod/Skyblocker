package de.hysky.skyblocker.skyblock;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import it.unimi.dsi.fastutil.doubles.DoubleBooleanPair;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.compatibility.CatharsisCompatibility;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.config.configs.DungeonsConfig;
import de.hysky.skyblocker.config.configs.UIAndVisualsConfig;
import de.hysky.skyblocker.mixins.accessors.AbstractContainerScreenAccessor;
import de.hysky.skyblocker.skyblock.crimson.CrimsonFaction;
import de.hysky.skyblocker.skyblock.crimson.kuudra.Kuudra;
import de.hysky.skyblocker.skyblock.crimson.kuudra.KuudraProfileData;
import de.hysky.skyblocker.skyblock.hunting.Attribute;
import de.hysky.skyblocker.skyblock.hunting.Attributes;
import de.hysky.skyblocker.skyblock.hunting.HuntingBoxHelper;
import de.hysky.skyblocker.skyblock.item.PetInfo;
import de.hysky.skyblocker.skyblock.item.SkyblockItemRarity;
import de.hysky.skyblocker.skyblock.item.tooltip.info.TooltipInfoType;
import de.hysky.skyblocker.utils.Formatters;
import de.hysky.skyblocker.utils.ItemUtils;
import de.hysky.skyblocker.utils.RegexListUtils;
import de.hysky.skyblocker.utils.RegexUtils;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.networth.NetworthCalculator;

public class ChestValue {
	private static final Logger LOGGER = LoggerFactory.getLogger(ChestValue.class);
	// Hypixel broke dungeon chest titles to fix the kuudra ones because yeah... ;(((
	private static final Set<String> DUNGEON_CHESTS = Set.of("Wood Chest", "Wood", "Gold Chest", "Gold", "Diamond Chest", "Diamond", "Emerald Chest", "Emerald", "Obsidian Chest", "Obsidian", "Bedrock Chest", "Bedrock");
	public static final Pattern DUNGEON_CHEST_COIN_COST_PATTERN = Pattern.compile("^([0-9,]+) Coins$");
	// Hypixel does include the word "Chest" twice in the screen titles (:
	private static final Set<String> KUUDRA_CHESTS = Set.of("Free Chest", "Free Chest Chest", "Paid Chest", "Paid Chest Chest");
	private static final Map<String, String> KUUDRA_KEYS = Map.of(
			"Kuudra Key", "KUUDRA_TIER_KEY",
			"Hot Kuudra Key", "KUUDRA_HOT_TIER_KEY",
			"Burning Kuudra Key", "KUUDRA_BURNING_TIER_KEY",
			"Fiery Kuudra Key", "KUUDRA_FIERY_TIER_KEY",
			"Infernal Kuudra Key", "KUUDRA_INFERNAL_TIER_KEY"
			);
	/**
	 * Items that never have price data because no one is buying them.
	 */
	public static final Set<String> WORTHLESS_ITEMS = Set.of(
			"DUNGEON_DISC_1",
			"DUNGEON_DISC_2",
			"DUNGEON_DISC_3",
			"DUNGEON_DISC_4",
			"DUNGEON_DISC_5",
			"MAXOR_THE_FISH",
			"STORM_THE_FISH",
			"GOLDOR_THE_FISH",
			"ENCHANTMENT_ULTIMATE_NO_PAIN_NO_GAIN_1",
			"ENCHANTMENT_ULTIMATE_NO_PAIN_NO_GAIN_2",
			"ENCHANTMENT_ULTIMATE_NO_PAIN_NO_GAIN_3",
			"ENCHANTMENT_ULTIMATE_NO_PAIN_NO_GAIN_4",
			"ENCHANTMENT_ULTIMATE_NO_PAIN_NO_GAIN_5",
			"ENCHANTMENT_ULTIMATE_COMBO_1",
			"ENCHANTMENT_ULTIMATE_COMBO_2",
			"ENCHANTMENT_ULTIMATE_COMBO_3",
			"ENCHANTMENT_ULTIMATE_COMBO_4",
			"ENCHANTMENT_ULTIMATE_COMBO_5",
			"ENCHANTMENT_ULTIMATE_BANK_1",
			"ENCHANTMENT_ULTIMATE_BANK_2",
			"ENCHANTMENT_ULTIMATE_BANK_3",
			"ENCHANTMENT_ULTIMATE_BANK_4",
			"ENCHANTMENT_ULTIMATE_BANK_5",
			"ENCHANTMENT_ULTIMATE_JERRY_1",
			"ENCHANTMENT_ULTIMATE_JERRY_2",
			"ENCHANTMENT_ULTIMATE_JERRY_3",
			"ENCHANTMENT_ULTIMATE_JERRY_4",
			"ENCHANTMENT_ULTIMATE_JERRY_5",
			"ENCHANTMENT_FEATHER_FALLING_6",
			"ENCHANTMENT_FEATHER_FALLING_7",
			"ENCHANTMENT_FEATHER_FALLING_8",
			"ENCHANTMENT_FEATHER_FALLING_9",
			"ENCHANTMENT_FEATHER_FALLING_10",
			"ENCHANTMENT_INFINITE_QUIVER_6",
			"ENCHANTMENT_INFINITE_QUIVER_7",
			"ENCHANTMENT_INFINITE_QUIVER_8",
			"ENCHANTMENT_INFINITE_QUIVER_9",
			"ENCHANTMENT_INFINITE_QUIVER_10"
	);
	/**
	 * Pattern to match the essence count from Croesus tooltips or the chest menus.
	 *
	 * <p>Note: Essence within the Croesus tooltip won't list the amount if you only got one essence.
	 */
	public static final Pattern ESSENCE_PATTERN = Pattern.compile("(?<type>[A-Za-z]+) Essence(?: x(?<amount>\\d+))?");
	/**
	 * Pattern to match shards from the Croesus tooltips and in the chest menus.
	 *
	 * <p>Note: Shards within the Croesus tooltip won't list the amount if you only got one shard.
	 */
	public static final Pattern SHARD_PATTERN = Pattern.compile("[A-Za-z ]+ Shard(?: x(?<amount>\\d+))?");
	/** Pattern to match Kuudra Teeth. Only needed for Croesus profit. */
	public static final Pattern KUUDRA_TEETH_PATTERN = Pattern.compile("Kuudra Teeth(?: x(?<amount>\\d+))?");
	/** Pattern to match Heavy Pearls. Only needed for Croesus profit. */
	public static final Pattern HEAVY_PEARL_PATTERN = Pattern.compile("Heavy Pearl(?: x(?<amount>\\d+))?");
	private static final Pattern MINION_PATTERN = Pattern.compile("Minion (I|II|III|IV|V|VI|VII|VIII|IX|X|XI|XII)$");

	public static boolean hideChestNameLabel = false;

	@Init
	public static void init() {
		ScreenEvents.AFTER_INIT.register((client, screen, _, _) -> {
			hideChestNameLabel = false;
			if (Utils.isOnSkyblock() && screen instanceof ContainerScreen genericContainerScreen && !CatharsisCompatibility.isGuiElementHidden("skyblocker:chestValueButton")) {
				Component title = screen.getTitle();
				String titleString = title.getString();
				RewardChestType chestType = DUNGEON_CHESTS.contains(titleString) ? RewardChestType.DUNGEON : KUUDRA_CHESTS.contains(titleString) ? RewardChestType.KUUDRA : null;

				if (chestType != null) {
					if (SkyblockerConfigManager.get().dungeons.dungeonChestProfit.enableProfitCalculator) {
						ScreenEvents.afterTick(screen).register(_ -> {
							Component dungeonChestProfit = getRewardChestProfit(genericContainerScreen.getMenu(), chestType);
							if (dungeonChestProfit != null)
								addValueToContainer(client, genericContainerScreen, dungeonChestProfit, title);
						});
					}
				} else if (SkyblockerConfigManager.get().uiAndVisuals.chestValue.enableChestValue && !titleString.equals("SkyBlock Menu")) {
					ScreenType screenType = determineScreenType(titleString);
					Screens.getWidgets(screen).add(Button
							.builder(Component.literal("$"), buttonWidget -> {
								Screens.getWidgets(screen).remove(buttonWidget);
								ScreenEvents.afterTick(screen).register(_ -> {
									Component chestValue = getChestValue(genericContainerScreen.getMenu(), screenType);
									if (chestValue != null) {
										addValueToContainer(client, genericContainerScreen, chestValue, title);
									}
								});
							})
							.bounds(((AbstractContainerScreenAccessor) genericContainerScreen).getX() + ((AbstractContainerScreenAccessor) genericContainerScreen).getImageWidth() - 16, ((AbstractContainerScreenAccessor) genericContainerScreen).getY() + 4, 12, 12)
							.tooltip(Tooltip.create(getButtonTooltipText(screenType)))
							.build()
					);
				}
			}
		});
	}

	private static @Nullable Component getRewardChestProfit(ChestMenu handler, RewardChestType chestType) {
		try {
			double profit = 0;
			boolean hasIncompleteData = false, usedKismet = false;
			List<Slot> slots = handler.slots.subList(0, handler.getRowCount() * 9);

			//If the item stack for the "Open Reward Chest" button or the Kismet button hasn't been sent to the client yet
			if (slots.get(31).getItem().isEmpty() || slots.get(50).getItem().isEmpty()) {
				return null;
			}

			DungeonsConfig.DungeonChestProfit chestProfitConfig = SkyblockerConfigManager.get().dungeons.dungeonChestProfit;
			for (Slot slot : slots) {
				ItemStack stack = slot.getItem();
				if (stack.isEmpty()) {
					continue;
				}

				String name = stack.getHoverName().getString();
				String skyblockApiId = stack.getSkyblockApiId();

				//Regular item price
				// Implicitly excludes the "Reroll Shard" item in Kuudra chests which is a Wheel of Fate from the profit calculation
				if (!skyblockApiId.isEmpty() && !(name.contains("Essence") || name.contains("Shard"))) {
					if (!WORTHLESS_ITEMS.contains(skyblockApiId)) {
						OptionalDouble priceData = ItemUtils.getItemPrice(skyblockApiId);

						//Add the item price to the profit
						if (priceData.isPresent()) profit += priceData.getAsDouble() * stack.getCount();
						else hasIncompleteData = true;
					}

					continue;
				}

				//Essence price
				if (name.contains("Essence") && chestProfitConfig.includeEssence) {
					Matcher matcher = ESSENCE_PATTERN.matcher(name);

					if (matcher.matches()) {
						String type = matcher.group("type").toUpperCase(Locale.ENGLISH);
						// Defaults to 1 due to the comment about the regex
						int amount = RegexUtils.parseOptionalIntFromMatcher(matcher, "amount").orElse(1);
						OptionalDouble priceData = ItemUtils.getItemPrice(skyblockApiId);

						// Apply Kuudra Pet bonus
						if (type.equals("CRIMSON")) {
							amount = (int) (amount * computeCrimsonEssenceMultiplier());
						}

						//Add the price of the essence to the profit
						if (priceData.isPresent()) profit += priceData.getAsDouble() * amount;
						else hasIncompleteData = true;

						continue;
					}
				}

				// Shard Prices
				// Excludes the "Reroll Shard" button which uses a Wheel of Fate as its icon in Kuudra chests
				if (name.contains("Shard") && !name.contains("Reroll") && chestProfitConfig.includeShards) {
					Matcher matcher = SHARD_PATTERN.matcher(name);

					if (matcher.matches()) {
						// June 2025: I do not believe it is possible to get more than 1 in a single chest but in the interest of future-proofing we will handle it anyway
						// Nov 2025: You can now get multiple shards in a single chest
						int shards = RegexUtils.parseOptionalIntFromMatcher(matcher, "amount").orElse(1);
						Attribute attribute = Attributes.getAttributeFromItemName(stack);
						if (attribute == null) {
							LOGGER.warn("[Skyblocker Profit Calculator] Encountered unknown shard {}", name);
							continue;
						}
						String shardApiId = attribute.apiId();
						OptionalDouble priceData = ItemUtils.getItemPrice(shardApiId);

						//Add the price of the shard to the profit
						if (priceData.isPresent()) profit += priceData.getAsDouble() * shards;
						else hasIncompleteData = true;

						continue;
					}
				}

				// Determine the cost of the chest:
				if (name.contains("Open Reward Chest")) {
					switch (chestType) {
						// If not found (wood chest or already opened chest), it will be 0
						case DUNGEON -> {
							Matcher matcher = RegexListUtils.matchInList(stack.skyblocker$getLoreStrings(), ChatFormatting::stripFormatting, DUNGEON_CHEST_COIN_COST_PATTERN);
							if (matcher == null) continue;
							String foundString = matcher.group(1).replaceAll("\\D", "");
							if (!NumberUtils.isCreatable(foundString)) continue;
							profit -= Integer.parseInt(foundString);
						}

						case KUUDRA -> {
							String key = ItemUtils.getLoreLineIf(stack, KUUDRA_KEYS::containsKey);
							if (key == null) continue;
							DoubleBooleanPair keyCost = computeKuudraKeyPrice(key);

							profit -= keyCost.leftDouble();
							hasIncompleteData |= !keyCost.rightBoolean();
						}
					}

					continue;
				}

				//Determine if a kismet was used or not
				if (name.contains("Reroll Chest")) {
					usedKismet = !StringUtils.isBlank(ItemUtils.getLoreLineContains(stack, "You already rerolled a chest!"));
				}
			}

			if (chestProfitConfig.includeKismet && usedKismet) {
				OptionalDouble kismetPriceData = ItemUtils.getItemPrice("KISMET_FEATHER");

				if (kismetPriceData.isPresent()) profit -= kismetPriceData.getAsDouble();
				else hasIncompleteData = true;
			}

			return getProfitText((long) profit, hasIncompleteData);
		} catch (Exception e) {
			LOGGER.error("[Skyblocker Profit Calculator] Failed to calculate reward chest profit for {}! ", chestType, e);
		}

		return null;
	}

	/**
	 * The Kuudra pet has a passive always enabled perk that grants bonus crimson essence.
	 */
	public static float computeCrimsonEssenceMultiplier() {
		PetInfo kuudraPet = Kuudra.getKuudraProfileData().kuudraPet();
		float percentBonus = switch (kuudraPet.tier()) {
			case SkyblockItemRarity.COMMON -> 10f;
			case SkyblockItemRarity.UNCOMMON, SkyblockItemRarity.RARE -> 15f;
			case SkyblockItemRarity.EPIC, SkyblockItemRarity.LEGENDARY -> 20f;
			default -> 10f;
		} * (kuudraPet.level() / 100f);

		return percentBonus / 100f + 1f;
	}

	public static DoubleBooleanPair computeKuudraKeyPrice(String kuudraKeyName) {
		// The cost of Kuudra Keys involves a base cost in coins (which varies depending on the player), an amount of ingredients
		// in either Enchanted Mycelium or Enchanted Red Sand (said amount being the same regardless of which ingredient is wanted), and 2 Nether Stars.
		String kuudraKeyId = KUUDRA_KEYS.get(kuudraKeyName);

		if (kuudraKeyId == null) {
			throw new IllegalArgumentException("Expected a Kuudra Key variant but got: " + kuudraKeyName);
		}

		int baseCost = Kuudra.getKuudraProfileData().kuudraKeyPrices().getOrDefault(kuudraKeyId, KuudraProfileData.EMPTY.kuudraKeyPrices().get(kuudraKeyId));
		String ingredient = switch (Kuudra.getKuudraProfileData().faction()) {
			case CrimsonFaction.MAGE -> "ENCHANTED_MYCELIUM";
			case CrimsonFaction.BARBARIAN -> "ENCHANTED_RED_SAND";
		};
		int ingredientAmount = switch (kuudraKeyId) {
			case "KUUDRA_TIER_KEY" -> 2;
			case "KUUDRA_HOT_TIER_KEY" -> 4;
			case "KUUDRA_BURNING_TIER_KEY" -> 16;
			case "KUUDRA_FIERY_TIER_KEY" -> 40;
			case "KUUDRA_INFERNAL_TIER_KEY" -> 80;
			// The get reward chest method checks if the lore has one of these exact values so this should never happen
			default -> throw new IllegalArgumentException("Expected a Kuudra Key variant but got: " + kuudraKeyName);
		};

		double price = 0;
		boolean hasCompleteData = true;
		OptionalDouble ingredientPriceData = ItemUtils.getItemPrice(ingredient);
		OptionalDouble netherStarPriceData = ItemUtils.getItemPrice("CORRUPTED_NETHER_STAR");

		price += baseCost;
		if (ingredientPriceData.isPresent()) price += ingredientPriceData.getAsDouble() * ingredientAmount;
		else hasCompleteData = false;
		if (netherStarPriceData.isPresent()) price += netherStarPriceData.getAsDouble() * 2;
		else hasCompleteData = false;

		return DoubleBooleanPair.of(price, hasCompleteData);
	}

	private static @Nullable Component getChestValue(ChestMenu handler, ScreenType screenType) {
		try {
			double value = 0;
			boolean hasIncompleteData = false;

			List<Slot> slots = switch (screenType) {
				case ScreenType.MINION -> getMinionSlots(handler);
				case ScreenType.SACK -> handler.slots.subList(10, (handler.getRowCount() * 9) - 10); // Skip the glass pane rows so we don't have to iterate over them
				case ScreenType.STASH -> handler.slots.subList(0, (handler.getRowCount() - 1) * 9); // Stash uses the bottom row for the menu, so we skip it
				case ScreenType.OTHER, ScreenType.HUNTING_BOX -> handler.slots.subList(0, handler.getRowCount() * 9);
			};

			for (Slot slot : slots) {
				ItemStack stack = slot.getItem();
				if (stack.isEmpty()) continue;

				String coinsLine;
				if (screenType == ScreenType.MINION && slot.index == 28 && stack.is(Items.HOPPER) && (coinsLine = ItemUtils.getLoreLineIf(stack, s -> s.contains("Held Coins:"))) != null) {
					String source = coinsLine.split(":")[1];
					try {
						value += NumberFormat.getNumberInstance(java.util.Locale.US).parse(source.trim()).doubleValue();
					} catch (ParseException _) {
						LOGGER.warn("[Skyblocker] Failed to parse `{}`", source);
					}
					continue;
				}

				String id = switch (screenType) {
					case ScreenType.HUNTING_BOX -> {
						// Shards in the hunting box are display items without an id, so they're identified by their name instead
						Attribute attribute = Attributes.getAttributeFromItemName(stack);
						yield attribute != null ? attribute.apiId() : "";
					}
					default -> stack.getSkyblockApiId();
				};

				int count = switch (screenType) {
					case ScreenType.SACK -> {
						List<String> lines = stack.skyblocker$getLoreStrings();
						yield ItemUtils.getItemCountInSack(stack, lines).orElse(0); // If this is in a sack and the item is not a stored item, we can just skip it
					}
					case ScreenType.STASH -> ItemUtils.getItemCountInStash(stack).orElse(0);
					case ScreenType.HUNTING_BOX -> ItemUtils.getItemCountInHuntingBox(stack).orElse(0);
					case ScreenType.OTHER, ScreenType.MINION -> stack.getCount();
				};

				if (count == 0) continue;

				if (!id.isEmpty()) {
					if (SkyblockerConfigManager.get().uiAndVisuals.chestValue.useNpcPriceOnly) {
						OptionalDouble priceData = findNpcPrice(stack.getSkyblockId());
						if (priceData.isEmpty()) hasIncompleteData = true;
						value += priceData.orElse(0) * count;
					} else {
						// OptionalDouble doesn't have an Optional#or equivalent. Valhalla, please SAVE ME
						OptionalDouble itemPrice = ItemUtils.getItemPrice(id);
						OptionalDouble priceData = itemPrice.isPresent() ? itemPrice : findNpcPrice(stack.getSkyblockId());

						if (priceData.isEmpty()) hasIncompleteData = true;

						// The networth calculator can't price hunting box shards since they're display items, and shards have no modifiers to account for anyway
						value += screenType == ScreenType.HUNTING_BOX ? priceData.orElse(0) * count : NetworthCalculator.getItemNetworth(stack, count).price();
					}
				}
			}

			return getValueText(Math.round(value), hasIncompleteData);
		} catch (Exception e) {
			LOGGER.error("[Skyblocker Value Calculator] Failed to calculate dungeon chest value! ", e);
		}

		return null;
	}

	@SuppressWarnings("DataFlowIssue")
	private static OptionalDouble findNpcPrice(String id) {
		if (!TooltipInfoType.NPC.hasOrNullWarning(id)) return OptionalDouble.empty();
		return OptionalDouble.of(TooltipInfoType.NPC.getData().getDouble(id));
	}

	private static List<Slot> getMinionSlots(ChestMenu handler) {
		return handler.slots.subList(0, handler.getRowCount() * 9).stream().filter(slot -> {
			int x = slot.index % 9;
			int y = slot.index / 9;
			return x > 2 && x < 8 && y > 1 && y < 5 || slot.index == 28;
		}).toList();
	}

	static Component getProfitText(long profit, boolean hasIncompleteData) {
		return Component.literal((profit > 0 ? " +" : ' ') + Formatters.INTEGER_NUMBERS.format(profit) + " Coins").withStyle(getProfitColor(hasIncompleteData, profit));
	}

	static ChatFormatting getProfitColor(boolean hasIncompleteData, long profit) {
		DungeonsConfig.DungeonChestProfit config = SkyblockerConfigManager.get().dungeons.dungeonChestProfit;
		if (hasIncompleteData) return config.incompleteColor;
		if (Math.abs(profit) < config.neutralThreshold) return config.neutralColor;
		if (profit > 0) return config.profitColor;
		return config.lossColor;
	}

	static Component getValueText(long value, boolean hasIncompleteData) {
		UIAndVisualsConfig.ChestValue config = SkyblockerConfigManager.get().uiAndVisuals.chestValue;
		return Component.literal(' ' + Formatters.INTEGER_NUMBERS.format(value) + " Coins").withStyle(hasIncompleteData ? config.incompleteColor : config.color);
	}

	private static void addValueToContainer(Minecraft client, ContainerScreen genericContainerScreen, Component chestValue, Component title) {
		hideChestNameLabel = true;
		Screens.getWidgets(genericContainerScreen).removeIf(ChestValueTextWidget.class::isInstance);

		int innerWidth = ((AbstractContainerScreenAccessor) genericContainerScreen).getImageWidth() - 8; // Subtract padding on both sides totaling 8
		int x = ((AbstractContainerScreenAccessor) genericContainerScreen).getX();
		int y = ((AbstractContainerScreenAccessor) genericContainerScreen).getY();

		int maxChestValueWidth = Math.max((innerWidth) / 2 - 2, innerWidth - client.font.width(title)); // max width is at least half the width
		int chestValueWidth = Math.min(client.font.width(chestValue), maxChestValueWidth); // Does not exceed max width

		StringWidget chestValueWidget = new ChestValueTextWidget(chestValueWidth, client.font.lineHeight, chestValue, client.font);
		chestValueWidget.setPosition(x + innerWidth - chestValueWidget.getWidth() + 4, y + 6);
		Screens.getWidgets(genericContainerScreen).add(chestValueWidget);

		ChestValueTextWidget chestTitleWidget = new ChestValueTextWidget(innerWidth - chestValueWidth - 2, client.font.lineHeight, title.copy().withStyle(Style.EMPTY.withColor(0x404040)), client.font);
		chestTitleWidget.setPosition(x + 8, y + 6);
		Screens.getWidgets(genericContainerScreen).add(chestTitleWidget);
	}

	private static ScreenType determineScreenType(String rawTitleString) {
		if (rawTitleString.toLowerCase(Locale.ENGLISH).endsWith("sack")) return ScreenType.SACK;
		if (MINION_PATTERN.matcher(rawTitleString.trim()).find()) return ScreenType.MINION;
		if ("View Stash".equalsIgnoreCase(rawTitleString)) return ScreenType.STASH;
		if (HuntingBoxHelper.HUNTING_BOX_TITLE_PATTERN.matcher(rawTitleString).matches()) return ScreenType.HUNTING_BOX;
		return ScreenType.OTHER;
	}

	private static Component getButtonTooltipText(ScreenType screenType) {
		return switch (screenType) {
			case ScreenType.MINION -> Component.translatable("skyblocker.containerValue.minionValue.@Tooltip");
			case ScreenType.OTHER -> Component.translatable("skyblocker.containerValue.chestValue.@Tooltip");
			case ScreenType.STASH -> Component.translatable("skyblocker.containerValue.stashValue.@Tooltip");
			case ScreenType.SACK -> Component.translatable("skyblocker.containerValue.sackValue.@Tooltip");
			case ScreenType.HUNTING_BOX -> Component.translatable("skyblocker.containerValue.huntingBoxValue.@Tooltip");
		};
	}

	private static class ChestValueTextWidget extends StringWidget {
		private ChestValueTextWidget(int width, int height, Component message, Font textRenderer) {
			super(width, height, message.copy().withStyle(Style.EMPTY.withShadowColor(0)), textRenderer);
			setMaxWidth(getWidth(), TextOverflow.SCROLLING);
		}
	}

	private enum ScreenType {
		MINION,
		SACK,
		STASH,
		HUNTING_BOX,
		OTHER
	}

	private enum RewardChestType {
		DUNGEON,
		KUUDRA
	}
}
