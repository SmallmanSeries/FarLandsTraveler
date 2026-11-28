package com.smallmanseries.farlandstraveler.common.worldgen.features.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

/**
 * 远古石柱的配置。
 *
 * @param cap        最顶层的方块（远古苔藓块）
 * @param body       其余层用的方块（远古石头）
 * @param canPlaceOn 测试下方的方块
 * @param height     柱子总高度
 */
public record AncientPillarConfiguration(
        BlockStateProvider cap,
        BlockStateProvider body,
        BlockPredicate canPlaceOn,
        IntProvider height
) implements FeatureConfiguration {
    public static final Codec<AncientPillarConfiguration> CODEC = RecordCodecBuilder.create(
            inst -> inst.group(
                    BlockStateProvider.CODEC.fieldOf("cap").forGetter(AncientPillarConfiguration::cap),
                    BlockStateProvider.CODEC.fieldOf("body").forGetter(AncientPillarConfiguration::body),
                    BlockPredicate.CODEC.fieldOf("can_place_on").forGetter(AncientPillarConfiguration::canPlaceOn),
                    IntProviders.codec(1, 16).fieldOf("height").forGetter(AncientPillarConfiguration::height)
            ).apply(inst, AncientPillarConfiguration::new)
    );
}
