package com.smallmanseries.farlandstraveler.common.worldgen.features.placements;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.PlacementModifierType;

import java.util.stream.Stream;

/**
 * 黑曜石墙专属放置器，用于节省{@link EveryColumnPlacement}产生的检测开销
 */
public class ObsidianWallPlacement extends PlacementModifier {

    public static final MapCodec<ObsidianWallPlacement> CODEC = RecordCodecBuilder.mapCodec(
            inst -> inst.group(
                    Heightmap.Types.CODEC.fieldOf("heightmap").forGetter(ObsidianWallPlacement::heightmap)
            ).apply(inst, ObsidianWallPlacement::new)
    );

    private final Heightmap.Types heightmap;

    public ObsidianWallPlacement(Heightmap.Types heightmap) {
        this.heightmap = heightmap;
    }

    public static ObsidianWallPlacement of(Heightmap.Types heightmap) {
        return new ObsidianWallPlacement(heightmap);
    }

    public Heightmap.Types heightmap() {
        return this.heightmap;
    }

    @Override
    public Stream<BlockPos> getPositions(PlacementContext context, RandomSource random, BlockPos origin) {
        ChunkPos chunkPos = ChunkPos.containing(origin);
        if (chunkPos.x() != 0 && chunkPos.z() != 0) {
            return Stream.empty();
        }

        int minX = Math.floorDiv(origin.getX(), 16) * 16;
        int minZ = Math.floorDiv(origin.getZ(), 16) * 16;
        int minY = context.getMinY();
        Stream.Builder<BlockPos> positions = Stream.builder();

        if (chunkPos.x() == 0) {
            for (int i = 0; i < 16; i++) {
                int z = minZ + i;
                int height = context.getHeight(this.heightmap, minX, z);
                if (height > minY) {
                    positions.add(new BlockPos(minX, height - 1, z));
                }
            }
        }
        if (chunkPos.z() == 0) {
            for (int i = 0; i < 16; i++) {
                int x = minX + i;
                int height = context.getHeight(this.heightmap, x, minZ);
                if (height > minY) {
                    positions.add(new BlockPos(x, height - 1, minZ));
                }
            }
        }

        return positions.build();
    }

    @Override
    public PlacementModifierType<?> type() {
        return FLTPlacementModifiers.OBSIDIAN_WALL.get();
    }
}
