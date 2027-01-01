package de.hysky.skyblocker.skyblock.dwarven.profittrackers.corpse;

import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/** Associates a Resourceful notice with the immediately following corpse loot. */
final class ResourcefulMessageTracker {
	private static final String NOTICE = "LUCKY! Your Resourceful perk saved your key from being consumed!";
	private static final Pattern HEADER = Pattern.compile(" {2}(UMBER|TUNGSTEN|VANGUARD) CORPSE LOOT! *");
	private static final long TIMEOUT = TimeUnit.SECONDS.toNanos(5);
	private long noticeTime;
	private boolean pending;

	boolean onMessage(String message, long now) {
		if (NOTICE.equals(message)) {
			pending = true;
			noticeTime = now;
			return false;
		}
		if (!pending) return false;
		if (now - noticeTime > TIMEOUT) {
			reset();
			return false;
		}
		if (message.isBlank() || message.matches("[▬]+")) return false;
		boolean saved = HEADER.matcher(message).matches();
		reset();
		return saved;
	}

	void reset() {
		pending = false;
	}
}
