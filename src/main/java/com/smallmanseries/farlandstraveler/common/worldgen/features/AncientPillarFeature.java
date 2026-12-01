package com.smallmanseries.farlandstraveler.common.worldgen.features;

import com.mojang.serialization.Codec;
import com.smallmanseries.farlandstraveler.common.worldgen.features.configurations.AncientPillarConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class AncientPillarFeature extends Feature<AncientPillarConfiguration> {
    private static final int PILLAR_WIDTH = 2;

    public AncientPillarFeature(Codec<AncientPillarConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<AncientPillarConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        AncientPillarConfiguration config = context.config();

        // 判断是否在地下
        if (origin.getY() >= level.getHeightmapPos(Heightmap.Types.OCEAN_FLOOR_WG, origin).getY()) {
            return false;
        }
        // 2×2 的地基位置都得能站
        for (int dx = 0; dx < PILLAR_WIDTH; dx++) {
            for (int dz = 0; dz < PILLAR_WIDTH; dz++) {
                if (!config.canPlaceOn().test(level, origin.offset(dx, -1, dz)) || !level.getBlockState(origin.offset(dx, 0, dz)).canBeReplaced()) {
                    return false;
                }
            }
        }

        int height = Math.max(1, config.height().sample(random));

        for (int dy = 0; dy < height; dy++) {
            boolean isCap = dy == height - 1;
            boolean isMiddle = dy == height - 2;
            for (int dx = 0; dx < PILLAR_WIDTH; dx++) {
                for (int dz = 0; dz < PILLAR_WIDTH; dz++) {
                    BlockPos pos = origin.offset(dx, dy, dz);
                    if (!level.ensureCanWrite(pos)) {
                        continue;
                    }
                    BlockState state;
                    if (isCap) {
                        state = config.cap().getState(level, random, pos);
                    } else if (isMiddle) {
                        state = random.nextBoolean() ?
                                config.cap().getState(level, random, pos) :
                                config.body().getState(level, random, pos);
                    } else {
                        state = config.body().getState(level, random, pos);
                    }
                    this.safeSetBlock(level, pos, state, Feature.isReplaceable(BlockTags.FEATURES_CANNOT_REPLACE));
                }
            }
        }

        return true;
    }
}
