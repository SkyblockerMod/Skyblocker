package de.hysky.skyblocker.skyblock.item;

import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import java.util.stream.Stream;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtOps;
import net.minecraft.resources.Identifier;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.events.SkyblockEvents;
import de.hysky.skyblocker.mixins.accessors.SlotAccessor;
import de.hysky.skyblocker.skyblock.item.wikilookup.WikiLookupManager;
import de.hysky.skyblocker.utils.ContainerUtils;
import de.hysky.skyblocker.utils.ItemUtils;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.hoveredItem.HoveredItemStackProvider;
import de.hysky.skyblocker.utils.render.texture.FallbackedTexture;
import de.hysky.skyblocker.utils.scheduler.MessageScheduler;

/**
 * <p>Adds equipment slots to the inventory screen and moves the offhand slot.</p>
 * <p>Opened here {@link de.hysky.skyblocker.mixins.MinecraftMixin#skyblocker$skyblockInventoryScreen MinecraftClientMixin#skyblocker$skyblockInventoryScreen}</p>
 * <p>Book button is moved here {@link de.hysky.skyblocker.mixins.InventoryScreenMixin#skyblocker$moveButton InventoryScreenMixin#skyblocker$moveButton}</p>
 */
@SuppressWarnings("JavadocReference")
public class SkyblockInventoryScreen extends InventoryScreen implements HoveredItemStackProvider {
	private static final Logger LOGGER = LoggerFactory.getLogger("Equipment");
	private static final Supplier<ItemStack[]> EMPTY_EQUIPMENT = () -> new ItemStack[]{ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY};
	public static final ItemStack[] EQUIPMENT = EMPTY_EQUIPMENT.get();
	private static final ItemStack[] EQUIPMENT_RIFT = EMPTY_EQUIPMENT.get();
	private static final ItemStack[] EQUIPMENT_SAFARI = EMPTY_EQUIPMENT.get();
	private static final Codec<ItemStack[]> CODEC = ItemUtils.EMPTY_ALLOWING_ITEMSTACK_CODEC.listOf(4, 12) // min size at 4 for backwards compat
			.xmap(itemStacks -> itemStacks.toArray(ItemStack[]::new), List::of).fieldOf("items").codec();

	private static final Identifier SLOT_TEXTURE = Identifier.withDefaultNamespace("container/slot");
	private static final Identifier EMPTY_NECKLACE = SkyblockerMod.id("equipment/empty_necklace");
	private static final Identifier EMPTY_CLOAK = SkyblockerMod.id("equipment/empty_cloak");
	private static final Identifier EMPTY_BELT = SkyblockerMod.id("equipment/empty_belt");
	private static final Identifier EMPTY_HAND = SkyblockerMod.id("equipment/empty_hand");
	private static final Path FOLDER = SkyblockerMod.CONFIG_DIR.resolve("equipment");
	public static final FallbackedTexture<Identifier> BACKGROUND = FallbackedTexture.ofTexture(
			SkyblockerMod.id("textures/gui/container/skyblock_inventory.png"),
			INVENTORY_LOCATION);

	private final SlotWidget[] equipmentSlotWidgets = new SlotWidget[4];

	private static void save(String profileId) {
		try {
			Files.createDirectories(FOLDER);
		} catch (IOException e) {
			LOGGER.error("[Skyblocker] Failed to create folder for equipment!", e);
		}
		Path resolve = FOLDER.resolve(profileId + ".nbt");

		try {
			ItemStack[] combined = Stream.of(EQUIPMENT, EQUIPMENT_RIFT, EQUIPMENT_SAFARI)
					.flatMap(Arrays::stream)
					.toArray(ItemStack[]::new);
			NbtIo.writeUnnamedTagWithFallback(CODEC.encodeStart(NbtOps.INSTANCE, combined).getOrThrow(), new DataOutputStream(Files.newOutputStream(resolve)));
		} catch (Exception e) {
			LOGGER.error("[Skyblocker] Failed to save Equipment data", e);
		}
	}

	private static void load(String profileId) {
		Path resolve = FOLDER.resolve(profileId + ".nbt");
		CompletableFuture.supplyAsync(() -> {
			if (!Files.exists(resolve)) return EMPTY_EQUIPMENT.get();
			try {
				return CODEC.parse(NbtOps.INSTANCE, NbtIo.read(resolve)).getOrThrow();
			} catch (NoSuchFileException _) {
			} catch (Exception e) {
				LOGGER.error("[Skyblocker] Failed to load Equipment data", e);
			}
			return EMPTY_EQUIPMENT.get();
			// Schedule on main thread to avoid any async weirdness
		}, SkyblockerMod.VIRTUAL_THREAD_EXECUTOR).thenAcceptAsync(itemStacks -> {
			System.arraycopy(itemStacks, 0, EQUIPMENT, 0, Math.min(itemStacks.length, 4));
			if (itemStacks.length <= 4) return;
			System.arraycopy(itemStacks, 4, EQUIPMENT_RIFT, 0, Math.clamp(itemStacks.length - 4, 0, 4));
			if (itemStacks.length <= 8) return;
			System.arraycopy(itemStacks, 8, EQUIPMENT_SAFARI, 0, Math.clamp(itemStacks.length - 8, 0, 4));
		}, Minecraft.getInstance());
	}

	@Override
	public void added() {
		Slot slot = menu.slots.get(45);
		((SlotAccessor) slot).setX(slot.x + 21);
	}

	@Init
	public static void initEquipment() {
		SkyblockEvents.PROFILE_CHANGE.register(((prevProfileId, profileId) -> {
			if (!prevProfileId.isEmpty()) {
				CompletableFuture.runAsync(() -> {
					save(prevProfileId);
					load(profileId);
				}, SkyblockerMod.VIRTUAL_THREAD_EXECUTOR);
			} else load(profileId);
		}));

		ClientLifecycleEvents.CLIENT_STOPPING.register(_ -> {
			String profileId = Utils.getProfileId();
			if (!profileId.isBlank()) save(profileId);
		});
	}

	public SkyblockInventoryScreen(Player player) {
		super(player);
		SimpleContainer inventory = new SimpleContainer(getCurrentEquipmentSet());
		Identifier[] textures = new Identifier[]{ EMPTY_NECKLACE, EMPTY_CLOAK, EMPTY_BELT, EMPTY_HAND };

		for (int i = 0; i < 4; i++) {
			Slot equipmentSlot = new EquipmentSlot(inventory, i, 77, 8 + i * 18, textures[i], Slot.Section.EQUIPMENT);
			this.equipmentSlotWidgets[i] = new EquipmentSlotWidget(equipmentSlot, this.minecraft, this.imageWidth, this.leftPos, this.topPos, SlotWidget.defaultTooltip(this.minecraft));
		}
	}

	@Override
	public void updateScreenPositions() {
		super.updateScreenPositions();
		for (SlotWidget slotWidget : this.equipmentSlotWidgets) {
			slotWidget.updateX(leftPos);
			slotWidget.setY(slotWidget.slot().y + topPos - 1);
		}
	}

	@Override
	protected void repositionElements() {
		updateSlotWidgets();
	}

	@Override
	protected void onRecipeBookButtonClick() {
		super.onRecipeBookButtonClick();
		updateSlotWidgets();
	}

	public static ItemStack[] getCurrentEquipmentSet() {
		if (Utils.isInTheRift()) {
			return EQUIPMENT_RIFT;
		} else if (Utils.isInSafari()) {
			return EQUIPMENT_SAFARI;
		} else {
			return EQUIPMENT;
		}
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
		for (SlotWidget equipmentSlot : this.equipmentSlotWidgets) {
			if (equipmentSlot.isHovered()) {
				return equipmentSlot.mouseClicked(click, doubled);
			}
		}

		return super.mouseClicked(click, doubled);
	}

	@Override
	protected void extractSlots(GuiGraphicsExtractor graphics) {
		super.extractSlots(graphics);

		for (SlotWidget equipmentSlot : this.equipmentSlotWidgets) {
			equipmentSlot.extractRenderState(graphics);
		}
	}

	@Override
	public void removed() {
		super.removed();
		// put the handler back how it was, the handler is the same while the player is alive/in the same world
		Slot slot = menu.slots.get(45);
		((SlotAccessor) slot).setX(slot.x - 21);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics) {
		super.extractBackground(graphics);
		if (!BACKGROUND.isUsingFallback()) return;
		for (SlotWidget slotWidget : equipmentSlotWidgets) {
			graphics.blitSprite(GuiPipeline.TEXTURED, SLOT_TEXTURE, slotWidget.getX(), slotWidget.getY(), 18, 18);
		}
		Slot slot = menu.slots.get(45);
		graphics.blitSprite(GuiPipeline.TEXTURED, SLOT_TEXTURE, leftPos + slot.x - 1, topPos + slot.y - 1, 18, 18);
	}

	@Override
	public @Nullable ItemStack getFocusedItem() {
		SlotWidget highlightedSlot = ContainerUtils.getHighlightedSlot(this);
		return highlightedSlot != null ? highlightedSlot.slot().getItem() : null;
	}

	@Override
	public boolean keyPressed(KeyEvent input) {
		Minecraft client = Minecraft.getInstance();
		if (client.isWindowActive() && client.player != null) {
			for (SlotWidget equipmentSlot : this.equipmentSlotWidgets) {
				if (equipmentSlot.isHovered()) {
					if (WikiLookupManager.handleWikiLookup(Either.left(equipmentSlot.slot()), client.player, input) || ItemProtection.handleItemProtection(Either.left(equipmentSlot.slot()), input)) {
						return true;
					}
				}
			}
		}

		return super.keyPressed(input);
	}

	private static class EquipmentSlot extends Slot {
		private final Identifier noItemIcon;

		private EquipmentSlot(Container inventory, int index, int x, int y, Identifier noItemIcon, Slot.Section section) {
			super(inventory, index, x, y, section);
			this.noItemIcon = noItemIcon;
		}

		@Override
		public boolean mayPickup(Player playerEntity) {
			return false;
		}

		@Override
		public boolean mayPlace(ItemStack stack) {
			return false;
		}

		@Override
		public Identifier getNoItemIcon() {
			return noItemIcon;
		}
	}

	private static class EquipmentSlotWidget extends SlotWidget {
		private EquipmentSlotWidget(Slot slot, Minecraft minecraft, int containerWidth, int leftPos, int topPos, TooltipProvider tooltipProvider) {
			super(slot, minecraft, containerWidth, leftPos, topPos, tooltipProvider);
		}

		@Override
		public void onClick(MouseButtonEvent event, boolean doubleClick) {
			this.sendCommand();
		}

		@Override
		public boolean keyPressed(KeyEvent event) {
			if (event.isConfirmation()) {
				this.sendCommand();
				return true;
			} else {
				return false;
			}
		}

		private void sendCommand() {
			// The Equipment Wardrobe is not available in the Rift or Safari.
			String command = SkyblockerConfigManager.get().uiAndVisuals.skyblockInventoryScreen.openEquipmentToStatsPage || Utils.isInTheRift() || Utils.isInSafari() ? "/stats" : "/equipment";
			MessageScheduler.INSTANCE.sendMessageAfterCooldown(command, true);
		}
	}
}
