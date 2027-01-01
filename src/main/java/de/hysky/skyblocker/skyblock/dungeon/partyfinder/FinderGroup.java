package de.hysky.skyblocker.skyblock.dungeon.partyfinder;

import java.time.Duration;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.mojang.logging.LogUtils;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

import net.azureaaron.hmapi.data.party.PartyRole;
import net.azureaaron.hmapi.events.HypixelPacketEvents;
import net.azureaaron.hmapi.network.HypixelNetworking;
import net.azureaaron.hmapi.network.packet.s2c.HypixelS2CPacket;
import net.azureaaron.hmapi.network.packet.v2.s2c.PartyInfoS2CPacket;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.inventory.Slot;

import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.config.configs.DungeonsConfig;
import de.hysky.skyblocker.config.configs.DungeonsConfig.DuplicateToKeep;
import de.hysky.skyblocker.events.DungeonEvents;
import de.hysky.skyblocker.skyblock.dungeon.DungeonClass;
import de.hysky.skyblocker.skyblock.dungeon.SelectedDungeonClass;
import de.hysky.skyblocker.skyblock.dungeon.secrets.DungeonPlayerManager;
import de.hysky.skyblocker.utils.Constants;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.render.title.Title;
import de.hysky.skyblocker.utils.render.title.TitleContainer;
import de.hysky.skyblocker.utils.scheduler.MessageScheduler;
import de.hysky.skyblocker.utils.scheduler.Scheduler;

/**
 * Helps the leader of a dungeon party finder group: kicks unwanted players, tells when the group is no longer listed
 * and enters the dungeon when the party is full.
 *
 * <p>Classes are only announced in chat, so they are tracked here. Everything runs on the client thread.</p>
 */
public class FinderGroup {
	private static final Logger LOGGER = LogUtils.getLogger();
	private static final Minecraft CLIENT = Minecraft.getInstance();

	private static final String RANK = "(?:\\[[^]]+] )?";
	private static final String NAME = "(?<name>\\w{1,16})";
	private static final Pattern JOINED_PATTERN = Pattern.compile("Party Finder > " + RANK + NAME + " joined the dungeon group! \\((?<class>\\w+) Level (?<level>\\d+)\\)");
	private static final Pattern CLASS_CHANGED_PATTERN = Pattern.compile("Party Finder > " + RANK + NAME + " set their class to (?<class>\\w+) Level (?<level>\\d+)!");
	private static final Pattern LEFT_PATTERN = Pattern.compile(RANK + NAME + " (?:has left the party|has been removed from the party|was removed from (?:the|your) party because they disconnected)\\.");
	private static final Pattern KICKED_OFFLINE_PATTERN = Pattern.compile("Kicked (?<names>.+) because they were offline\\.");
	private static final Pattern PARTY_ENDED_PATTERN = Pattern.compile("You left the party\\.|You have been kicked from the party by .+|.+ has disbanded the party!|The party was disbanded because .+");

	private static final int PARTY_SIZE = 5;
	private static final int ALERT_TICKS = 100;
	/**
	 * Hypixel doesn't allow the group to be listed again for about 5 seconds after it was full, so an earlier alert would be useless.
	 */
	private static final int RELIST_TICKS = 100;
	/**
	 * Gives everyone a moment to leave before the dungeon is entered.
	 */
	private static final int ENTER_TICKS = 60;
	private static final long RECENT_LEAVE = 2000;
	/**
	 * Players may have got their S+ just before they joined.
	 */
	private static final Duration MAX_STATS_AGE = Duration.ofMinutes(1L);

	private static final Map<String, GroupMember> MEMBERS = new HashMap<>();
	/**
	 * Someone who leaves while the dungeon is loading still plays the run, so being in the same dungeon doesn't mean being in the party.
	 */
	private static final Set<String> FORMER_MEMBERS = new HashSet<>();
	private static State state = State.NOT_LISTED;
	private static @Nullable DungeonFloor floor = null;
	private static CompletableFuture<Map<UUID, PartyRole>> partyInfo = CompletableFuture.completedFuture(Map.of());
	/**
	 * Players are checked one after another, otherwise two players with the same class could both be kicked.
	 */
	private static CompletableFuture<Void> checks = CompletableFuture.completedFuture(null);
	private static int leaveCount = 0;
	private static long lastLeave = 0;

	private enum State {
		NOT_LISTED,
		LISTED,
		FULL
	}

	@Init
	public static void init() {
		ClientReceiveMessageEvents.ALLOW_GAME.register(FinderGroup::onMessage);
		HypixelPacketEvents.PARTY_INFO.register(FinderGroup::onPacket);
		// Wait for the list of dungeon players to update
		DungeonEvents.DUNGEON_STARTED.register(() -> Scheduler.INSTANCE.schedule(FinderGroup::onRunStarted, 20));
		ScreenEvents.AFTER_INIT.register((_, screen, _, _) -> {
			if (Utils.isOnSkyblock() && screen instanceof ContainerScreen builder && screen.getTitle().getString().equals("Group Builder")) {
				ScreenEvents.afterTick(screen).register(_ -> readFloor(builder));
			}
		});
	}

	private static DungeonsConfig.PartyLeader getConfig() {
		return SkyblockerConfigManager.get().dungeons.partyLeader;
	}

	/**
	 * @param floor the floor of the player's own group, ignored if it is {@code null}
	 */
	static void setFloor(@Nullable DungeonFloor floor) {
		if (floor != null) FinderGroup.floor = floor;
	}

	private static void readFloor(ContainerScreen builder) {
		String dungeonName = "";
		String floorName = "";
		for (Slot slot : builder.getMenu().slots) {
			if (!slot.hasItem()) continue;
			String name = slot.getItem().getHoverName().getString();
			if (name.equals("Select Dungeon Type")) dungeonName = getSelected(slot);
			else if (name.equals("Select Floor")) floorName = getSelected(slot);
		}
		setFloor(DungeonFloor.parse(dungeonName, floorName));
	}

	private static String getSelected(Slot slot) {
		String prefix = "Currently Selected: ";
		return slot.getItem().skyblocker$getLoreStrings().stream()
				.filter(line -> line.startsWith(prefix))
				.findFirst()
				.map(line -> line.substring(prefix.length()))
				.orElse("");
	}

	@SuppressWarnings("SameReturnValue")
	private static boolean onMessage(Component message, boolean overlay) {
		if (!overlay && Utils.isOnHypixel()) {
			ChatFormatting.stripFormatting(message.getString()).lines().map(String::trim).forEach(FinderGroup::onLine);
		}
		return true;
	}

	private static void onLine(String line) {
		// Skip most of the chat
		if (!line.startsWith("Party Finder > ") && !line.contains("party") && !line.startsWith("Kicked ")) return;

		switch (line) {
			case "Party Finder > Your party has been queued in the dungeon finder!" -> onListed();
			case "Party Finder > Your dungeon group is full! Click here to warp to the dungeon!" -> onFull();
			// Hypixel removed the group, for example because the only other player left
			case "Party Finder > Your group has been removed from the party finder!" -> {
				if (state == State.LISTED) requestPartyInfo().thenAcceptAsync(party -> alertDelisted(party.size()), CLIENT);
				state = State.NOT_LISTED;
			}
			// The player did this, so there is no need for an alert
			case "Party Finder > Your group has been de-listed!", "You left the party." -> state = State.NOT_LISTED;
			default -> {}
		}

		Matcher joined = JOINED_PATTERN.matcher(line);
		if (joined.matches()) {
			onJoined(new GroupMember(joined.group("name"), DungeonClass.from(joined.group("class")), Integer.parseInt(joined.group("level")), true));
			return;
		}

		Matcher classChanged = CLASS_CHANGED_PATTERN.matcher(line);
		if (classChanged.matches()) {
			String name = classChanged.group("name");
			GroupMember previous = MEMBERS.get(name);
			// Players who didn't join through the party finder were invited
			boolean replaceable = previous != null && previous.replaceable();
			if (!isSelf(name)) MEMBERS.put(name, new GroupMember(name, DungeonClass.from(classChanged.group("class")), Integer.parseInt(classChanged.group("level")), replaceable));
			return;
		}

		Matcher left = LEFT_PATTERN.matcher(line);
		if (left.matches()) onLeft(left.group("name"));

		Matcher kickedOffline = KICKED_OFFLINE_PATTERN.matcher(line);
		if (kickedOffline.matches()) {
			for (String name : kickedOffline.group("names").split(", ")) onLeft(name.replaceFirst(RANK, ""));
		}

		if (PARTY_ENDED_PATTERN.matcher(line).matches()) clearMembers();
	}

	private static boolean isSelf(String name) {
		return name.equals(CLIENT.getUser().getName());
	}

	private static void clearMembers() {
		MEMBERS.clear();
		FORMER_MEMBERS.clear();
		leaveCount++;
	}

	private static void onListed() {
		state = State.LISTED;
		if (getConfig().kickDuplicateClasses && SelectedDungeonClass.get() == DungeonClass.UNKNOWN) PartyFinderScreen.askForClass();
	}

	private static void onJoined(GroupMember joined) {
		if (isSelf(joined.name())) {
			// The player joined the group of someone else
			clearMembers();
			state = State.NOT_LISTED;
			floor = null;
			return;
		}

		List<String> rivals = MEMBERS.values().stream()
				.filter(member -> member.dungeonClass() == joined.dungeonClass() && !member.name().equals(joined.name()))
				.map(GroupMember::name)
				.toList();
		FORMER_MEMBERS.remove(joined.name());
		MEMBERS.put(joined.name(), joined);

		DungeonsConfig.PartyLeader config = getConfig();
		boolean checkRequirements = config.kickUnmetRequirements && !SkyblockerConfigManager.get().dungeons.partyRequirements.isEmpty();
		if (!config.kickDuplicateClasses && !checkRequirements) return;
		checks = checks.thenComposeAsync(_ -> requestPartyInfo(), CLIENT)
				.thenComposeAsync(party -> isLeader(party) ? check(joined.name(), rivals, checkRequirements) : CompletableFuture.completedFuture(null), CLIENT)
				.exceptionally(e -> {
					LOGGER.error("[Skyblocker Party Finder] Failed to check {}", joined.name(), e);
					return null;
				});
	}

	/**
	 * Kicks the player, or the current members with the same class, if they don't fit into the party.
	 *
	 * @param rivals the names of the players who had the same class when the player joined
	 */
	private static CompletableFuture<Void> check(String name, List<String> rivals, boolean checkRequirements) {
		GroupMember joined = MEMBERS.get(name);
		// The player already left
		if (joined == null) return CompletableFuture.completedFuture(null);

		DungeonsConfig.PartyLeader config = getConfig();
		boolean checkDuplicates = config.kickDuplicateClasses && canBeKickedAsDuplicate(joined.dungeonClass());
		if (checkDuplicates && joined.dungeonClass() == SelectedDungeonClass.get()) {
			kick(name, "Duplicate " + joined.dungeonClass().displayName());
			return CompletableFuture.completedFuture(null);
		}

		List<GroupMember> duplicates = checkDuplicates ? getDuplicates(joined, rivals) : List.of();
		boolean compareMagicalPower = !duplicates.isEmpty() && config.duplicateToKeep == DuplicateToKeep.HIGHER_MAGICAL_POWER;
		Map<String, CompletableFuture<Optional<DungeonStats>>> stats = new HashMap<>();
		if (checkRequirements || compareMagicalPower) stats.put(name, DungeonStats.load(name, MAX_STATS_AGE));
		if (compareMagicalPower) duplicates.forEach(duplicate -> stats.put(duplicate.name(), DungeonStats.load(duplicate.name(), DungeonStats.CACHE_TIME)));

		return CompletableFuture.allOf(stats.values().toArray(CompletableFuture[]::new)).thenRunAsync(() -> {
			Map<String, DungeonStats> loadedStats = new HashMap<>();
			stats.forEach((player, future) -> future.join().ifPresent(playerStats -> loadedStats.put(player, playerStats)));
			decide(name, rivals, checkDuplicates, checkRequirements, loadedStats);
		}, CLIENT);
	}

	/**
	 * @return whether the config allows kicking duplicates of this class from the current party
	 */
	private static boolean canBeKickedAsDuplicate(DungeonClass dungeonClass) {
		if (dungeonClass == DungeonClass.UNKNOWN) return false;
		Set<DungeonClass> taken = EnumSet.of(SelectedDungeonClass.get());
		MEMBERS.values().forEach(member -> taken.add(member.dungeonClass()));
		if (GroupMember.onlyMissesOptional(taken, getConfig().allowDuplicatesWhenMissing)) return false;
		return getConfig().onlyMyClass ? dungeonClass == SelectedDungeonClass.get() : !getConfig().allowedDuplicates.contains(dungeonClass);
	}

	private static List<GroupMember> getDuplicates(GroupMember joined, List<String> rivals) {
		return rivals.stream()
				.map(MEMBERS::get)
				.filter(rival -> rival != null && rival.dungeonClass() == joined.dungeonClass())
				.toList();
	}

	private static void decide(String name, List<String> rivals, boolean checkDuplicates, boolean checkRequirements, Map<String, DungeonStats> stats) {
		// Someone may have left or changed their class while the stats were loading
		GroupMember joined = MEMBERS.get(name);
		if (joined == null || Utils.isInDungeons()) return;

		Map<String, String> replaced = new HashMap<>();
		for (GroupMember rival : checkDuplicates ? getDuplicates(joined, rivals) : List.<GroupMember>of()) {
			GroupMember.Comparison comparison = GroupMember.compare(joined, rival, getConfig().duplicateToKeep, getMagicalPower(stats, name), getMagicalPower(stats, rival.name()));
			if (!comparison.joinedStays()) {
				kick(name, comparison.reason());
				return;
			}
			replaced.put(rival.name(), comparison.reason());
		}

		if (checkRequirements) {
			DungeonStats joinedStats = stats.get(name);
			if (joinedStats == null || floor == null) {
				sendMessage(Component.translatable(floor == null ? "skyblocker.partyFinder.unknownFloor" : "skyblocker.partyFinder.checkFailed", name).withStyle(ChatFormatting.RED));
				// Someone who couldn't be checked doesn't replace a player who already was
				if (!replaced.isEmpty()) kick(name, "Duplicate " + joined.dungeonClass().displayName());
				return;
			}
			DungeonStats.UnmetRequirement unmet = joinedStats.getUnmetRequirement(name, floor, SkyblockerConfigManager.get().dungeons.partyRequirements);
			if (unmet != null) {
				kick(name, unmet.reason());
				return;
			}
		}
		replaced.forEach(FinderGroup::kick);
	}

	private static @Nullable Integer getMagicalPower(Map<String, DungeonStats> stats, String name) {
		return stats.containsKey(name) ? stats.get(name).magicalPower() : null;
	}

	private static void kick(String name, String reason) {
		MEMBERS.remove(name);
		leaveCount++;
		String command = "/party kick " + name;
		if (getConfig().announceKicks) {
			MessageScheduler.INSTANCE.sendMessageAfterCooldown("/pc Kicking %s: %s".formatted(name, reason), true);
			MessageScheduler.INSTANCE.queueMessage(command, true, 6);
		} else {
			sendMessage(Component.translatable("skyblocker.partyFinder.kicking", name, reason).withStyle(ChatFormatting.RED));
			MessageScheduler.INSTANCE.sendMessageAfterCooldown(command, true);
		}
	}

	private static void onLeft(String name) {
		MEMBERS.remove(name);
		FORMER_MEMBERS.add(name);
		leaveCount++;
		lastLeave = System.currentTimeMillis();
		if (state == State.FULL) checkFullGroup();
	}

	private static void onFull() {
		state = State.FULL;
		// This message can arrive just after the last player was already kicked
		if (System.currentTimeMillis() - lastLeave < RECENT_LEAVE) checkFullGroup();
		if (!getConfig().enterWhenFull) return;

		int previousLeaveCount = leaveCount;
		// The group counts as full before the last player was checked
		checks.thenRunAsync(() -> Scheduler.INSTANCE.schedule(() -> checks
				.thenComposeAsync(_ -> requestPartyInfo(), CLIENT)
				.thenAcceptAsync(party -> {
					if (leaveCount == previousLeaveCount && state == State.FULL && isLeader(party) && party.size() >= PARTY_SIZE) enterDungeon();
				}, CLIENT), ENTER_TICKS), CLIENT);
	}

	private static void enterDungeon() {
		if (Utils.isInDungeons()) return;
		if (floor == null) {
			sendMessage(Component.translatable("skyblocker.partyFinder.unknownFloor").withStyle(ChatFormatting.RED));
			return;
		}
		sendMessage(Component.translatable("skyblocker.partyFinder.entering", floor.toString()).withStyle(ChatFormatting.GREEN));
		MessageScheduler.INSTANCE.sendMessageAfterCooldown("/joininstance " + floor.instanceName(), true);
	}

	/**
	 * A full group isn't listed anymore, so nobody can replace a player who left.
	 */
	private static void checkFullGroup() {
		Scheduler.INSTANCE.schedule(() -> requestPartyInfo().thenAcceptAsync(party -> {
			if (state != State.FULL || !isLeader(party) || party.size() >= PARTY_SIZE) return;
			state = State.NOT_LISTED;
			alertDelisted(party.size());
		}, CLIENT), RELIST_TICKS);
	}

	private static void alertDelisted(int players) {
		if (!getConfig().delistAlert) return;
		TitleContainer.addTitleAndPlaySound(new Title("skyblocker.partyFinder.delistedTitle", ChatFormatting.RED), ALERT_TICKS);
		// The title is easy to miss while a menu is open. There is no party left if everyone else is gone.
		sendMessage(Component.translatable("skyblocker.partyFinder.delisted", Math.max(players, 1), PARTY_SIZE).withStyle(ChatFormatting.RED));
	}

	private static void onRunStarted() {
		state = State.NOT_LISTED;
		for (DungeonPlayerManager.DungeonPlayer player : DungeonPlayerManager.getPlayers()) {
			if (player == null || player.dungeonClass() == DungeonClass.UNKNOWN || isSelf(player.name()) || FORMER_MEMBERS.contains(player.name())) continue;
			GroupMember previous = MEMBERS.get(player.name());
			MEMBERS.put(player.name(), new GroupMember(player.name(), player.dungeonClass(), previous == null ? 0 : previous.classLevel(), false));
		}
	}

	/**
	 * @return the current members of the party with their roles, empty if there is no party or Hypixel doesn't answer
	 */
	private static CompletableFuture<Map<UUID, PartyRole>> requestPartyInfo() {
		if (partyInfo.isDone()) {
			partyInfo = new CompletableFuture<Map<UUID, PartyRole>>().completeOnTimeout(Map.of(), 5, TimeUnit.SECONDS);
			sendPartyInfoRequest();
		}
		return partyInfo;
	}

	private static void sendPartyInfoRequest() {
		// The player may have left the server since this was scheduled, and sending the packet elsewhere throws an exception
		if (!net.azureaaron.hmapi.utils.Utils.isOnHypixel()) {
			partyInfo.complete(Map.of());
		} else if (!HypixelNetworking.sendPartyInfoC2SPacket(2).sent()) {
			Scheduler.INSTANCE.schedule(FinderGroup::sendPartyInfoRequest, 20);
		}
	}

	private static void onPacket(HypixelS2CPacket packet) {
		if (packet instanceof PartyInfoS2CPacket(var inParty, var members)) partyInfo.complete(inParty && members != null ? members : Map.of());
	}

	private static boolean isLeader(Map<UUID, PartyRole> party) {
		return party.get(CLIENT.getUser().getProfileId()) == PartyRole.LEADER;
	}

	private static void sendMessage(MutableComponent message) {
		if (CLIENT.player != null) CLIENT.player.sendSystemMessage(Constants.PREFIX.get().append(message));
	}
}
