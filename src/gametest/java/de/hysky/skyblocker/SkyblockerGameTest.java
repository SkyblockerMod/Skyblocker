package de.hysky.skyblocker;

import it.unimi.dsi.fastutil.Pair;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.fabricmc.fabric.api.client.gametest.v1.screenshot.TestScreenshotComparisonOptions;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.presets.WorldPresets;

import de.hysky.skyblocker.debug.SnapshotDebug;
import de.hysky.skyblocker.skyblock.fancybars.FancyStatusBars;

@SuppressWarnings("UnstableApiUsage")
public class SkyblockerGameTest implements FabricClientGameTest {
	@Override
	public void runTest(ClientGameTestContext context) {
		try (TestSingleplayerContext singleplayer = context.worldBuilder().adjustSettings(worldCreator -> {
			worldCreator.setWorldType(new WorldCreationUiState.WorldTypeEntry(worldCreator.getSettings().worldgenLoadContext().lookupOrThrow(Registries.WORLD_PRESET).getOrThrow(WorldPresets.NORMAL)));
			worldCreator.setSeed(String.valueOf(SnapshotDebug.AARON_WORLD_SEED));
		}).create()) {
			// Set up the world
			singleplayer.getServer().runCommand("/fill 180 63 -13 184 67 -17 air");
			singleplayer.getServer().runCommand("/setblock 175 66 -4 minecraft:barrier");
			singleplayer.getServer().runCommand("/tp @a 175 67 -4");

			context.runOnClient(client -> {
				assert client.player != null;
				client.player.setYRot(180);
				client.player.setXRot(20);
			});

			// Save the current fancy status bars config and reset it to default
			var config = context.computeOnClient(_ -> {
				var curConfig = FancyStatusBars.INSTANCE.statusBars.entrySet().stream().map(e -> Pair.of(e.getKey(), e.getValue().toJson())).toList();

				int[] counts = new int[7];
				FancyStatusBars.INSTANCE.statusBars.forEach((type, bar) -> {
					bar.anchor = type.getDefaultAnchor();
					bar.gridY = type.getDefaultGridY();
					bar.gridX = counts[type.getDefaultAnchor().ordinal()]++;
				});
				FancyStatusBars.INSTANCE.placeBarsInPositioner();
				FancyStatusBars.INSTANCE.updatePositions(false);
				return curConfig;
			});

			// Take a screenshot and compare it
			singleplayer.getConnection().waitForChunksRender();
			context.assertScreenshotEquals(TestScreenshotComparisonOptions.of("skyblocker_render").saveWithFileName("skyblocker_render"));

			// Enable OIT then take and compare a screenshot.
			context.runOnClient(client -> client.options.improvedTransparency().set(true));
			context.waitTicks(20);
			singleplayer.getConnection().waitForChunksRender();
			context.assertScreenshotEquals(TestScreenshotComparisonOptions.of("skyblocker_render_oit").saveWithFileName("skyblocker_render_oit"));

			// Restore OIT setting
			context.runOnClient(client -> client.options.improvedTransparency().set(false));

			// Restore the fancy status bars config
			context.runOnClient(_ -> {
				config.forEach(pair -> FancyStatusBars.INSTANCE.statusBars.get(pair.key()).loadFromJson(pair.value()));
				FancyStatusBars.INSTANCE.placeBarsInPositioner();
				FancyStatusBars.INSTANCE.updatePositions(false);
			});
		}
	}
}
