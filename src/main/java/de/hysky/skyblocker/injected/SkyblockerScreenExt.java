package de.hysky.skyblocker.injected;

import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.Updatable;

// The class name contains "Ext" in order to not conflict with the other SkyblockerScreen class
public interface SkyblockerScreenExt {
	/// Adds a widget to the screen as a {@link Renderable} and {@link Updatable} only.
	default <T extends Renderable> T skyblocker$addRenderableOnly(T widget) {
		throw new UnsupportedOperationException("Implemented via Mixin");
	}
}
