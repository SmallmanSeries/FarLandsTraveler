package com.smallmanseries.farlandstraveler.common.worldgen.features.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Direction;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

/**
 * 晶簇地物的配置。
 * <p>
 * 一簇柱状晶体，中心最高、往外按距离线性变矮、最外圈最矮，柱子的疏密由密度决定；
 * 根部的地形方块会被换成另一种方块（类似原版滴水石簇根部的滴水石块）。
 *
 * @param columnBlock 晶体柱子用的方块提供器
 * @param baseBlock   根部替换地形用的方块提供器
 * @param direction   生长方向，{@link Direction#UP} 朝上、{@link Direction#DOWN} 朝下
 * @param radius      晶簇半径（规模），越大占的地方越宽
 * @param maxHeight   中心柱的最高高度
 * @param minHeight   最外圈柱的最矮高度
 * @param density     密度 0~1：每个位置出现高柱的概率。
 *                    密度低时，高柱之间出现矮柱的概率增加
 * @param baseRadius  根部替换地形的半径
 * @param baseDepth   根部替换地形的深度
 */
public record CrystalClusterConfiguration(
        BlockStateProvider columnBlock,
        BlockStateProvider baseBlock,
        Direction direction,
        IntProvider radius,
        IntProvider maxHeight,
        IntProvider minHeight,
        float density,
        IntProvider baseRadius,
        IntProvider baseDepth
) implements FeatureConfiguration {
    public static final Codec<CrystalClusterConfiguration> CODEC = RecordCodecBuilder.create(
            inst -> inst.group(
                    BlockStateProvider.CODEC.fieldOf("column_block").forGetter(CrystalClusterConfiguration::columnBlock),
                    BlockStateProvider.CODEC.fieldOf("base_block").forGetter(CrystalClusterConfiguration::baseBlock),
                    Direction.CODEC.fieldOf("direction").forGetter(CrystalClusterConfiguration::direction),
                    IntProviders.codec(1, 16).fieldOf("radius").forGetter(CrystalClusterConfiguration::radius),
                    IntProviders.codec(1, 32).fieldOf("max_height").forGetter(CrystalClusterConfiguration::maxHeight),
                    IntProviders.codec(1, 32).fieldOf("min_height").forGetter(CrystalClusterConfiguration::minHeight),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("density").forGetter(CrystalClusterConfiguration::density),
                    IntProviders.codec(0, 16).fieldOf("base_radius").forGetter(CrystalClusterConfiguration::baseRadius),
                    IntProviders.codec(0, 8).fieldOf("base_depth").forGetter(CrystalClusterConfiguration::baseDepth)
            ).apply(inst, CrystalClusterConfiguration::new)
    );
}
