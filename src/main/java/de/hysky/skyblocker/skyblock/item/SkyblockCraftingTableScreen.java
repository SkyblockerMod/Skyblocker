package de.hysky.skyblocker.skyblock.item;

import java.time.Duration;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.WidgetSprites;
import net.minecraft.client.gui.components.inventory.SlotGroup;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.mixins.SlotGroupInvoker;
import de.hysky.skyblocker.skyblock.itemlist.recipebook.SkyblockRecipeBookComponent;
import de.hysky.skyblocker.utils.ContainerUtils;
import de.hysky.skyblocker.utils.render.texture.FallbackedTexture;

public class SkyblockCraftingTableScreen extends AbstractContainerScreen<SkyblockCraftingTableScreenHandler> {
	private static final FallbackedTexture<Identifier> TEXTURE = FallbackedTexture.ofTexture(
			SkyblockerMod.id("textures/gui/container/skyblock_crafting_table.png"),
			Identifier.withDefaultNamespace("textures/gui/container/crafting_table.png"));
	private static final FallbackedTexture<Identifier> MIRRORVERSE_TEXTURE = FallbackedTexture.ofTexture(
			SkyblockerMod.id("textures/gui/container/skyblock_crafting_table_mirroverse.png"),
			Identifier.withDefaultNamespace("textures/gui/container/crafting_table.png"));
	protected static final WidgetSprites MORE_CRAFTS_TEXTURES = new WidgetSprites(
			SkyblockerMod.id("quick_craft/more_button"),
			SkyblockerMod.id("quick_craft/more_button_disabled"),
			SkyblockerMod.id("quick_craft/more_button_highlighted")
	);

	protected static final Identifier QUICK_CRAFT = SkyblockerMod.id("textures/gui/sprites/quick_craft/quick_craft_overlay.png");
	private final SkyblockRecipeBookComponent recipeBook = new SkyblockRecipeBookComponent(menu);
	private boolean narrow;
	private ImageButton recipeBookButton;
	private ImageButton moreCraftsButton;

	public SkyblockCraftingTableScreen(SkyblockCraftingTableScreenHandler handler, Inventory inventory, Component title) {
		super(handler, inventory, title);
	}

	@Override
	protected void init() {
		super.init();
		this.narrow = this.width < 379;
		this.recipeBook.init(this.width, this.height, this.minecraft);
		recipeBookButton = new ImageButton(this.leftPos + 5, this.height / 2 - 49, 20, 18, RecipeBookComponent.RECIPE_BUTTON_SPRITES, button -> {
			this.recipeBook.toggleVisibility();
			this.updateScreenPositions();
			button.setPosition(this.leftPos + 5, this.height / 2 - 49);
		});
		recipeBookButton.setTooltip(Tooltip.create(Component.translatable("narrator.button.recipe_book")));
		addRenderableWidget(recipeBookButton);
		if (!menu.mirrorverse) {
			moreCraftsButton = new ImageButton(this.leftPos + 152, topPos + 63, 16, 16, MORE_CRAFTS_TEXTURES,
					_ -> this.slotClicked(null, menu.slots.get(26).index, 0, ContainerInput.PICKUP));
			moreCraftsButton.setTooltipDelay(Duration.ofMillis(250L));
			moreCraftsButton.setTooltip(Tooltip.create(Component.literal("More Crafts")));
			this.addRenderableWidget(moreCraftsButton);
		}
		assert minecraft.player != null;
		this.addWidget(this.recipeBook);
		this.setInitialFocus(this.recipeBook);
		this.titleLabelX = 29;
	}

	@Override
	protected void updateSlotWidgets() {
		super.updateSlotWidgets();
		ContainerUtils.getGroupOpt(this, Slot.Section.CONTAINER).ifPresent(group -> {
			group.children().removeIf(slotWidget -> !slotWidget.isActive());
			((SlotGroupInvoker) (Object) group).invokeUpdateBounds();
		});
	}

	@Override
	public void containerTick() {
		super.containerTick();
		this.recipeBook.tick();
		if (moreCraftsButton == null) return;
		ItemStack stack = menu.slots.get(26).getItem();
		moreCraftsButton.active = stack.isEmpty() || stack.is(Items.PLAYER_HEAD);
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor graphics) {
		if (this.recipeBook.isVisible() && this.narrow) {
			this.extractBackground(graphics);
			this.recipeBook.extractRenderState(graphics);
		} else {
			super.extractRenderState(graphics);
			this.recipeBook.extractRenderState(graphics);
			this.recipeBook.extractGhostRecipe(graphics, 0, 0, true);
		}
		this.extractContents(graphics);
		this.extractCarriedItem(graphics);
	}

	@Override
	protected void extractSlots(final GuiGraphicsExtractor graphics) {
		for (SlotGroup group : this.slotGroups) {
			for (SlotWidget slotWidget : group.children()) {
				if (slotWidget.slot().isActive()) {
					this.updateQuickCrafting(slotWidget);
				}
				Slot slot = slotWidget.slot();
				ItemStack stack = slot.getItem();
				if (slot.index == 23 && stack.is(Items.BARRIER)) continue;
				if (stack.is(Items.STAINED_GLASS_PANE.gray()) && stack.getSkyblockId().isEmpty()) continue;
				slotWidget.extractRenderState(graphics);
			}
		}
	}

	@Override
	public void updateScreenPositions() {
		if (this.recipeBook.isVisible() && !this.recipeBook.isWidthTooNarrow()) {
			this.leftPos = 177 + (this.width - this.imageWidth - 200) / 2;
		} else {
			this.leftPos = (this.width - this.imageWidth) / 2;
		}
		if (moreCraftsButton != null) moreCraftsButton.setPosition(this.leftPos + 152, this.topPos + 63);


		super.updateScreenPositions();
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics) {
		super.extractBackground(graphics);
		int i = this.leftPos;
		int j = (this.height - this.imageHeight) / 2;
		graphics.blit(GuiPipeline.TEXTURED, menu.mirrorverse ? MIRRORVERSE_TEXTURE.get() : TEXTURE.get(), i, j, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
		//4 px of margin to allow some space for custom resource packs that have size differences on the crafting table/inventory textures
		if (TEXTURE.isUsingFallback() && !menu.mirrorverse) graphics.blit(GuiPipeline.TEXTURED, QUICK_CRAFT, i + 143, j - 3, 0, 0, 37, 90, 37, 90);
	}

	@Override
	protected boolean isHovering(int x, int y, int width, int height, double pointX, double pointY) {
		return (!this.narrow || !this.recipeBook.isVisible()) && super.isHovering(x, y, width, height, pointX, pointY);
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
		if (this.recipeBook.mouseClicked(click, doubled)) {
			this.setFocused(this.recipeBook);
			return true;
		}
		if (this.narrow && this.recipeBook.isVisible()) {
			return true;
		}
		if (recipeBookButton.mouseClicked(click, doubled)) return true;
		if (moreCraftsButton.mouseClicked(click, doubled)) return true;
		return super.mouseClicked(click, doubled);
	}

	@Override
	protected boolean hasClickedOutside(double mouseX, double mouseY) {
		boolean bl = mouseX < (double) this.leftPos || mouseY < (double) this.topPos || mouseX >= (double) (this.leftPos + this.imageWidth) || mouseY >= (double) (this.topPos + this.imageHeight);
		return this.recipeBook.hasClickedOutside(mouseX, mouseY, this.leftPos, this.topPos, this.imageWidth, this.imageHeight) && bl;
	}
}
