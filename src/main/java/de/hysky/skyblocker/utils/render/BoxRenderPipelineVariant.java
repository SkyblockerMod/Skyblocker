package de.hysky.skyblocker.utils.render;

import java.util.List;

import net.minecraft.client.renderer.pipeline.variant.RenderPipelineVariant;
import net.minecraft.client.renderer.pipeline.variant.VariantValuesList;

public record BoxRenderPipelineVariant(String name, boolean instanced) implements RenderPipelineVariant {
	private static final VariantValuesList<BoxRenderPipelineVariant> VALUES = new VariantValuesList<>();
	public static final BoxRenderPipelineVariant INSTANCED = VALUES.add(new BoxRenderPipelineVariant("instanced", true));
	public static final BoxRenderPipelineVariant NORMAL = VALUES.add(new BoxRenderPipelineVariant("normal", false));

	public static List<BoxRenderPipelineVariant> values() {
		return VALUES.values();
	}

	@Override
	public boolean supportsOit() {
		return true;
	}
}
