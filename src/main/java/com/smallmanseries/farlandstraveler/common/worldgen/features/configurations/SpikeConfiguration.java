package com.smallmanseries.farlandstraveler.common.worldgen.features.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

/**
 * 尖刺地物的配置。
 * <p>
 * 一个由下往上逐层收窄、边缘带随机缺角的锥体，类似原版冰刺
 *
 * @param state       尖刺用的方块提供器
 * @param canPlaceOn  底座必须在什么方块上
 * @param canReplace  可以替换掉哪些方块（空气、雪、草之类）
 * @param height      尖刺高度
 * @param widthFactor 底部半径 = 高度 × 该系数 + 随机 0~1，越大越粗壮
 */
public record SpikeConfiguration(
        BlockStateProvider state,
        BlockPredicate canPlaceOn,
        BlockPredicate canReplace,
        IntProvider height,
        float widthFactor
) implements FeatureConfiguration {
    public static final Codec<SpikeConfiguration> CODEC = RecordCodecBuilder.create(
            inst -> inst.group(
                    BlockStateProvider.CODEC.fieldOf("state").forGetter(SpikeConfiguration::state),
                    BlockPredicate.CODEC.fieldOf("can_place_on").forGetter(SpikeConfiguration::canPlaceOn),
                    BlockPredicate.CODEC.fieldOf("can_replace").forGetter(SpikeConfiguration::canReplace),
                    IntProviders.codec(1, 256).fieldOf("height").forGetter(SpikeConfiguration::height),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("width_factor").forGetter(SpikeConfiguration::widthFactor)
            ).apply(inst, SpikeConfiguration::new)
    );
}
