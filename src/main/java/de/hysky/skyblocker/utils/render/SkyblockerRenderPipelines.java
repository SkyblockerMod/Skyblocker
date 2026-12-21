package de.hysky.skyblocker.utils.render;

import java.util.function.Function;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import org.jspecify.annotations.Nullable;

import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.RenderPipelines.BlockParameters;
import net.minecraft.client.renderer.pipeline.RenderPipelines.DebugPrimitiveParameters;
import net.minecraft.client.renderer.pipeline.RenderPipelines.LinesParameters;
import net.minecraft.client.renderer.pipeline.variant.BlockRenderPipelineVariant;
import net.minecraft.client.renderer.pipeline.variant.DebugPrimitiveRenderPipelineVariant;
import net.minecraft.client.renderer.pipeline.variant.LineRenderPipelineVariant;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.compatibility.IrisCompatibility;

public class SkyblockerRenderPipelines {

	/**
	 * Ensures that pipelines are pre-compiled instead of compiled on demand.
	 */
	@Init
	public static void init() {
		IrisCompatibility.assignPipelines();
	}

	private static RenderPipeline filledBox(BoxParameters params) {
		return RenderPipelines.dynamicPipeline(
				params,
				"skyblocker_filled_box",
				parameters -> {
					RenderPipeline.Builder builder = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
							.withBindGroupLayout(BindGroupLayouts.PROJECTION)
							.withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
							.withFragmentShader("core/position_color")
							.withPrimitiveTopology(PrimitiveTopology.QUADS)
							.withCull(false);

					if (parameters.variant.instanced()) {
						builder.withVertexShader(SkyblockerMod.id("core/filled_box"));
						builder.withBindGroupLayout(SkyblockerBindGroupLayouts.BOX_DATA);
						builder.withVertexBinding(0, DefaultVertexFormat.POSITION);
					} else {
						builder.withVertexShader("core/position_color");
						builder.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR);
					}

					return RenderPipelines.finishDynamicPipeline(
							builder,
							"skyblocker_filled_box_" + parameters.variant.name(),
							true,
							parameters.oitStage(),
							nonOitBuilder -> nonOitBuilder.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false)));
				});
	}

	private static RenderPipeline outlinedBox(BoxParameters params) {
		return RenderPipelines.dynamicPipeline(
				params,
				"skyblocker_outlined_box",
				parameters -> {
					RenderPipeline.Builder builder = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
							.withFragmentShader("core/rendertype_lines")
							.withPrimitiveTopology(PrimitiveTopology.LINES)
							.withCull(false);

					if (parameters.variant.instanced()) {
						builder.withVertexShader(SkyblockerMod.id("core/outlined_box"));
						builder.withBindGroupLayout(SkyblockerBindGroupLayouts.OUTLINED_BOX_DATA);
						builder.withVertexBinding(0, SkyblockerVertexFormats.POSITION_NORMAL);
					} else {
						builder.withVertexShader("core/rendertype_lines");
						builder.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR_NORMAL_LINE_WIDTH);
					}

					return RenderPipelines.finishDynamicPipeline(
							builder,
							"skyblocker_outlined_box_" + parameters.variant.name(),
							true,
							parameters.oitStage(),
							nonOitBuilder -> nonOitBuilder.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false)));
				});
	}

	private static RenderPipeline texture(TextureParameters params) {
		return RenderPipelines.dynamicPipeline(
				params,
				"skyblocker_texture",
				parameters -> {
					RenderPipeline.Builder builder = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
							.withBindGroupLayout(BindGroupLayouts.PROJECTION)
							.withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
							.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
							.withVertexShader("core/position_tex_color")
							.withFragmentShader("core/position_tex_color")
							.withVertexBinding(0, DefaultVertexFormat.POSITION_TEX_COLOR)
							.withPrimitiveTopology(PrimitiveTopology.QUADS)
							.withCull(false);

					return RenderPipelines.finishDynamicPipeline(
							builder,
							"skyblocker_texture",
							true,
							parameters.oitStage(),
							nonOitBuilder -> nonOitBuilder.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT)).withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false)));
				});
	}

	public static final Function<@Nullable OitStage, RenderPipeline> FILLED_BOX_INSTANCED = oitStage -> filledBox(new BoxParameters(BoxRenderPipelineVariant.INSTANCED, oitStage));
	public static final Function<@Nullable OitStage, RenderPipeline> FILLED_BOX_NORMAL = oitStage -> filledBox(new BoxParameters(BoxRenderPipelineVariant.NORMAL, oitStage));
	public static final Function<@Nullable OitStage, RenderPipeline> OUTLINED_BOX_INSTANCED = oitStage -> outlinedBox(new BoxParameters(BoxRenderPipelineVariant.INSTANCED, oitStage));
	public static final Function<@Nullable OitStage, RenderPipeline> OUTLINED_BOX_NORMAL = oitStage -> outlinedBox(new BoxParameters(BoxRenderPipelineVariant.NORMAL, oitStage));
	public static final Function<@Nullable OitStage, RenderPipeline> TEXTURE = oitStage -> texture(new TextureParameters(oitStage));
	public static final Function<@Nullable OitStage, RenderPipeline> LINES = oitStage -> RenderPipelines.lines(new LinesParameters(LineRenderPipelineVariant.TRANSLUCENT_NO_DEPTH_WRITE, oitStage));
	public static final Function<@Nullable OitStage, RenderPipeline> QUADS = oitStage -> RenderPipelines.debugPrimitive(new DebugPrimitiveParameters(DebugPrimitiveRenderPipelineVariant.QUADS, oitStage));
	public static final Function<@Nullable OitStage, RenderPipeline> CYLINDER = oitStage -> RenderPipelines.debugPrimitive(new DebugPrimitiveParameters(new DebugPrimitiveRenderPipelineVariant("triangle_strip", PrimitiveTopology.TRIANGLE_STRIP), oitStage));
	public static final Function<@Nullable OitStage, RenderPipeline> CIRCLE = oitStage -> RenderPipelines.debugPrimitive(new DebugPrimitiveParameters(DebugPrimitiveRenderPipelineVariant.TRIANGLE_FAN, oitStage));
	public static final Function<@Nullable OitStage, RenderPipeline> CIRCLE_LINES = QUADS;
	public static final Function<@Nullable OitStage, RenderPipeline> TRANSLUCENT_BLOCK = oitStage -> RenderPipelines.block(new BlockParameters(BlockRenderPipelineVariant.TRANSLUCENT, oitStage));

	protected static final RenderPipeline GUI_BLURRED_RECTANGLE = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET)
			.withLocation(SkyblockerMod.id("pipeline/blurred_rectangle"))
			.withVertexShader("core/position_color")
			.withFragmentShader(SkyblockerMod.id("core/box_blur"))
			.withBindGroupLayout(BindGroupLayouts.PROJECTION)
			.withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
			.withBindGroupLayout(BindGroupLayouts.SAMPLER0)
			.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
			.withPrimitiveTopology(PrimitiveTopology.QUADS)
			.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
			.build();

	private record BoxParameters(BoxRenderPipelineVariant variant, @Nullable OitStage oitStage) {
	}

	private record TextureParameters(@Nullable OitStage oitStage) {
	}
}
