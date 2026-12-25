package de.hysky.skyblocker.skyblock.mythological;

import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;

import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;

/// Caches the y of the grass blocks in a chunk. Byte.MAX_VALUE if no grass block in that column.
public class GrassCache {
	private final Map<ChunkPos, byte[]> cache = new Object2ObjectOpenHashMap<>();

	public void clear() {
		cache.clear();
	}

	public boolean hasPositionCached(BlockPos pos) {
		return cache.containsKey(ChunkPos.containing(pos));
	}

	public boolean hasPositionCached(ChunkPos pos) {
		return cache.containsKey(pos);
	}

	public void calculateCache(ChunkAccess chunk) {
		if (cache.containsKey(chunk.getPos())) return;
		AtomicReference<byte[]> grassHeight = new AtomicReference<>(null);
		chunk.findBlocks(state -> state.is(Blocks.GRASS_BLOCK), (pos, _) -> {
			if (pos.getY() < 50) return;
			if (!chunk.getBlockState(pos.above()).isAir()) return;
			if (grassHeight.get() == null) {
				byte[] bytes = new byte[256];
				Arrays.fill(bytes, Byte.MAX_VALUE);
				grassHeight.set(bytes);
			}
			byte[] bytes = grassHeight.get();
			int x = SectionPos.sectionRelative(pos.getX());
			int z = SectionPos.sectionRelative(pos.getZ());
			bytes[x + z * 16] = (byte) (pos.getY() + Byte.MIN_VALUE);

		});
		byte[] bytes = grassHeight.get();
		cache.put(chunk.getPos(), bytes == null ? new byte[0] : bytes);
	}

	public boolean hasPositionCachedOrTryGet(BlockPos pos, LevelReader reader) {
		if (hasPositionCached(pos)) return true;
		ChunkPos chunkPos = ChunkPos.containing(pos);
		ChunkAccess chunk = reader.getChunk(chunkPos.x(), chunkPos.z(), ChunkStatus.EMPTY, false);
		if (chunk == null) return false;
		calculateCache(chunk);
		return true;
	}

	public byte get(BlockPos pos) {
		ChunkPos chunkPos = ChunkPos.containing(pos);
		byte[] bytes = cache.get(chunkPos);
		if (bytes == null) return Byte.MAX_VALUE;
		if (bytes.length == 0) return Byte.MAX_VALUE;
		int x = SectionPos.sectionRelative(pos.getX());
		int z = SectionPos.sectionRelative(pos.getZ());
		return bytes[x + z * 16];
	}
}
