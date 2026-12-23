package de.hysky.skyblocker.mixins;

import java.util.regex.Matcher;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.InventorySearch;
import de.hysky.skyblocker.skyblock.item.ItemProtection;
import de.hysky.skyblocker.skyblock.item.background.ItemBackgroundManager;
import de.hysky.skyblocker.skyblock.item.slottext.SlotTextManager;
import de.hysky.skyblocker.skyblock.item.tooltip.BackpackPreview;
import de.hysky.skyblocker.skyblock.item.tooltip.CompactorDeletorPreview;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.container.ContainerSolver;
import de.hysky.skyblocker.utils.container.ContainerSolverManager;
import de.hysky.skyblocker.utils.container.StackDisplayModifier;
import de.hysky.skyblocker.utils.render.GuiHelper;

@Mixin(SlotWidget.class)
public abstract class SlotWidgetMixin extends AbstractWidget {
	@Shadow
	@Final
	private Slot slot;
	@Shadow
	@Final
	private Font font;
	@Shadow
	@Final
	protected Minecraft minecraft;

	protected SlotWidgetMixin() {
		super(0, 0, 0, 0, Component.empty());
	}

	// Container Solvers

	@ModifyArg(method = "extractWidgetRenderState", at = {
			@At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;fakeItem(Lnet/minecraft/world/item/ItemStack;III)V"),
			@At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;item(Lnet/minecraft/world/item/ItemStack;III)V"),
			@At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V")
	}, require = 3)
	private ItemStack skyblocker$modifyItemDisplayStack(ItemStack stack) {
		return this.skyblocker$modifyDisplayStack(stack, ContainerSolverManager.getCurrentSolver());
	}

	@WrapOperation(method = "updateTooltip", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/inventory/SlotWidget$TooltipProvider;forSlot(Lnet/minecraft/world/inventory/Slot;)Lnet/minecraft/client/gui/components/Tooltip;"))
	private Tooltip skyblocker$modifyTooltipDisplayStack(SlotWidget.TooltipProvider tooltipProvider, Slot slot, Operation<Tooltip> operation) {
		ContainerSolver solver = ContainerSolverManager.getCurrentSolver();

		if (solver != null) {
			return tooltipProvider.forFilledSlot(slot, this.skyblocker$modifyDisplayStack(slot.getItem(), solver));
		} else {
			return operation.call(tooltipProvider, slot);
		}
	}

	@Unique
	private ItemStack skyblocker$modifyDisplayStack(ItemStack stack, @Nullable ContainerSolver solver) {
		if (solver instanceof StackDisplayModifier modifier && solver.isSolverSlot(this.slot, this.minecraft.gui.screen())) {
			return modifier.modifyDisplayStack(this.slot.getContainerSlot(), stack);
		}

		return stack;
	}

	// Tooltip Hiding

	@Inject(method = "extractTooltipForNextRenderPass", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/inventory/SlotWidget;updateTooltip()V"), cancellable = true)
	private void skyblocker$hideSlotTooltip(GuiGraphicsExtractor graphics, CallbackInfo ci) {
		ItemStack stack = this.slot.getItem();

		// Hide tooltips from items that have been visually replaced by a container solver with air (since it will try to extract the normal tooltip otherwise)
		if (this.skyblocker$modifyDisplayStack(stack, ContainerSolverManager.getCurrentSolver()).isEmpty()) {
			ci.cancel();
			return;
		}

		// Skip further processing if outside of SkyBlock
		if (!Utils.isOnSkyblock()) {
			return;
		}

		Screen screen = this.minecraft.gui.screen();
		String name = stack.getHoverName().getString();

		if (SkyblockerConfigManager.get().uiAndVisuals.hideEmptyTooltips && name.isBlank()) {
			ci.cancel();
			return;
		}

		// Backpack Preview
		boolean shiftDown = SkyblockerConfigManager.get().uiAndVisuals.backpackPreviewWithoutShift ^ GuiHelper.hasShiftDown();
		if (shiftDown && screen.getTitle().getString().equals("Storage") && this.slot.container != this.minecraft.player.getInventory() && BackpackPreview.extractPreview(graphics, screen, this.slot.getContainerSlot())) {
			ci.cancel();
			return;
		}

		// Compactor Preview
		if (SkyblockerConfigManager.get().uiAndVisuals.compactorDeletorPreview) {
			Matcher matcher = CompactorDeletorPreview.NAME.matcher(stack.getSkyblockId());
			if (matcher.matches() && CompactorDeletorPreview.extractPreview(graphics, stack, Screen.getTooltipFromItem(this.minecraft, stack), matcher.group("type"), matcher.group("size"), this.getX(), this.getY())) {
				ci.cancel();
				return;
			}
		}
	}

	// Slot Decorations

	@Inject(method = "extractWidgetRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;item(Lnet/minecraft/world/item/ItemStack;III)V"))
	private void skyblocker$drawOnItem(GuiGraphicsExtractor graphics, CallbackInfo ci) {
		int x = getX() + 1;
		int y = getY() + 1;
		if (Utils.isOnSkyblock()) {
			// Item Backgrounds
			ItemBackgroundManager.drawBackgrounds(this.slot.getItem(), graphics, x, y);

			// Item Protection
			if (ItemProtection.isItemProtected(this.slot.getItem())) {
				ItemProtection.drawSlotIcon(graphics, x, y);
			}
		}

		// Search - darken non-matching slots
		if (InventorySearch.isSearching() && !InventorySearch.slotMatches(this.slot)) {
			graphics.fill(x, y, x + 16, y + 16, 0xB0_000000);
		}
	}

	@Inject(method = "extractWidgetRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V"))
	private void skyblocker$drawSlotText(GuiGraphicsExtractor graphics, CallbackInfo ci) {
		if (Utils.isOnSkyblock()) {
			SlotTextManager.extractSlotText(graphics, this.font, this.slot, this.getX(), this.getY());
		}
	}
}
