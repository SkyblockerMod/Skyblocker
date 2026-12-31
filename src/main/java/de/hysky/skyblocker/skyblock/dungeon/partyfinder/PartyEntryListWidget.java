package de.hysky.skyblocker.skyblock.dungeon.partyfinder;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import org.jspecify.annotations.Nullable;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.CommonColors;

public class PartyEntryListWidget extends ContainerObjectSelectionList<PartyEntry> {
	protected List<PartyEntry> partyEntries;

	protected boolean isActive = true;

	private String search = "";

	/**
	 * In ticks.
	 */
	private static final int HOVER_DELAY = 5;
	private @Nullable PartyEntry lastHovered = null;
	private int hoveredTicks = 0;

	public static String BASE_SKULL_NBT = """
			{
			"SkullOwner": {
				"Id": [
						1215241996,
						-1849412511,
						-1161255720,
						-889217537
					],
				"Properties": {
				"textures": [
					{
					"Value": "%TEXTURE%"
					}
				]
				}
			}
			}
			""";

	public PartyEntryListWidget(Minecraft minecraftClient, int width, int height, int y, int itemHeight) {
		super(minecraftClient, width, height, y, itemHeight);
	}

	@Override
	public int getRowWidth() {
		return 336;
	}

	public void setEntries(List<PartyEntry> partyEntries) {
		this.partyEntries = partyEntries;
		updateDisplay();
	}

	public void updateDisplay() {
		List<PartyEntry> entries = new ArrayList<>(partyEntries);
		entries.removeIf(partyEntry -> !partyEntry.note.toLowerCase(Locale.ENGLISH).contains(search) && !(partyEntry instanceof PartyEntry.YourParty));
		entries.sort(Comparator.comparing(PartyEntry::isLocked).thenComparing(PartyEntry::hasUnmetRequirement).thenComparing(PartyEntry::isClassTaken));
		entries.sort(Comparator.comparing(partyEntry -> !(partyEntry instanceof PartyEntry.YourParty)));
		if (entries.isEmpty() && !partyEntries.isEmpty()) {
			entries.add(new PartyEntry.NoParties());
		}
		replaceEntries(entries);
	}

	/**
	 * @return whether all parties are for the same floor, which means that the player searches for that floor
	 */
	boolean isSingleFloor() {
		List<PartyEntry> parties = partyEntries.stream().filter(party -> !(party instanceof PartyEntry.YourParty)).toList();
		return parties.stream().allMatch(party -> party.isSameFloor(parties.getFirst()));
	}

	/**
	 * Checks the requirements of all parties if they are for the same floor. Otherwise only the party under the mouse is checked,
	 * since the stats of every player have to be requested.
	 *
	 * @return whether some of the checks aren't done yet
	 */
	boolean checkRequirements() {
		if (isSingleFloor()) {
			for (PartyEntry party : partyEntries) {
				if (!(party instanceof PartyEntry.YourParty)) party.checkRequirements();
			}
		} else {
			PartyEntry hovered = getHovered();
			hoveredTicks = hovered == lastHovered ? hoveredTicks + 1 : 0;
			lastHovered = hovered;
			// Don't check every party the mouse moves over
			if (hovered != null && !(hovered instanceof PartyEntry.YourParty) && hoveredTicks >= HOVER_DELAY) hovered.checkRequirements();
		}
		return partyEntries.stream().anyMatch(PartyEntry::isCheckingRequirements);
	}

	public void setSearch(String s) {
		search = s.toLowerCase(Locale.ENGLISH);
		updateDisplay();
		refreshScrollAmount();
	}

	@Override
	protected int scrollBarX() {
		return this.width / 2 + getRowWidth() / 2 + 2;
	}


	public void setWidgetActive(boolean active) {
		isActive = active;
	}

	// Mojmap conversion: this is not meant to override isActive
	public boolean isWidgetActive() {
		return isActive;
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent click, boolean doubled) {
		if (!visible) return false;
		return super.mouseClicked(click, doubled);
	}

	@Override
	public void extractWidgetRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
		//context.drawGuiTexture(BACKGROUND_TEXTURE, x, top-8, getRowWidth()+16+6, bottom-top+16);

		if (children().isEmpty()) {
			Component string = Component.translatable("skyblocker.partyFinder.loadingError");
			Font textRenderer = Minecraft.getInstance().font;
			graphics.textWithWordWrap(textRenderer, string, getRowLeft(), getY() + 10, getRowWidth(), CommonColors.WHITE, false);
		} else super.extractWidgetRenderState(graphics, mouseX, mouseY, a);
	}

	@Override
	protected void extractListSeparators(GuiGraphicsExtractor graphics) {
	}

	@Override
	protected void extractListBackground(GuiGraphicsExtractor graphics) {
	}
}
