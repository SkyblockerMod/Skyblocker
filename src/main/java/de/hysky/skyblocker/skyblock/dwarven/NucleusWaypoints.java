package de.hysky.skyblocker.skyblock.dwarven;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.component.FireworkExplosion;
import net.minecraft.world.phys.Vec3;

import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.utils.Utils;
import de.hysky.skyblocker.utils.render.primitive.PrimitiveCollector;

public class NucleusWaypoints {
	private static final Logger LOGGER = LoggerFactory.getLogger(NucleusWaypoints.class);

	private static class Waypoint {
		BlockPos position;
		String name;
		DyeColor color;

		Waypoint(BlockPos position, String name, DyeColor color) {
			this.position = position;
			this.name = name;
			this.color = color;
		}
	}

	private static final List<Waypoint> WAYPOINTS = List.of(
			new Waypoint(new BlockPos(551, 116, 551), "Precursor Remnants", DyeColor.LIGHT_BLUE),
			new Waypoint(new BlockPos(551, 116, 475), "Mithril Deposits", DyeColor.LIME),
			new Waypoint(new BlockPos(475, 116, 551), "Goblin Holdout", DyeColor.ORANGE),
			new Waypoint(new BlockPos(475, 116, 475), "Jungle", DyeColor.PURPLE),
			new Waypoint(new BlockPos(513, 106, 524), "Nucleus", DyeColor.RED)
	);

	public static void extractRendering(PrimitiveCollector collector) {
		try {
			boolean enabled = SkyblockerConfigManager.get().mining.crystalHollows.nucleusWaypoints;
			boolean inCrystalHollows = Utils.isInCrystalHollows();

			if (enabled && inCrystalHollows) {
				for (Waypoint waypoint : WAYPOINTS) {

					int rgb = FireworkExplosion.defaultFireworkTint(waypoint.color);
					TextColor textColor = TextColor.fromRgb(rgb);

					MutableComponent text = Component.literal(waypoint.name).setStyle(Style.EMPTY.withColor(textColor));

					collector.submitText(text, Vec3.atCenterOf(waypoint.position).add(0, 5, 0), 8, true);
				}
			}
		} catch (Exception e) {
			LOGGER.error("[{}] Error occurred while rendering Nucleus waypoints. {}", LOGGER.getName(), e);
		}
	}
}
