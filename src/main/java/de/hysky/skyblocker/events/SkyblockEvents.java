package de.hysky.skyblocker.events;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;

import de.hysky.skyblocker.utils.Area;
import de.hysky.skyblocker.utils.Location;
import de.hysky.skyblocker.utils.purse.PurseChangeCause;

@Environment(EnvType.CLIENT)
public final class SkyblockEvents {
	public static final Event<SkyblockJoin> JOIN = EventFactory.create(SkyblockJoin.class);

	public static final Event<SkyblockLeave> LEAVE = EventFactory.create(SkyblockLeave.class);

	public static final Event<SkyblockLocationChange> LOCATION_CHANGE = EventFactory.create(SkyblockLocationChange.class);

	public static final Event<SkyblockAreaChange> AREA_CHANGE = EventFactory.create(SkyblockAreaChange.class);
	/**
	 * Called when the player's Skyblock profile changes.
	 *
	 * @implNote This is called upon receiving the chat message for the profile change rather than the exact moment of profile change, so it may be delayed by a few seconds.
	 */
	public static final Event<ProfileChange> PROFILE_CHANGE = EventFactory.create(ProfileChange.class);

	public static final Event<PurseChange> PURSE_CHANGE = EventFactory.create(PurseChange.class);

	public static final Event<MayorChange> MAYOR_CHANGE = EventFactory.create(MayorChange.class);

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface SkyblockJoin {
		void onSkyblockJoin();
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface SkyblockLeave {
		void onSkyblockLeave();
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface SkyblockLocationChange {
		void onSkyblockLocationChange(Location location);
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface SkyblockAreaChange {
		void onSkyblockAreaChange(Area area);
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface ProfileChange {
		void onSkyblockProfileChange(String prevProfileId, String profileId);
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface PurseChange {
		void onPurseChange(double diff, PurseChangeCause cause);
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface MayorChange {
		void onMayorChange();
	}
}
