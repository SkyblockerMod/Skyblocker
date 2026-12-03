package de.hysky.skyblocker.events;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.sounds.SoundEvent;

public class PlaySoundEvents {
	/**
	 * Called upon receiving a {@link ClientboundSoundPacket} from the server.
	 *
	 * @implNote This event always fires regardless of any other events.
	 */
	public static final Event<FromServer> FROM_SERVER = EventFactory.create(FromServer.class);
	/**
	 * Called to determine whether a {@code sound} should be played or not.
	 */
	public static final Event<AllowSound> ALLOW_SOUND = EventFactory.create(AllowSound.class, EventFactory.Behavior.STOP_ON_FALSE);

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface FromServer {
		void onPlaySoundFromServer(ClientboundSoundPacket packet);
	}

	@Environment(EnvType.CLIENT)
	@FunctionalInterface
	public interface AllowSound {
		boolean allowSound(SoundEvent sound);
	}
}
