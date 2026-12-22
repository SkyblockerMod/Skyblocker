package de.hysky.skyblocker.skyblock.storageoverlay;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;

public class StorageOverlayScreenHandler extends ChestMenu {
	public final boolean isBackpack;

	public StorageOverlayScreenHandler(MenuType<?> type, int syncId, Inventory playerInventory, Container inventory, int rows, boolean isBackpack, int height) {
		super(type, syncId, playerInventory, inventory, rows);
		this.isBackpack = isBackpack;
	}

	public StorageOverlayScreenHandler(ChestMenu handler, boolean isBackpack, int height, Inventory playerInventory) {
		this(handler.getType(), handler.containerId, playerInventory, handler.getContainer(), handler.getRowCount(), isBackpack, height);
	}
}
