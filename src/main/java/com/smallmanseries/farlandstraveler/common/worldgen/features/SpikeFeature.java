package com.smallmanseries.farlandstraveler.common.worldgen.features;

import com.mojang.serialization.Codec;
import com.smallmanseries.farlandstraveler.common.worldgen.features.configurations.SpikeConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

/**
 * 尖刺地物
 * <p>
 * 类似冰刺的巨大尖刺，用于冻结沙漠的冰刺
 */
public class SpikeFeature extends Feature<SpikeConfiguration> {

    // 边缘这一圈随机缺角的概率，以免使轮廓过于规整
    private static final float EDGE_GAP_CHANCE = 0.25F;

    public SpikeFeature(Codec<SpikeConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<SpikeConfiguration> context) {
        SpikeConfiguration config = context.config();
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();

        // 从放置点往下找地面
        while (level.isEmptyBlock(origin) && origin.getY() > level.getMinY() + 2) {
            origin = origin.below();
        }
        if (!config.canPlaceOn().test(level, origin)) {
            return false;
        }
        // 从地面往上第一格开始堆冰刺
        origin = origin.above();

        int height = config.height().sample(random);
        int width = Math.max(1, Math.round(height * config.widthFactor())) + random.nextInt(2);
        int placed = 0;

        for (int y = -width; y < height; y++) {
            float scale = y >= 0 ? (1.0F - (float) y / height) * width : width + y;
            int ring = Mth.ceil(scale);

            for (int dx = -ring; dx <= ring; dx++) {
                float offsetX = Mth.abs(dx) - 0.25F;
                for (int dz = -ring; dz <= ring; dz++) {
                    float offsetZ = Mth.abs(dz) - 0.25F;
                    boolean centre = dx == 0 && dz == 0;
                    if (!centre && offsetX * offsetX + offsetZ * offsetZ > scale * scale) {
                        continue;
                    }
                    boolean edge = dx == -ring || dx == ring || dz == -ring || dz == ring;
                    if (edge && random.nextFloat() < EDGE_GAP_CHANCE) {
                        continue;
                    }
                    if (this.placeSpikeBlock(level, random, config, origin.offset(dx, y, dz))) {
                        placed++;
                    }
                }
            }
        }
        return placed > 0;
    }

    /**
     * 放置一格冰刺，只覆盖可替换的方块
     *
     * @param level  世界
     * @param random 随机源
     * @param config 配置
     * @param pos    目标位置
     * @return 是否放置成功
     */
    private boolean placeSpikeBlock(WorldGenLevel level, RandomSource random, SpikeConfiguration config, BlockPos pos) {
        if (!config.canReplace().test(level, pos)) {
            return false;
        }
        this.safeSetBlock(level, pos, config.state().getState(level, random, pos), Feature.isReplaceable(BlockTags.FEATURES_CANNOT_REPLACE));
        return true;
    }
}
