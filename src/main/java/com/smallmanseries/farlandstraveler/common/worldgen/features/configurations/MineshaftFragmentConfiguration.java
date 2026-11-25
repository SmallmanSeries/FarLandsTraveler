package com.smallmanseries.farlandstraveler.common.worldgen.features.configurations;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.IntProviders;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

/**
 * 废弃矿道片段的配置。
 * <p>
 * 生成一个模仿原版的废弃矿道的片段。用于矿工之井。
 *
 * @param planks          木桥桥面与横梁用的方块
 * @param fence           木架两侧立柱用的方块（原版为木栅栏）
 * @param length          从岩壁往外伸出的长度（格）
 * @param embedDepth      往岩壁里嵌入的长度（格）
 * @param wallSearch      从生成点扫描墙壁的最远距离，找不到就放弃这次生成
 * @param railChance      每格铺设铁轨的概率
 * @param supportInterval 每隔多少格立一个木架
 */
public record MineshaftFragmentConfiguration(
        BlockStateProvider planks,
        BlockStateProvider fence,
        IntProvider length,
        IntProvider embedDepth,
        int wallSearch,
        float railChance,
        int supportInterval
) implements FeatureConfiguration {
    public static final Codec<MineshaftFragmentConfiguration> CODEC = RecordCodecBuilder.create(
            inst -> inst.group(
                    BlockStateProvider.CODEC.fieldOf("planks").forGetter(MineshaftFragmentConfiguration::planks),
                    BlockStateProvider.CODEC.fieldOf("fence").forGetter(MineshaftFragmentConfiguration::fence),
                    IntProviders.codec(1, 48).fieldOf("length").forGetter(MineshaftFragmentConfiguration::length),
                    IntProviders.codec(0, 16).fieldOf("embed_depth").forGetter(MineshaftFragmentConfiguration::embedDepth),
                    Codec.intRange(1, 32).fieldOf("wall_search").forGetter(MineshaftFragmentConfiguration::wallSearch),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("rail_chance").forGetter(MineshaftFragmentConfiguration::railChance),
                    Codec.intRange(1, 16).fieldOf("support_interval").forGetter(MineshaftFragmentConfiguration::supportInterval)
            ).apply(inst, MineshaftFragmentConfiguration::new)
    );
}
