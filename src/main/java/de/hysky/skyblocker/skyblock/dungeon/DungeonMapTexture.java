package de.hysky.skyblocker.skyblock.dungeon;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import org.joml.Vector2i;
import org.joml.Vector2ic;
import org.jspecify.annotations.Nullable;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.MapRenderer;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.client.renderer.texture.ExternalTextureProvider;
import net.minecraft.client.renderer.texture.TextureResources;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.CommonColors;
import net.minecraft.util.Util;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.saveddata.maps.MapDecoration;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;

import de.hysky.skyblocker.SkyblockerMod;
import de.hysky.skyblocker.annotations.Init;
import de.hysky.skyblocker.config.SkyblockerConfigManager;
import de.hysky.skyblocker.config.configs.DungeonsConfig;
import de.hysky.skyblocker.events.DungeonEvents;
import de.hysky.skyblocker.mixins.accessors.MapRendererInvoker;
import de.hysky.skyblocker.skyblock.dungeon.secrets.DungeonManager;
import de.hysky.skyblocker.skyblock.dungeon.secrets.DungeonMapUtils;
import de.hysky.skyblocker.skyblock.dungeon.secrets.Room;
import de.hysky.skyblocker.utils.Utils;

public class DungeonMapTexture {
	private static final int MAP_TEXTURE_SIZE = 128;
	private static final Identifier ID = SkyblockerMod.id("dungeon_map_tex");
	private static final MapRenderState MAP_RENDER_STATE = Util.make(new MapRenderState(), state -> state.texture = ID);
	private static final Set<Room.Type> IGNORED_ROOMS_FOR_CHECKMARK_HIDING = Set.of(Room.Type.ENTRANCE, Room.Type.BLOOD, Room.Type.FAIRY, Room.Type.UNKNOWN);
	private static final Vector2ic[] NEIGHBOUR_OFFSETS = new Vector2ic[] {
			new Vector2i(0, 1), new Vector2i(0, -1), new Vector2i(1, 0), new Vector2i(-1, 0)
	};

	private static @Nullable TextureResources dungeonMapTextureResources = null;

	@Init
	public static void init() {
		ClientLifecycleEvents.CLIENT_STARTED.register(DungeonMapTexture::createMapTexture);
		ClientPlayConnectionEvents.JOIN.register((_, _, _) -> clearMapImage());
		DungeonEvents.ROOM_MATCHED.register(_ -> onMapItemDataUpdate(DungeonMap.getMapIdComponent(null), true));
	}

	private static void createMapTexture(Minecraft minecraft) {
		GpuDevice device = RenderSystem.getDevice();
		GpuTexture texture = device.createTexture(() -> "Skyblocker Dungeon Map", GpuTexture.USAGE_COPY_DST | GpuTexture.USAGE_TEXTURE_BINDING, GpuFormat.RGBA8_UNORM, MAP_TEXTURE_SIZE, MAP_TEXTURE_SIZE, 1, 1);
		GpuTextureView textureView = device.createTextureView(texture);
		GpuSampler sampler = RenderSystem.getSamplerCache().getRepeat(FilterMode.NEAREST);

		dungeonMapTextureResources = new TextureResources(texture, textureView, sampler);
		minecraft.getTextureManager().registerProvider(ID, new ExternalTextureProvider(dungeonMapTextureResources));
	}

	public static void onMapItemDataUpdate(MapId mapId, boolean updateMapTexture) {
		if (Utils.isInDungeons() && !DungeonManager.isInBoss() && mapId.equals(DungeonMap.getMapIdComponent(null))) {
			MapItemSavedData state = MapItem.getSavedData(mapId, Minecraft.getInstance().level);

			// Only update the map texture when it changes (Hypixel only updates the texture when absolutely needed)
			if (updateMapTexture) {
				updateMapImage(state);
			}

			updateMapDecorations(state);
		}
	}

	/**
	 * Copies the vanilla map image.
	 */
	private static void updateMapImage(MapItemSavedData mapData) {
		if (dungeonMapTextureResources == null) {
			return;
		}

		try (NativeImage pixels = new NativeImage(MAP_TEXTURE_SIZE, MAP_TEXTURE_SIZE, false)) {
			for (int y = 0; y < MAP_TEXTURE_SIZE; y++) {
				for (int x = 0; x < MAP_TEXTURE_SIZE; x++) {
					int i = x + y * MAP_TEXTURE_SIZE;

					pixels.setPixel(x, y, MapColor.getColorFromPackedId(mapData.colors[i]));
				}
			}

			hideCheckmarks(mapData, pixels);
			pixels.writeToGpuTexture(RenderSystem.getDevice().createCommandEncoder(), dungeonMapTextureResources.texture());
		}
	}

	private static void updateMapDecorations(MapItemSavedData mapData) {
		MapRenderer mapRenderer = Minecraft.getInstance().getMapRenderer();

		// In the future with the thread split the map render state probably shouldn't be reused
		MAP_RENDER_STATE.decorations.clear();

		for (MapDecoration decoration : mapData.getDecorations()) {
			MAP_RENDER_STATE.decorations.add(((MapRendererInvoker) mapRenderer).invokeExtractDecorationRenderState(decoration));
		}
	}

	/**
	 * Removes checkmark icons from known rooms
	 */
	private static void hideCheckmarks(MapItemSavedData mapData, NativeImage pixels) {
		DungeonsConfig.DungeonMap mapConfig = SkyblockerConfigManager.get().dungeons.dungeonMap;

		// Dependent on room labels since removing checkmarks and having no indicator as to a room's completeness is very wrong
		if (!mapConfig.showRoomLabels || !mapConfig.hideCheckmarks) return;

		// Only hide checkmarks from known rooms since we have coloured labels for them
		DungeonManager.getRoomsStream()
				.filter(Room::isMatched)
				.filter(room -> !IGNORED_ROOMS_FOR_CHECKMARK_HIDING.contains(room.getType()))
				.forEach(room -> {
					DungeonManager.getRoomCheckmarkColour(mapData, room, checkmarkPixel -> {
						Set<Vector2ic> checkmarkPixels = new HashSet<>();
						Set<Vector2ic> visited = new HashSet<>();
						Queue<Vector2ic> queue = new ArrayDeque<>();
						queue.add(checkmarkPixel);

						// Flood fill using Breadth-First Searching to find checkmark pixels
						while (!queue.isEmpty()) {
							Vector2ic current = queue.remove();
							checkmarkPixels.add(current);

							for (Vector2ic offset : NEIGHBOUR_OFFSETS) {
								Vector2ic neighbour = new Vector2i(current).add(offset);

								if (visited.contains(neighbour) || queue.contains(neighbour)) {
									continue;
								} else if (neighbour.x() >= 0 && neighbour.x() < MAP_TEXTURE_SIZE && neighbour.y() >= 0 && neighbour.y() < MAP_TEXTURE_SIZE && DungeonManager.matchesCheckmarkColour(DungeonMapUtils.getColor(mapData, neighbour))) {
									visited.add(neighbour);
									queue.add(neighbour);
								}
							}
						}

						setPixels(pixels, checkmarkPixels, MapColor.getColorFromPackedId(room.getType().color));
					});
				});
	}

	private static void setPixels(NativeImage pixels, Set<Vector2ic> checkmarkPixels, int colour) {
		for (Vector2ic pixel : checkmarkPixels) {
			pixels.setPixel(pixel.x(), pixel.y(), colour);
		}
	}

	/**
	 * Clears the map image by making all of its pixels transparent. Triggered when the player swaps worlds.
	 */
	private static void clearMapImage() {
		if (dungeonMapTextureResources == null) {
			return;
		}

		try (NativeImage pixels = new NativeImage(MAP_TEXTURE_SIZE, MAP_TEXTURE_SIZE, false)) {
			for (int y = 0; y < MAP_TEXTURE_SIZE; y++) {
				for (int x = 0; x < MAP_TEXTURE_SIZE; x++) {
					// Make pixels transparent
					pixels.setPixel(x, y, ARGB.transparent(CommonColors.BLACK));
				}
			}

			pixels.writeToGpuTexture(RenderSystem.getDevice().createCommandEncoder(), dungeonMapTextureResources.texture());
		}
	}

	protected static void blitMap(GuiGraphicsExtractor graphics) {
		graphics.map(MAP_RENDER_STATE);
	}

	public static void close() {
		if (dungeonMapTextureResources != null) {
			Minecraft.getInstance().getTextureManager().release(ID);
			dungeonMapTextureResources.close();
		}
	}
}
