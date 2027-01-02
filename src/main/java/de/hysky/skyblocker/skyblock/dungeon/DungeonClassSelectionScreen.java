package de.hysky.skyblocker.skyblock.dungeon;

import java.util.EnumSet;
import java.util.List;
import java.util.function.Function;

import org.jspecify.annotations.Nullable;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import de.hysky.skyblocker.config.SkyblockerConfig;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.config.screens.powdertracker.ItemTickList;

/**
 * Selects the dungeon classes of a config option. The selection is saved when the screen is closed.
 */
public class DungeonClassSelectionScreen extends Screen {
	private final HeaderAndFooterLayout layout = new HeaderAndFooterLayout(this);
	private final @Nullable Screen parent;
	private final Function<SkyblockerConfig, List<DungeonClass>> option;
	private final EnumSet<DungeonClass> selected = EnumSet.noneOf(DungeonClass.class);
	private ItemTickList<DungeonClass> classList;

	/**
	 * @param option gets the list of selected classes from the config
	 */
	public DungeonClassSelectionScreen(@Nullable Screen parent, Component title, Function<SkyblockerConfig, List<DungeonClass>> option) {
		super(title);
		this.parent = parent;
		this.option = option;
		selected.addAll(option.apply(SkyblockerConfigManager.get()));
	}

	@Override
	protected void init() {
		layout.addTitleHeader(title, font);
		classList = layout.addToContents(new ItemTickList<>(minecraft, width, layout.getContentHeight(), layout.getHeaderHeight(), 24, selected, DungeonClass.PLAYABLE, true).init());
		layout.addToFooter(Button.builder(CommonComponents.GUI_DONE, _ -> onClose()).build());
		repositionElements();
		layout.visitWidgets(this::addRenderableWidget);
	}

	@Override
	protected void repositionElements() {
		classList.updateSize(width, layout);
		layout.arrangeElements();
	}

	@Override
	public void onClose() {
		SkyblockerConfigManager.update(config -> {
			List<DungeonClass> classes = option.apply(config);
			classes.clear();
			classes.addAll(selected);
		});
		minecraft.gui.setScreen(parent);
	}
}
