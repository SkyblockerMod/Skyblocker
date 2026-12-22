package de.hysky.skyblocker.utils;

import java.util.Optional;

import com.mojang.blaze3d.platform.InputConstants;
import org.jspecify.annotations.Nullable;

import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.components.inventory.SlotGroup;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.world.inventory.Slot;

/// Contains utilities for working with containers.
public class ContainerUtils {

	/// Converts the {@code mouseButton} into the corresponding container click button.
	public static int getContainerClickButton(@MouseButtonInfo.MouseButton int mouseButton) {
		return switch (mouseButton) {
			case InputConstants.MOUSE_BUTTON_LEFT -> 0;
			case InputConstants.MOUSE_BUTTON_RIGHT -> 1;
			default -> mouseButton;
		};
	}

	/// Converts the {@code containerButton} into the corresponding mouse click button.
	public static int getMouseClickButton(int containerButton) {
		return switch (containerButton) {
			case 0 -> InputConstants.MOUSE_BUTTON_LEFT;
			case 1 -> InputConstants.MOUSE_BUTTON_RIGHT;
			default -> containerButton;
		};
	}

	public static @Nullable SlotWidget getHighlightedSlot(AbstractContainerScreen<?> screen) {
		for (GuiEventListener child : screen.children()) {
			switch (child) {
				case SlotGroup group -> {
					for (SlotWidget slot : group.children()) {
						if (slot.isHighlighted()) {
							return slot;
						}
					}
				}

				case SlotWidget slot when slot.isHighlighted() -> {
					return slot;
				}

				default -> {}
			}
		}

		return null;
	}

	public static @Nullable SlotGroup getGroup(AbstractContainerScreen<?> screen, Slot.Section section) {
		for (SlotGroup group : screen.slotGroups) {
			if (group.children().isEmpty()) continue;
			if (group.children().getFirst().slot().getSection() != section) continue;
			return group;
		}
		return null;
	}

	public static Optional<SlotGroup> getGroupOpt(AbstractContainerScreen<?> screen, Slot.Section section) {
		return Optional.ofNullable(getGroup(screen, section));
	}

	public static void offsetGroup(SlotGroup group, int offsetX, int offsetY) {
		group.children().forEach(widget -> widget.setPosition(widget.getX() + offsetX, widget.getY() + offsetY));
		group.setPosition(group.getX() + offsetX, group.getY() + offsetY);
	}

	public static void tryOffsetSection(AbstractContainerScreen<?> screen, Slot.Section section, int offsetX, int offsetY) {
		SlotGroup group = getGroup(screen, section);
		if (group == null) return;
		offsetGroup(group, offsetX, offsetY);
	}
}
