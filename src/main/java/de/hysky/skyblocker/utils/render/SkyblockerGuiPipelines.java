package de.hysky.skyblocker.utils.render;

import net.minecraft.client.gui.GuiPipeline;

public class SkyblockerGuiPipelines {
	public static final GuiPipeline BLURRED_RECTANGLE = GuiPipeline.of(() -> SkyblockerRenderPipelines.GUI_BLURRED_RECTANGLE);
}
