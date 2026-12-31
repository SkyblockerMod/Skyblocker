package de.hysky.skyblocker.skyblock.dungeon.partyfinder;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.jspecify.annotations.Nullable;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractContainerWidget;
import net.minecraft.client.gui.components.AbstractScrollArea;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignTextSlot;

public class FinderSettingsContainer extends AbstractContainerWidget {
	private boolean isInitialized = false;
	private @Nullable OptionDropdownWidget floorSelector;
	private @Nullable OptionDropdownWidget dungeonTypeSelector;
	private @Nullable OptionDropdownWidget sortGroupsSelector;

	private @Nullable RangedValueWidget classLevelRange;
	private @Nullable RangedValueWidget dungeonLevelRange;

	private @Nullable AbstractContainerWidget currentlyOpenedOption = null;

	private final RequirementWidget minimumCompletion = new RequirementWidget.MinimumCompletion(0, 0, 104);
	private final RequirementWidget maximumTime = new RequirementWidget.MaximumTime(0, 0, 104);
	private final RequirementWidget minimumMagicalPower = new RequirementWidget.MinimumMagicalPower(0, 0, 104);

	private final List<AbstractWidget> initializedWidgets = new ArrayList<>(List.of(minimumCompletion, maximumTime, minimumMagicalPower));


	public FinderSettingsContainer(int x, int y, int height) {
		super(x, y, 336, height, Component.empty(), AbstractScrollArea.defaultSettings(4));
		positionRequirements();
	}

	@Override
	public void setRectangle(int width, int height, int x, int y) {
		super.setRectangle(width, height, x, y);
		if (this.floorSelector != null) floorSelector.setPosition(x + width / 4 - 70, y + 20);
		if (this.dungeonTypeSelector != null) dungeonTypeSelector.setPosition(x + 3 * width / 4 - 70, y + 20);
		if (this.sortGroupsSelector != null) sortGroupsSelector.setPosition(x + width / 2 - 70, y + 120);
		if (this.classLevelRange != null) classLevelRange.setPosition(x + width / 4 - 50, y + 70);
		if (this.dungeonLevelRange != null) dungeonLevelRange.setPosition(x + 3 * width / 4 - 50, y + 70);
		positionRequirements();
	}

	private void positionRequirements() {
		int middle = getX() + getWidth() / 2 - 52;
		minimumCompletion.setPosition(middle - 110, getY() + 170);
		maximumTime.setPosition(middle, getY() + 170);
		minimumMagicalPower.setPosition(middle + 110, getY() + 170);
	}

	/**
	 * Handles everything in the Settings page
	 * @param screen the parent Party Finder screen
	 * @param inventoryName le inventory name
	 * @return returns false if it doesn't know what's happening
	 */
	public boolean handle(PartyFinderScreen screen, String inventoryName) {
		String nameLowerCase = inventoryName.toLowerCase(Locale.ENGLISH);
		ChestMenu handler = screen.getHandler();
		if (!isInitialized) {
			if (!nameLowerCase.contains("search settings")) return false;
			isInitialized = true;
			//System.out.println("initializing");
			for (Slot slot : handler.slots) {
				if (slot.index > handler.getRowCount() * 9 - 1) break;
				if (!slot.hasItem()) continue;
				ItemStack stack = slot.getItem();
				//System.out.println(stack.toString());
				String name = stack.getHoverName().getString().toLowerCase(Locale.ENGLISH);
				if (name.contains("floor")) {

					//System.out.println("Floor selector created");
					this.floorSelector = new OptionDropdownWidget(screen, stack.getHoverName(), getX() + getWidth() / 4 - 70, getY() + 20, 140, 170, slot.index);
					if (!setSelectedElementFromTooltip(slot, stack, floorSelector)) return false;

					initializedWidgets.add(floorSelector);

				} else if (name.contains("dungeon type")) {

					this.dungeonTypeSelector = new OptionDropdownWidget(screen, stack.getHoverName(), getX() + (3 * getWidth()) / 4 - 70, getY() + 20, 140, 100, slot.index);
					if (!setSelectedElementFromTooltip(slot, stack, dungeonTypeSelector)) return false;

					initializedWidgets.add(dungeonTypeSelector);

				} else if (name.contains("groups")) {

					this.sortGroupsSelector = new OptionDropdownWidget(screen, stack.getHoverName(), getX() + getWidth() / 2 - 70, getY() + 120, 140, 100, slot.index);
					if (!setSelectedElementFromTooltip(slot, stack, sortGroupsSelector)) return false;

					initializedWidgets.add(sortGroupsSelector);

				} else if (name.contains("class level")) {

					this.classLevelRange = new RangedValueWidget(screen, stack.getHoverName(), getX() + getWidth() / 4 - 50, getY() + 70, 100, slot.index);
					if (!setRangeFromTooltip(stack, classLevelRange)) return false;

					initializedWidgets.add(classLevelRange);

				} else if (name.contains("dungeon level")) {

					this.dungeonLevelRange = new RangedValueWidget(screen, stack.getHoverName(), getX() + 3 * (getWidth()) / 4 - 50, getY() + 70, 100, slot.index);
					if (!setRangeFromTooltip(stack, dungeonLevelRange)) return false;

					initializedWidgets.add(dungeonLevelRange);

				}
			}
		}
		if (nameLowerCase.contains("search settings")) {
			updateSelectedValues(handler);
			if (floorSelector != null) floorSelector.close();
			if (dungeonTypeSelector != null) dungeonTypeSelector.close();
			if (sortGroupsSelector != null) sortGroupsSelector.close();
			if (classLevelRange != null) classLevelRange.setState(RangedValueWidget.State.CLOSED);
			if (dungeonLevelRange != null) dungeonLevelRange.setState(RangedValueWidget.State.CLOSED);

			screen.partyFinderButton.active = true;
			currentlyOpenedOption = null;

			for (int i = (handler.getRowCount() - 1) * 9; i < handler.getRowCount() * 9; i++) {
				Slot slot = handler.slots.get(i);
				if (slot.hasItem() && slot.getItem().is(Items.ARROW)) {
					screen.partyButtonSlotId = slot.index;
				}
			}
			return true;
		} else {
			screen.partyFinderButton.active = false;

			if (nameLowerCase.contains("floor")) {
				updateDropdownOptionWidget(handler, floorSelector);
				return true;
			} else if (nameLowerCase.contains("select type")) {
				updateDropdownOptionWidget(handler, dungeonTypeSelector);
				return true;
			} else if (nameLowerCase.contains("class level range")) {
				updateRangedValue(handler, classLevelRange);
				return true;
			} else if (nameLowerCase.contains("dungeon level range")) {
				updateRangedValue(handler, dungeonLevelRange);
				return true;
			} else if (nameLowerCase.contains("sort")) {
				updateDropdownOptionWidget(handler, sortGroupsSelector);
				return true;
			}
		}
		return false;
	}

	/**
	 * The server decides what is selected, so the clicked values are replaced with the ones it reports.
	 */
	private void updateSelectedValues(ChestMenu handler) {
		for (Slot slot : handler.slots) {
			if (slot.index > handler.getRowCount() * 9 - 1) break;
			if (!slot.hasItem()) continue;
			ItemStack stack = slot.getItem();
			String name = stack.getHoverName().getString().toLowerCase(Locale.ENGLISH);
			if (name.contains("floor")) {
				if (floorSelector != null) setSelectedElementFromTooltip(slot, stack, floorSelector);
			} else if (name.contains("dungeon type")) {
				if (dungeonTypeSelector != null) setSelectedElementFromTooltip(slot, stack, dungeonTypeSelector);
			} else if (name.contains("groups")) {
				if (sortGroupsSelector != null) setSelectedElementFromTooltip(slot, stack, sortGroupsSelector);
			} else if (name.contains("class level")) {
				if (classLevelRange != null) setRangeFromTooltip(stack, classLevelRange);
			} else if (name.contains("dungeon level")) {
				if (dungeonLevelRange != null) setRangeFromTooltip(stack, dungeonLevelRange);
			}
		}
	}

	private int findBackSlotId(ChestMenu handler) {
		int backId = -1;
		for (int i = (handler.getRowCount() - 1) * 9; i < handler.getRowCount() * 9; i++) {
			Slot slot = handler.slots.get(i);
			if (slot.hasItem() && slot.getItem().is(Items.ARROW)) {
				backId = slot.index;
				break;
			}
		}
		return backId;
	}

	/**
	 * @return true if all goes well
	 */
	private boolean setRangeFromTooltip(ItemStack stack, RangedValueWidget widget) {
		for (String text : stack.skyblocker$getLoreStrings()) {
			String textLowerCase = text.toLowerCase(Locale.ENGLISH);
			if (textLowerCase.contains("selected:")) {
				String[] split = text.split(":");
				if (split.length < 2) return false;
				String[] minAndMax = split[1].split("-");
				if (minAndMax.length < 2) return false;
				//System.out.println(textLowerCase);
				//System.out.println("Min and max: " + minAndMax[0] + " " + minAndMax[1]);
				int leMin = -1;
				int leMax = -1;
				try { leMin = Integer.parseInt(minAndMax[0].trim()); } catch (NumberFormatException _) {}
				try { leMax = Integer.parseInt(minAndMax[1].trim()); } catch (NumberFormatException _) {}

				widget.setMinAndMax(leMin, leMax);
				return true;
			}
		}
		return false;
	}

	/**
	 * @return true if all goes well
	 */
	private boolean setSelectedElementFromTooltip(Slot slot, ItemStack stack, OptionDropdownWidget dropdownWidget) {
		for (String text : stack.skyblocker$getLoreStrings()) {
			String textLowerCase = text.toLowerCase(Locale.ENGLISH);
			if (textLowerCase.contains("selected:")) {
				String[] split = text.split(":");
				if (split.length < 2) return false;
				String floorName = split[1].trim();
				dropdownWidget.setSelectedOption(dropdownWidget.new Option(floorName, stack, slot.index));
				return true;
			}
		}
		return false;
	}

	public boolean handleSign(SignBlockEntity sign, SignTextSlot slot) {
		if (!isInitialized) return false;
		if (currentlyOpenedOption == classLevelRange) {
			return updateValues(sign, slot, classLevelRange);
		} else if (currentlyOpenedOption == dungeonLevelRange) {
			return updateValues(sign, slot, dungeonLevelRange);
		}
		return false;
	}

	private boolean updateValues(SignBlockEntity sign, SignTextSlot slot, RangedValueWidget valueWidget) {
		RangedValueWidget.State state;
		String lowerCase = sign.getText(slot).getMessages(false).get(3).getString().toLowerCase(Locale.ENGLISH);
		if (lowerCase.contains("max")) {
			state = RangedValueWidget.State.MODIFYING_MAX;
		} else if (lowerCase.contains("min")) {
			state = RangedValueWidget.State.MODIFYING_MIN;
		} else return false;
		// Focusing a widget again clears the focus of its children, so the text field has to be focused last
		this.setFocused(valueWidget);
		valueWidget.setState(state);
		return true;
	}

	private void updateDropdownOptionWidget(ChestMenu handler, @Nullable OptionDropdownWidget dropdownWidget) {
		if (dropdownWidget == null) return;
		currentlyOpenedOption = dropdownWidget;
		List<OptionDropdownWidget.Option> entries = new ArrayList<>();
		for (Slot slot : handler.slots) {
			if (slot.index > (handler.getRowCount() - 1) * 9 - 1) break;
			if (slot.hasItem() && !slot.getItem().is(Items.STAINED_GLASS_PANE.black())) {
				entries.add(dropdownWidget.new Option(slot.getItem().getHoverName().getString(), slot.getItem(), slot.index));
			}
		}
		int backId = findBackSlotId(handler);
		dropdownWidget.open(entries, backId);
	}

	private void updateRangedValue(ChestMenu handler, @Nullable RangedValueWidget valueWidget) {
		if (valueWidget == null) return;
		currentlyOpenedOption = valueWidget;
		int min = -1;
		int max = -1;
		for (Slot slot : handler.slots) {
			if (slot.index > (handler.getRowCount() - 1) * 9 - 1) break;
			if (slot.hasItem() && slot.getItem().getHoverName().getString().toLowerCase(Locale.ENGLISH).contains("min")) {
				min = slot.index;
			} else if (slot.hasItem() && slot.getItem().getHoverName().getString().toLowerCase(Locale.ENGLISH).contains("max")) {
				max = slot.index;
			}
		}
		int backId = findBackSlotId(handler);

		valueWidget.setStateAndSlots(RangedValueWidget.State.OPEN, min, max, backId);
	}

	public void setVisible(boolean visible) {
		this.visible = visible;
		this.minimumCompletion.visible = visible;
		this.maximumTime.visible = visible;
		this.minimumMagicalPower.visible = visible;
		if (floorSelector != null) this.floorSelector.visible = visible;
		if (dungeonTypeSelector != null) this.dungeonTypeSelector.visible = visible;
		if (classLevelRange != null) this.classLevelRange.visible = visible;
		if (dungeonLevelRange != null) this.dungeonLevelRange.visible = visible;
		if (sortGroupsSelector != null) this.sortGroupsSelector.visible = visible;
	}

	public boolean canInteract(AbstractContainerWidget widget) {
		return currentlyOpenedOption == null || currentlyOpenedOption == widget;
	}

	public boolean hasOpenOption() {
		return currentlyOpenedOption != null;
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
		if (hasOpenOption()) {
			return currentlyOpenedOption.mouseClicked(click, doubled);
		}
		return super.mouseClicked(click, doubled);
	}

	@Override
	protected void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
		if (!visible || !isInitialized) return;
		if (this.classLevelRange != null) this.classLevelRange.extractRenderState(graphics, mouseX, mouseY, a);
		if (this.dungeonLevelRange != null) this.dungeonLevelRange.extractRenderState(graphics, mouseX, mouseY, a);

		this.minimumCompletion.extractRenderState(graphics, mouseX, mouseY, a);
		this.maximumTime.extractRenderState(graphics, mouseX, mouseY, a);
		this.minimumMagicalPower.extractRenderState(graphics, mouseX, mouseY, a);

		// Render the dropdowns last to fix overlap issue.
		if (this.sortGroupsSelector != null) this.sortGroupsSelector.extractRenderState(graphics, mouseX, mouseY, a);
		if (this.floorSelector != null) this.floorSelector.extractRenderState(graphics, mouseX, mouseY, a);
		if (this.dungeonTypeSelector != null) this.dungeonTypeSelector.extractRenderState(graphics, mouseX, mouseY, a);
	}

	@Override
	public List<? extends GuiEventListener> children() {
		return initializedWidgets;
	}

	@Override
	protected void updateWidgetNarration(NarrationElementOutput builder) {}

	@Override
	protected int contentHeight() {
		return 0;
	}

	@Override
	protected double scrollRate() {
		return 0;
	}
}
