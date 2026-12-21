package de.hysky.skyblocker.skyblock.item;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.utils.ItemAbility;
import de.hysky.skyblocker.utils.ItemUtils;

public class ItemCooldowns {
	private static final String JUNGLE_AXE_ID = "JUNGLE_AXE";
	private static final String TREECAPITATOR_ID = "TREECAPITATOR_AXE";
	private static final String FIG_AXE_ID = "FIG_AXE";
	private static final String FIGSTONE_ID = "FIGSTONE_AXE";
	private static final String GRAPPLING_HOOK_ID = "GRAPPLING_HOOK";
	private static final String ROGUE_SWORD_ID = "ROGUE_SWORD";
	private static final String LEAPING_SWORD_ID = "LEAPING_SWORD";
	private static final String SILK_EDGE_SWORD_ID = "SILK_EDGE_SWORD";
	private static final String GREAT_SPOOK_STAFF_ID = "GREAT_SPOOK_STAFF";
	private static final String SPIRIT_LEAP_ID = "SPIRIT_LEAP";
	private static final String GIANTS_SWORD_ID = "GIANTS_SWORD";
	private static final String SHADOW_FURY_ID = "SHADOW_FURY";
	private static final String LIVID_DAGGER_ID = "LIVID_DAGGER";
	private static final String INK_WAND_ID = "INK_WAND";

	private static final List<String> BAT_ARMOR_IDS = List.of("BAT_PERSON_HELMET", "BAT_PERSON_CHESTPLATE", "BAT_PERSON_LEGGINGS", "BAT_PERSON_BOOTS");
	private static final Map<String, CooldownEntry> ITEM_COOLDOWNS = new HashMap<>();

	@Init
	public static void init() {
		UseItemCallback.EVENT.register(ItemCooldowns::onItemInteract);
	}

	private static InteractionResult onItemInteract(Player player, Level world, InteractionHand hand) {
		if (!SkyblockerConfigManager.get().uiAndVisuals.itemCooldown.enableItemCooldowns)
			return InteractionResult.PASS;
		ItemStack stack = player.getMainHandItem();
		String usedItemId = stack.getSkyblockId();
		switch (usedItemId) {
			case FIG_AXE_ID, FIGSTONE_ID, JUNGLE_AXE_ID, TREECAPITATOR_ID -> handleItemCooldown(usedItemId, 1000);
			case SILK_EDGE_SWORD_ID, LEAPING_SWORD_ID -> handleItemCooldown(usedItemId, 1000);
			case GRAPPLING_HOOK_ID -> handleItemCooldown(GRAPPLING_HOOK_ID, 2000, player.fishing != null && !isWearingBatArmor(player));
			case ROGUE_SWORD_ID, SPIRIT_LEAP_ID, LIVID_DAGGER_ID -> handleItemCooldown(usedItemId, 5000);
			case SHADOW_FURY_ID -> handleItemCooldown(SHADOW_FURY_ID, 15000);
			case INK_WAND_ID, GIANTS_SWORD_ID -> handleItemCooldown(usedItemId, 30000);
			case GREAT_SPOOK_STAFF_ID -> handleItemCooldown(GREAT_SPOOK_STAFF_ID, 60000);
			// Handle any unlisted items if necessary
			default -> handleLoreCooldown(stack, usedItemId, player.isShiftKeyDown());
		}
		return InteractionResult.PASS;
	}

	/**
	 * Starts a cooldown for an item without a hardcoded entry, using the cooldown parsed from its lore.
	 *
	 * <p>Only right click abilities are considered, since this is called from {@link UseItemCallback}.
	 * While sneaking, a sneak right click ability is preferred and the plain right click ability is the fallback.
	 * Does nothing if the item has no right click ability with a {@code Cooldown: Xs} line.
	 *
	 * @param stack    the held item
	 * @param itemId   the Skyblock id of the held item, empty if it is not a Skyblock item
	 * @param sneaking whether the player is sneaking
	 */
	private static void handleLoreCooldown(ItemStack stack, String itemId, boolean sneaking) {
		if (itemId.isEmpty()) return;
		ItemAbility match = null;
		for (ItemAbility ability : stack.skyblocker$getAbilities()) {
			if (!ability.activation().isRightClick() || ability.cooldown().isEmpty()) continue;
			boolean sneakAbility = ability.activation() == ItemAbility.Activation.SNEAK_RIGHT_CLICK;
			if (sneakAbility == sneaking) { match = ability; break; }
			if (!sneakAbility && match == null) match = ability; // plain right click also fires while sneaking
		}
		if (match != null) handleItemCooldown(itemId, match.cooldown().getAsInt() * 50);
	}

	// Method to handle item cooldowns with optional condition
	private static void handleItemCooldown(String itemId, int cooldownTime, boolean additionalCondition) {
		if (!isOnCooldown(itemId) && additionalCondition) {
			ITEM_COOLDOWNS.put(itemId, new CooldownEntry(cooldownTime));
		}
	}

	// Overloaded method for cases without additional conditions
	private static void handleItemCooldown(String itemId, int cooldownTime) {
		handleItemCooldown(itemId, cooldownTime, true);
	}

	public static boolean isOnCooldown(ItemStack itemStack) {
		return isOnCooldown(itemStack.getSkyblockId());
	}

	private static boolean isOnCooldown(String itemId) {
		if (ITEM_COOLDOWNS.containsKey(itemId)) {
			CooldownEntry cooldownEntry = ITEM_COOLDOWNS.get(itemId);
			if (cooldownEntry.isOnCooldown()) {
				return true;
			} else {
				ITEM_COOLDOWNS.remove(itemId);
				return false;
			}
		}

		return false;
	}

	public static CooldownEntry getItemCooldownEntry(ItemStack itemStack) {
		return ITEM_COOLDOWNS.get(itemStack.getSkyblockId());
	}

	private static boolean isWearingBatArmor(Player player) {
		for (ItemStack stack : ItemUtils.getArmor(player)) {
			String itemId = stack.getSkyblockId();
			if (!BAT_ARMOR_IDS.contains(itemId)) {
				return false;
			}
		}
		return true;
	}

	public record CooldownEntry(int cooldown, long startTime) {
		public CooldownEntry(int cooldown) {
			this(cooldown, System.currentTimeMillis());
		}

		public boolean isOnCooldown() {
			return (this.startTime + this.cooldown) > System.currentTimeMillis();
		}

		public long getRemainingCooldown() {
			long time = (this.startTime + this.cooldown) - System.currentTimeMillis();
			return Math.max(time, 0);
		}

		public float getRemainingCooldownPercent() {
			return this.isOnCooldown() ? (float) this.getRemainingCooldown() / cooldown : 0.0f;
		}
	}
}
