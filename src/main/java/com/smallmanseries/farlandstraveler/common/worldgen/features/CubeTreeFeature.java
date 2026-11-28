package com.smallmanseries.farlandstraveler.common.worldgen.features;

import com.mojang.serialization.Codec;
import com.smallmanseries.farlandstraveler.common.worldgen.features.configurations.CascadeConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class CubeTreeFeature extends Feature<CascadeConfiguration> {

    public CubeTreeFeature(Codec<CascadeConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<CascadeConfiguration> context) {
        BlockPos origin = context.origin();
        RandomSource random = context.random();
        WorldGenLevel level = context.level();
        CascadeConfiguration config = context.config();

        // 检查本格是不是没有流体
        if (!level.getFluidState(origin).isEmpty()) {
            return false;
        }

        // 检查下方的方块
        boolean flag = true;
        check:
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (config.canPlaceOn().test(level, origin.offset(i, -1, j))) {
                    flag = false;
                    break check;
                }
            }
        }
        if (flag) {
            return false;
        }

        // 边长 3~5（radius 是浮点区间，四舍五入到整数边长）；树干高度与边长一致
        int size = Math.max(1, Math.round(config.radius().sample(random)));

        // 1) 先铺树叶立方体
        // 放置
        for (int i = -size; i <= size; i++) {
            for (int j = -size; j <= size; j++) {
                for (int k = size; k >= 0; k--) {
                    this.safeSetBlock(level, origin.offset(new BlockPos(i, k, j)), config.cascadeBlock(), BlockBehaviour.BlockStateBase::canBeReplaced);
                }
            }
        }

        this.setBlock(level, origin, config.rootBlock());
        return true;
    }
}
