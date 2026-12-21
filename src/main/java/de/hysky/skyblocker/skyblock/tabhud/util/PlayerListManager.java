package de.hysky.skyblocker.skyblock.tabhud.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import com.mojang.authlib.GameProfile;
import it.unimi.dsi.fastutil.Pair;
import it.unimi.dsi.fastutil.ints.IntObjectPair;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectObjectMutablePair;
import it.unimi.dsi.fastutil.objects.ObjectOpenHashSet;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.mixins.accessors.PlayerTabOverlayAccessor;
import de.hysky.skyblocker.skyblock.tabhud.screenbuilder.WidgetManager;
import de.hysky.skyblocker.skyblock.tabhud.widget.HudWidget;
import de.hysky.skyblocker.skyblock.tabhud.widget.TabHudWidget;
import de.hysky.skyblocker.skyblock.tabhud.widget.element.PlainTextElement;
import de.hysky.skyblocker.utils.Utils;

/**
 * This class may be used to get data from the player list. It doesn't get its
 * data every frame, instead, a scheduler is used to update the data this class
 * is holding periodically. The list is sorted like in the vanilla game.
 */
public class PlayerListManager {
	public static boolean shouldUpdateNextTick = false;
	private static boolean playerListLoaded = false;
	private static int loadingTicks = 0;

	public static final Logger LOGGER = LoggerFactory.getLogger("Skyblocker Regex");
	private static final Pattern PLAYERS_COLUMN_PATTERN = Pattern.compile("\\s*(Players \\(\\d+\\)|Island|Coop \\(\\d+\\))\\s*");
	private static final Pattern INFO_COLUMN_PATTERN = Pattern.compile("\\s*Info\\s*");
	public static final Pattern PLAYER_NAME_PATTERN = Pattern.compile("\\[(?<level>\\d+)] (?:\\[[A-Za-z]+] )?(?<name>[A-Za-z0-9_]+)(?: .+)?");

	/**
	 * The player list in tab.
	 */
	private static List<PlayerInfo> playerList = new ArrayList<>(); // Initialize to prevent npe.

	/**
	 * The player list in tab, but a list of strings instead of {@link PlayerInfo}s.
	 *
	 * @implNote All leading and trailing whitespace are removed from the strings.
	 */
	private static List<String> playerStringList = new ArrayList<>();
	private static @Nullable String footer;
	static final Map<String, Widget> WIDGET_MAP = new Object2ObjectLinkedOpenHashMap<>(); // linked so iterating gives the same order as the vanilla tab

	private static final Set<Runnable> TAB_LISTENERS = new ObjectOpenHashSet<>(); // this might not actually be a set due to how lambdas work
	private static final Multimap<String, Consumer<Widget>> TAB_WIDGET_LISTENERS = MultimapBuilder.hashKeys().arrayListValues().build();
	private static final Set<Runnable> FOOTER_LISTENERS = new ObjectOpenHashSet<>();
	static final Map<String, HudWidget> HANDLED_TAB_WIDGETS = new Object2ObjectOpenHashMap<>();

	public static PlayerListManager.@Nullable Widget getListWidget(String name) {
		return WIDGET_MAP.get(name);
	}

	public static @Nullable HudWidget getTabWidget(String name) {
		return HANDLED_TAB_WIDGETS.get(name);
	}

	public static Set<String> getCurrentWidgets() {
		return WIDGET_MAP.keySet();
	}

	public static void addHandledTabWidget(String name, HudWidget widget) {
		HANDLED_TAB_WIDGETS.put(name, widget);
	}

	public static void registerTabListener(Runnable listener) {
		TAB_LISTENERS.add(listener);
	}

	public static void registerFooterListener(Runnable listener) {
		FOOTER_LISTENERS.add(listener);
	}

	public static void registerTabWidgetListener(String widgetName, Consumer<Widget> listener) {
		TAB_WIDGET_LISTENERS.put(widgetName, listener);
	}

	/**
	 * @return whether the player list is loaded (all 80 lines are present)
	 */
	public static boolean isPlayerListLoaded() {
		return playerListLoaded;
	}

	@Init
	public static void init() {
		ClientPlayConnectionEvents.JOIN.register((_, _, _) -> {
			playerListLoaded = false;
			loadingTicks = 0;
		});
	}

	public static void tryUpdateList() {
		if (!playerListLoaded) {
			// in the unlikely case someone has "Player List Info" disabled in Hypixel's settings
			if (loadingTicks > 40) {
				playerListLoaded = true;
			} else {
				loadingTicks++;
			}
		}
		if (shouldUpdateNextTick) {
			updateListNow();
		}
	}

	public static void updateListNow() {
		updateList();
		shouldUpdateNextTick = false;
	}

	public static void updateList() {
		if (!Utils.isOnSkyblock()) return;
		ClientPacketListener networkHandler = Minecraft.getInstance().getConnection();

		// check is needed, else game crashes on server leave
		if (networkHandler != null) {
			playerList = networkHandler.getOnlinePlayers()
					.stream()
					.sorted(PlayerTabOverlayAccessor.getOrdering())
					.toList();
			playerStringList = playerList.stream()
					.map(PlayerInfo::getTabListDisplayName)
					.filter(Objects::nonNull)
					.map(Component::getString)
					.map(String::strip)
					.toList();
		}

		if (playerList.size() >= 80) {
			playerListLoaded = true;
		}

		if (Utils.isInDungeons()) updateDungeons(null);
		else updateWidgetsFrom(playerList);
	}

	/**
	 * Update specifically for dungeons cuz they don't use the new system I HATE THEM
	 *
	 * @param lines used for the config screen
	 */
	public static void updateDungeons(@Nullable List<Component> lines) {
		if (lines != null) {
			// This is so wack I hate this
			// I hate this too
			playerList = new ArrayList<>();
			for (int i = 0; i < lines.size(); i++) {
				playerList.add(new PlayerInfo(new GameProfile(UUID.randomUUID(), String.valueOf(i)), false));
				playerList.getLast().setTabListDisplayName(lines.get(i));
			}
		}

		WIDGET_MAP.clear();
		WIDGET_MAP.put("Dungeon Buffs", Widget.EMPTY);
		WIDGET_MAP.put("Dungeon Deaths", Widget.EMPTY);
		WIDGET_MAP.put("Dungeon Downed", Widget.EMPTY);
		WIDGET_MAP.put("Dungeon Puzzles", Widget.EMPTY);
		WIDGET_MAP.put("Dungeon Discoveries", Widget.EMPTY);
		WIDGET_MAP.put("Dungeon Info", Widget.EMPTY);
		for (int i = 1; i < 6; i++) {
			WIDGET_MAP.put("Dungeon Player " + i, Widget.EMPTY);
		}

		TAB_LISTENERS.forEach(Runnable::run);
		WIDGET_MAP.forEach((key, value) -> TAB_WIDGET_LISTENERS.get(key).forEach(c -> c.accept(value)));
	}

	/**
	 * Update the tab widgets using a list of text representing the lines of the in-game TAB
	 *
	 * @param lines in-game TAB
	 */
	public static void updateWidgetsFrom(List<PlayerInfo> lines) {
		final Predicate<String> playersColumnPredicate = PLAYERS_COLUMN_PATTERN.asMatchPredicate();
		final Predicate<String> infoColumnPredicate = INFO_COLUMN_PATTERN.asMatchPredicate();

		Component sideThing = Component.empty();
		List<Component> contents = new ArrayList<>();
		List<PlayerInfo> playerListEntries = new ArrayList<>();

		boolean doingPlayers = false;
		boolean playersDone = false;
		IntObjectPair<String> hypixelWidgetName = IntObjectPair.of(0xFFFF00, "");

		WIDGET_MAP.clear();
		for (PlayerInfo playerListEntry : lines) {
			Component displayName = playerListEntry.getTabListDisplayName();
			if (displayName == null) continue;
			String string = displayName.getString();

			if (string.isBlank()) continue;
			if (!playersDone) {
				// check if Players (number)
				if (playersColumnPredicate.test(string)) {
					if (!doingPlayers) {
						doingPlayers = true;
						hypixelWidgetName = IntObjectPair.of(TextColor.AQUA.getValue(), "Players");
					}
					continue;
				}
				// Check if info, if it is, dip out
				if (infoColumnPredicate.test(string)) {
					playersDone = true;
					WIDGET_MAP.put(hypixelWidgetName.right(), new Widget(Component.empty(), contents, playerListEntries));
					contents.clear();
					playerListEntries.clear();
					continue;
				}
			} else {
				if (infoColumnPredicate.test(string)) continue;
				// New widget alert!!!!
				// Now check for : because of the farming contest ACTIVE
				// Check for mining event minutes CUZ THEY FUCKING FORGOT THE SPACE iefzeoifzeoifomezhif
				if (!string.startsWith(" ") && string.contains(":") && (!hypixelWidgetName.right().startsWith("Mining Event") || !string.toLowerCase(Locale.ENGLISH).startsWith("ends in"))) {
					if (!contents.isEmpty() || !sideThing.getString().isEmpty()) WIDGET_MAP.put(hypixelWidgetName.right(), new Widget(sideThing, contents, playerListEntries));

					sideThing = Component.empty();
					contents.clear();
					playerListEntries.clear();

					Pair<IntObjectPair<String>, ? extends Component> nameAndInfo = getNameAndInfo(displayName);
					hypixelWidgetName = nameAndInfo.left();
					if (!HANDLED_TAB_WIDGETS.containsKey(hypixelWidgetName.right())) {
						WidgetManager.addWidgetInstance(new DefaultTabHudWidget(hypixelWidgetName.right(), Component.literal(hypixelWidgetName.right()).withStyle(ChatFormatting.BOLD), hypixelWidgetName.firstInt()));
					}
					if (!nameAndInfo.right().getString().isBlank()) {
						sideThing = trim(nameAndInfo.right());
						playerListEntries.add(playerListEntry);
					}
					continue;
				}
			}
			// Add the line to the content
			contents.add(trim(displayName));
			playerListEntries.add(playerListEntry);
		}

		if (!contents.isEmpty() || !sideThing.getString().isEmpty()) WIDGET_MAP.put(hypixelWidgetName.right(), new Widget(sideThing, contents, playerListEntries));

		TAB_LISTENERS.forEach(Runnable::run);
		WIDGET_MAP.forEach((key, value) -> TAB_WIDGET_LISTENERS.get(key).forEach(c -> c.accept(value)));
	}

	private static Component trim(Component text) {
		List<Component> trimmedParts = new ArrayList<>();
		AtomicBoolean leadingSpaceFound = new AtomicBoolean(false);

		// leading spaces
		text.visitUnbounded((style, asString) -> {
			String trimmed = asString;
			if (!leadingSpaceFound.get()) {
				trimmed = trimmed.stripLeading();
				if (!trimmed.isBlank()) leadingSpaceFound.set(true);
				else return Optional.empty();
			}
			trimmedParts.add(Component.literal(trimmed).setStyle(style));
			return Optional.empty();
		}, Style.EMPTY);

		// trailing spaces
		for (int i = 0; i < trimmedParts.size(); i++) {
			Component last = trimmedParts.removeLast();
			String trimmed = last.getString().stripTrailing();
			if (!trimmed.isBlank()) {
				trimmedParts.add(Component.literal(trimmed).setStyle(last.getStyle()));
				break;
			}
		}

		MutableComponent out = Component.empty();
		trimmedParts.forEach(out::append);

		return out;
	}

	/**
	 * @param text a line of text that contains a : from the tab
	 * @return a pair containing:
	 * <ul>
	 * <li> an int and string pair for the color and the widget name </li>
	 * <li> a text with the extra info sometimes shown on the right of the : </li>
	 * </ul>
	 */
	private static Pair<IntObjectPair<String>, ? extends Component> getNameAndInfo(Component text) {
		ObjectObjectMutablePair<String, MutableComponent> toReturn = new ObjectObjectMutablePair<>("", Component.empty());
		AtomicBoolean inInfo = new AtomicBoolean(false);
		AtomicInteger colorOutput = new AtomicInteger(0xFFFF00);
		text.visitUnbounded((style, asString) -> {
			if (inInfo.get()) {
				toReturn.right().append(Component.literal(asString).withStyle(style));
			} else {
				if (asString.contains(":")) {
					inInfo.set(true);
					String[] split = asString.split(":", 2);
					toReturn.left(toReturn.left() + split[0]);
					toReturn.right().append(Component.literal(split[1]).withStyle(style));
					if (style.getColor() != null) colorOutput.set(style.getColor().getValue());
				} else {
					toReturn.left(toReturn.left() + asString);
				}
			}
			return Optional.empty();
		}, Style.EMPTY);

		return Pair.of(IntObjectPair.of(colorOutput.get(), toReturn.left()), toReturn.right());
	}

	/**
	 * @return the cached player list
	 */
	public static List<PlayerInfo> getPlayerList() {
		return playerList;
	}

	/**
	 * @return the cached player list as a list of strings
	 */
	public static List<String> getPlayerStringList() {
		return playerStringList;
	}

	public static void updateFooter(@Nullable Component f) {
		if (f == null) {
			footer = null;
		} else {
			footer = f.getString();
			if (footer.isEmpty()) {
				footer = null;
			}
			FOOTER_LISTENERS.forEach(Runnable::run);
		}
	}

	public static @Nullable String getFooter() {
		return footer;
	}

	/**
	 * Get the display name at some index of the player list and apply a pattern to
	 * it
	 *
	 * @return the matcher if p fully matches, else null
	 */
	public static @Nullable Matcher regexAt(int idx, Pattern p) {

		String str = PlayerListManager.strAt(idx);

		if (str == null) {
			return null;
		}

		Matcher m = p.matcher(str);
		if (!m.matches()) {
			LOGGER.error("no match: \"{}\" against \"{}\"", str, p);
			return null;
		} else {
			return m;
		}
	}

	/**
	 * Get the display name at some index of the player list as string
	 *
	 * @return the string or null, if the display name is null, empty or whitespace
	 * only
	 */
	public static @Nullable String strAt(int idx) {
		if (playerList.size() <= idx) {
			return null;
		}

		Component txt = playerList.get(idx).getTabListDisplayName();
		if (txt == null) {
			return null;
		}
		String str = txt.getString().trim();
		if (str.isEmpty()) {
			return null;
		}
		return str;
	}

	/**
	 * Gets the display name at some index of the player list
	 *
	 * @return the text or null, if the display name is null
	 * @implNote currently designed specifically for crimson isles faction quests
	 * widget and the rift widgets, might not work correctly without
	 * modification for other stuff. you've been warned!
	 */
	public static @Nullable Component textAt(int idx) {
		if (playerList.size() <= idx) {
			return null;
		}

		Component txt = playerList.get(idx).getTabListDisplayName();
		if (txt == null) {
			return null;
		}

		// Rebuild the text object to remove leading space that's in all faction quest
		// stuff (also removes trailing space just in case)
		MutableComponent newText = Component.empty();
		int size = txt.getSiblings().size();

		for (int i = 0; i < size; i++) {
			Component current = txt.getSiblings().get(i);
			String textToAppend = current.getString();

			// Trim leading & trailing space - this can only be done at the start and end
			// otherwise it'll produce malformed results
			if (i == 0)
				textToAppend = textToAppend.stripLeading();
			if (i == size - 1)
				textToAppend = textToAppend.stripTrailing();

			newText.append(Component.literal(textToAppend).setStyle(current.getStyle()));
		}

		// Avoid returning an empty component - Rift advertisements needed this
		if (newText.getString().isEmpty()) {
			return null;
		}

		return newText;
	}

	/**
	 * Get the display name at some index of the player list as Text as seen in the
	 * game
	 *
	 * @return the PlayerListEntry at that index
	 */
	public static PlayerInfo getRaw(int idx) {
		return playerList.get(idx);
	}

	public static int getSize() {
		return playerList.size();
	}

	private static final class DefaultTabHudWidget extends TabHudWidget {

		private DefaultTabHudWidget(String hypixelWidgetName, MutableComponent title, int color) {
			super(hypixelWidgetName, title, color, new Information(nameToId(hypixelWidgetName), title.plainCopy().append(Component.literal(" (auto)").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC))));
		}

		@Override
		protected void updateContent(Widget widget) {
			if (!widget.detail().getString().isEmpty()) addElement(new PlainTextElement(widget.detail()));
			for (Component line : widget.lines()) {
				addElement(new PlainTextElement(line));
			}
		}
	}

	/**
	 * @param detail            The text after the : on the widget's name. {@link Component#empty()} if there is none.
	 * @param lines             The different lines, trimmed.
	 * @param playerListEntries The player list entries, unprocessed. If detail is present, the whole line is included as the first line in the list.
	 */
	public record Widget(Component detail, List<Component> lines, List<PlayerInfo> playerListEntries) {
		public static final Widget EMPTY = new Widget(Component.empty(), List.of(), List.of());
		public Widget(Component detail, List<Component> lines, List<PlayerInfo> playerListEntries) {
			this.detail = detail.copy();
			this.lines = lines.stream().map(Component::copy).collect(Collectors.toList());
			this.playerListEntries = List.copyOf(playerListEntries);
		}
	}
}
