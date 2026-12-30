package de.hysky.skyblocker.skyblock.slayers.features;

import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.skyblock.chat.filters.SimpleChatFilter;
import de.hysky.skyblocker.utils.chat.ChatFilterResult;

public class SlayerSpawnMessageFilter extends SimpleChatFilter {
	public SlayerSpawnMessageFilter() {
		super("^(?:SLAYER BOSS! The|MINIBOSS! A) .+ spawned!$");
	}

	@Override
	protected ChatFilterResult state() {
		return SkyblockerConfigManager.get().slayers.hideSlayerSpawnMessage;
	}
}
