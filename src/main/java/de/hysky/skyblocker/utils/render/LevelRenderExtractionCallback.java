package de.hysky.skyblocker.utils.render;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;

import de.hysky.skyblocker.utils.render.primitive.PrimitiveCollector;

public interface LevelRenderExtractionCallback {
	Event<LevelRenderExtractionCallback> EVENT = EventFactory.create(LevelRenderExtractionCallback.class);

	void onExtract(PrimitiveCollector collector);
}
