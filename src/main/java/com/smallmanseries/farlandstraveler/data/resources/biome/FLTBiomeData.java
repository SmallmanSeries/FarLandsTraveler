package com.smallmanseries.farlandstraveler.data.resources.biome;

import com.smallmanseries.farlandstraveler.common.worldgen.FLTBiomes;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

public class FLTBiomeData {
    public static void bootstrap(BootstrapContext<Biome> context) {
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        HolderGetter<ConfiguredWorldCarver<?>> carvers = context.lookup(Registries.CONFIGURED_CARVER);

        context.register(FLTBiomes.OOTS_LABORATORY, FarLandsBiomes.ootsLaboratory(placedFeatures, carvers));

        context.register(FLTBiomes.FAR_LANDS_EDGE, FarLandsBiomes.farLandsEdge(placedFeatures, carvers));
        context.register(FLTBiomes.WALL_OF_BLOOM, FarLandsBiomes.wallOfBloom(placedFeatures, carvers));
        context.register(FLTBiomes.WALL_OF_GREEN, FarLandsBiomes.wallOfGreen(placedFeatures, carvers));
        context.register(FLTBiomes.WALL_OF_ICE, FarLandsBiomes.wallOfIce(placedFeatures, carvers));
        context.register(FLTBiomes.WALL_OF_SAND, FarLandsBiomes.wallOfSand(placedFeatures, carvers));
        context.register(FLTBiomes.WALL_OF_SUNSET, FarLandsBiomes.wallOfSunset(placedFeatures, carvers));

        context.register(FLTBiomes.FAR_LANDS, FarLandsBiomes.farLands(placedFeatures, carvers));
        context.register(FLTBiomes.WOOD_LANDS, FarLandsBiomes.woodLands(placedFeatures, carvers, false, false));
        context.register(FLTBiomes.FLOATING_PLAINS, FarLandsBiomes.floatingPlains(placedFeatures, carvers, false));
        context.register(FLTBiomes.STARLIT_PLAINS, FarLandsBiomes.floatingPlains(placedFeatures, carvers, true));
        context.register(FLTBiomes.LEAFLESS_FOREST, FarLandsBiomes.leaflessForest(placedFeatures, carvers));
        context.register(FLTBiomes.SKY_REACHING_FOREST, FarLandsBiomes.skyReachingForest(placedFeatures, carvers));
        context.register(FLTBiomes.FLOWER_LANDS, FarLandsBiomes.flowerLands(placedFeatures, carvers));
        context.register(FLTBiomes.ICE_DESERT, FarLandsBiomes.iceDesert(placedFeatures, carvers, false));
        context.register(FLTBiomes.FREEZING_DESERT, FarLandsBiomes.iceDesert(placedFeatures, carvers, true));
        context.register(FLTBiomes.HOLY_LANDS, FarLandsBiomes.holyLands(placedFeatures, carvers));
        context.register(FLTBiomes.CRIMSON_STONE_FOREST, FarLandsBiomes.crimsonStoneForest(placedFeatures, carvers));
        context.register(FLTBiomes.CUBE_WELLS, FarLandsBiomes.cubeWells(placedFeatures, carvers));
        context.register(FLTBiomes.MINERS_WELLS, FarLandsBiomes.minersWells(placedFeatures, carvers));

        context.register(FLTBiomes.FRINGE_LANDS, FarLandsBiomes.fringeLands(placedFeatures, carvers));
    }
}
