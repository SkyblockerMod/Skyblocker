package de.hysky.skyblocker.events;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;

import de.hysky.skyblocker.skyblock.dungeon.secrets.Room;
import de.hysky.skyblocker.skyblock.dungeon.secrets.SecretWaypoint;

public class DungeonEvents {
	/**
	 * Called when the player loads into a dungeon after the location is sent to the scoreboard.
	 */
	public static final Event<DungeonLoaded> DUNGEON_LOADED = EventFactory.create(DungeonLoaded.class);

	/**
	 * Called immediately when the Dungeons run begins, the tab list will not have yet updated.
	 */
	public static final Event<DungeonStarted> DUNGEON_STARTED_EARLY = EventFactory.create(DungeonStarted.class);

	/**
	 * Called after the dungeons run starts and after the tab has changed to include additional information about the run such as each player's class.
	 */
	public static final Event<DungeonStarted> DUNGEON_STARTED = EventFactory.create(DungeonStarted.class);

	/**
	 * Called after the dungeons run ends and the team score is being sent in chat.
	 */
	public static final Event<DungeonEnded> DUNGEON_ENDED = EventFactory.create(DungeonEnded.class);

	public static final Event<RoomMatched> PUZZLE_MATCHED = EventFactory.create(RoomMatched.class);

	public static final Event<RoomMatched> ROOM_MATCHED = EventFactory.create(RoomMatched.class);

	public static final Event<SecretFound> SECRET_FOUND = EventFactory.create(SecretFound.class);

	public static final Event<SecretCountUpdate> SECRET_COUNT_UPDATED = EventFactory.create(SecretCountUpdate.class);

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface DungeonLoaded {
		void onDungeonLoaded();
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface DungeonStarted {
		void onDungeonStarted();
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface DungeonEnded {
		void onDungeonEnded();
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface RoomMatched {
		void onRoomMatched(Room room);
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface SecretFound {
		void onSecretFound(Room room, SecretWaypoint secretWaypoint);
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface SecretCountUpdate {
		void onSecretCountUpdate(Room room, boolean fromWS);
	}
}
