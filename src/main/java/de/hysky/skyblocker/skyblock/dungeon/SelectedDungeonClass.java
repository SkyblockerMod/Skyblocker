package de.hysky.skyblocker.skyblock.dungeon;

import java.nio.file.Path;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.mojang.serialization.Codec;

import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.skyblock.tabhud.util.PlayerListManager;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.data.ProfiledData;

/**
 * Keeps track of the dungeon class the player has selected while outside of dungeons.
 *
 * <p>Hypixel only shows the selected class in the {@code Dungeons} tab widget, the Catacombs Gate and a few chat messages,
 * so the last known class is saved for each profile.</p>
 */
public class SelectedDungeonClass {
	private static final Path FILE = SkyblockerMod.CONFIG_DIR.resolve("selected_dungeon_class.json");
	private static final Codec<DungeonClass> CODEC = Codec.STRING.xmap(DungeonClass::from, DungeonClass::displayName);
	private static final ProfiledData<DungeonClass> SELECTED_CLASS = new ProfiledData<>(FILE, CODEC);

	private static final String CLASS_GROUP = "(?<class>Archer|Berserk|Healer|Mage|Tank)";
	private static final Pattern TAB_PATTERN = Pattern.compile(CLASS_GROUP + " \\d+(?:: .+)?");
	private static final Pattern GATE_PATTERN = Pattern.compile("Currently Selected: " + CLASS_GROUP);
	private static final Pattern SELECT_MESSAGE_PATTERN = Pattern.compile("You have selected the " + CLASS_GROUP + " Dungeon Class!");
	private static final Pattern PARTY_FINDER_MESSAGE_PATTERN = Pattern.compile("Party Finder > (?<name>\\w{1,16}) (?:joined the dungeon group! \\(|set their class to )" + CLASS_GROUP + " Level \\d+[)!]");

	@Init
	public static void init() {
		SELECTED_CLASS.load();
		ClientReceiveMessageEvents.ALLOW_GAME.register(SelectedDungeonClass::onMessage);
		ScreenEvents.AFTER_INIT.register((_, screen, _, _) -> {
			if (Utils.isOnSkyblock() && screen instanceof ContainerScreen gate && screen.getTitle().getString().equals("Catacombs Gate")) {
				ScreenEvents.afterTick(screen).register(_ -> update(fromGate(gate)));
			}
		});
	}

	/**
	 * @return the class the player has selected, or {@link DungeonClass#UNKNOWN} if it was never seen on this profile
	 */
	public static DungeonClass get() {
		update(fromTab(PlayerListManager.getPlayerStringList()));
		DungeonClass selected = SELECTED_CLASS.get();
		return selected == null ? DungeonClass.UNKNOWN : selected;
	}

	private static void update(DungeonClass dungeonClass) {
		if (dungeonClass == DungeonClass.UNKNOWN || dungeonClass == SELECTED_CLASS.get()) return;
		SELECTED_CLASS.put(dungeonClass);
		SELECTED_CLASS.save();
	}

	@SuppressWarnings("SameReturnValue")
	private static boolean onMessage(Component message, boolean overlay) {
		if (!overlay && Utils.isOnSkyblock()) {
			update(fromMessage(ChatFormatting.stripFormatting(message.getString()), Minecraft.getInstance().getUser().getName()));
		}
		return true;
	}

	private static DungeonClass fromGate(ContainerScreen screen) {
		return screen.getMenu().slots.stream()
				.filter(Slot::hasItem)
				.flatMap(slot -> slot.getItem().skyblocker$getLoreStrings().stream())
				.map(GATE_PATTERN::matcher)
				.filter(Matcher::matches)
				.findFirst()
				.map(matcher -> DungeonClass.from(matcher.group("class")))
				.orElse(DungeonClass.UNKNOWN);
	}

	/**
	 * Reads the class from the {@code Dungeons} tab widget, which has a line such as {@code Archer 29: 45.2%}.
	 *
	 * @param lines the lines of the tab list without surrounding whitespace
	 * @return the class, or {@link DungeonClass#UNKNOWN} if there isn't exactly one, since the widget wouldn't tell which one is selected
	 */
	static DungeonClass fromTab(List<String> lines) {
		List<DungeonClass> classes = lines.stream()
				.map(TAB_PATTERN::matcher)
				.filter(Matcher::matches)
				.map(matcher -> DungeonClass.from(matcher.group("class")))
				.toList();
		return classes.size() == 1 ? classes.getFirst() : DungeonClass.UNKNOWN;
	}

	/**
	 * @param message    the chat message without formatting codes
	 * @param playerName the name of the player, since the party finder also announces the classes of others
	 * @return the class the player has selected according to the message, or {@link DungeonClass#UNKNOWN} if it doesn't tell
	 */
	static DungeonClass fromMessage(String message, String playerName) {
		Matcher select = SELECT_MESSAGE_PATTERN.matcher(message);
		if (select.matches()) return DungeonClass.from(select.group("class"));

		Matcher partyFinder = PARTY_FINDER_MESSAGE_PATTERN.matcher(message);
		if (partyFinder.matches() && partyFinder.group("name").equals(playerName)) return DungeonClass.from(partyFinder.group("class"));

		return DungeonClass.UNKNOWN;
	}
}
