package com.smallmanseries.farlandstraveler.common.block;

import com.smallmanseries.farlandstraveler.data.resources.feature.FLTConfiguredFeatures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.GrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class AncientGrassBlock extends GrassBlock {

    // 骨粉一次尝试种几朵花
    private static final int BONEMEAL_ATTEMPTS = 12;
    // 每朵花允许在原点周围多大范围内散布
    private static final int SPREAD_RADIUS = 2;

    public AncientGrassBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        // 这一次骨粉只长一种花
        Holder<ConfiguredFeature<?, ?>> flower = random.nextBoolean()
                ? level.registryAccess().lookupOrThrow(Registries.CONFIGURED_FEATURE).getOrThrow(FLTConfiguredFeatures.HOLY_LANDS_ROSES)
                : level.registryAccess().lookupOrThrow(Registries.CONFIGURED_FEATURE).getOrThrow(FLTConfiguredFeatures.HOLY_LANDS_DANDELIONS);

        for (int attempt = 0; attempt < BONEMEAL_ATTEMPTS; attempt++) {
            BlockPos target = pos.offset(
                    random.nextInt(SPREAD_RADIUS * 2 + 1) - SPREAD_RADIUS,
                    random.nextInt(3) - 1,
                    random.nextInt(SPREAD_RADIUS * 2 + 1) - SPREAD_RADIUS
            );
            // 只种在远古草方块正上方、而且是空气的位置
            if (!level.getBlockState(target.below()).is(this) || !level.getBlockState(target).isAir()) {
                continue;
            }
            flower.value().place(level, level.getChunkSource().getGenerator(), random, target);
        }
    }
}
