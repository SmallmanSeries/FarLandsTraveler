package com.smallmanseries.farlandstraveler.common.worldgen.features;

import com.smallmanseries.farlandstraveler.FarLandsTraveler;
import com.smallmanseries.farlandstraveler.common.worldgen.features.configurations.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FLTFeatures {
    public static final DeferredRegister<Feature<? extends FeatureConfiguration>> FEATURES = DeferredRegister.create(Registries.FEATURE, FarLandsTraveler.MODID);

    public static final DeferredHolder<Feature<? extends FeatureConfiguration>, Feature<CascadeConfiguration>> CASCADE = FEATURES.register("cascade", () -> new CascadeFeature(CascadeConfiguration.CODEC));
    public static final DeferredHolder<Feature<? extends FeatureConfiguration>, Feature<MegaVineConfiguration>> MEGA_VINE = FEATURES.register("mega_vine", () -> new MegaVineFeature(MegaVineConfiguration.CODEC));
    public static final DeferredHolder<Feature<? extends FeatureConfiguration>, Feature<TransformedConfiguration>> TRANSFORMED = FEATURES.register("transformed", () -> new TransformedFeature(TransformedConfiguration.CODEC));
    public static final DeferredHolder<Feature<? extends FeatureConfiguration>, Feature<StackedTreeConfiguration>> STACKED_TREE = FEATURES.register("stacked_tree", () -> new StackedTreeFeature(StackedTreeConfiguration.CODEC));
    public static final DeferredHolder<Feature<? extends FeatureConfiguration>, Feature<SimpleBlockConfiguration>> FLOATING_PLANT = FEATURES.register("floating_plant", () -> new FloatingPlantFeature(SimpleBlockConfiguration.CODEC));
    public static final DeferredHolder<Feature<? extends FeatureConfiguration>, Feature<SkyIslandConfiguration>> SKY_ISLAND = FEATURES.register("sky_island", () -> new SkyIslandFeature(SkyIslandConfiguration.CODEC));
    public static final DeferredHolder<Feature<? extends FeatureConfiguration>, Feature<SpikeConfiguration>> SPIKE = FEATURES.register("spike", () -> new SpikeFeature(SpikeConfiguration.CODEC));
    public static final DeferredHolder<Feature<? extends FeatureConfiguration>, Feature<CrystalClusterConfiguration>> CRYSTAL_CLUSTER = FEATURES.register("crystal_cluster", () -> new CrystalClusterFeature(CrystalClusterConfiguration.CODEC));
    public static final DeferredHolder<Feature<? extends FeatureConfiguration>, Feature<CascadeConfiguration>> CUBE_TREE = FEATURES.register("cube_tree", () -> new CubeTreeFeature(CascadeConfiguration.CODEC));
    public static final DeferredHolder<Feature<? extends FeatureConfiguration>, Feature<AncientPillarConfiguration>> ANCIENT_PILLAR = FEATURES.register("ancient_pillar", () -> new AncientPillarFeature(AncientPillarConfiguration.CODEC));
    public static final DeferredHolder<Feature<? extends FeatureConfiguration>, Feature<MineshaftFragmentConfiguration>> MINESHAFT_FRAGMENT = FEATURES.register("mineshaft_fragment", () -> new MineshaftFragmentFeature(MineshaftFragmentConfiguration.CODEC));
}
