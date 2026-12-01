package com.smallmanseries.farlandstraveler;

import com.mojang.logging.LogUtils;
import com.smallmanseries.farlandstraveler.client.sound.FLTSoundEvents;
import com.smallmanseries.farlandstraveler.common.block.FLTBlocks;
import com.smallmanseries.farlandstraveler.common.effect.FLTMobEffects;
import com.smallmanseries.farlandstraveler.common.entity.FLTEntityTypes;
import com.smallmanseries.farlandstraveler.common.item.FLTItems;
import com.smallmanseries.farlandstraveler.common.misc.FLTAttachments;
import com.smallmanseries.farlandstraveler.common.misc.FLTCreativeTabs;
import com.smallmanseries.farlandstraveler.common.particle.FLTParticleTypes;
import com.smallmanseries.farlandstraveler.common.worldgen.biomesources.FLTBiomeSources;
import com.smallmanseries.farlandstraveler.common.worldgen.densityfunctions.FLTDensityFunctions;
import com.smallmanseries.farlandstraveler.common.worldgen.features.FLTFeatures;
import com.smallmanseries.farlandstraveler.common.worldgen.features.foliageplacers.FLTFoliagePlacers;
import com.smallmanseries.farlandstraveler.common.worldgen.features.placements.FLTPlacementModifiers;
import com.smallmanseries.farlandstraveler.common.worldgen.features.trunkplacers.FLTTrunkPlacers;
import com.smallmanseries.farlandstraveler.common.worldgen.materialrules.FLTMaterialRules;
import com.smallmanseries.farlandstraveler.common.worldgen.structures.FLTStructurePieceType;
import com.smallmanseries.farlandstraveler.common.worldgen.structures.FLTStructures;
import com.smallmanseries.farlandstraveler.common.worldgen.structures.placement.FLTStructurePlacements;
import com.smallmanseries.farlandstraveler.common.worldgen.structures.processor.FLTStructureProcessorTypes;
import com.smallmanseries.farlandstraveler.data.FLTDataGen;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

@Mod(FarLandsTraveler.MODID)
public class FarLandsTraveler {
    public static final String MODID = "farlandstraveler";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FarLandsTraveler(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(FLTDataGen::data);

        FLTBlocks.BLOCKS.register(modEventBus);
        FLTEntityTypes.ENTITY_TYPES.register(modEventBus);
        FLTItems.ITEMS.register(modEventBus);
        FLTCreativeTabs.TABS.register(modEventBus);
        FLTMobEffects.EFFECTS.register(modEventBus);
        FLTParticleTypes.PARTICLE_TYPES.register(modEventBus);
        FLTDensityFunctions.FUNCTIONS.register(modEventBus);
        FLTBiomeSources.BIOME_SOURCES.register(modEventBus);
        FLTAttachments.ATTACHMENT_TYPES.register(modEventBus);
        FLTSoundEvents.SOUNDS.register(modEventBus);
        FLTStructurePlacements.STRUCTURE_PLACEMENTS.register(modEventBus);
        FLTStructures.STRUCTURES.register(modEventBus);
        FLTStructurePieceType.STRUCTURE_PIECES.register(modEventBus);
        FLTStructureProcessorTypes.PROCESSOR_TYPES.register(modEventBus);
        FLTFeatures.FEATURES.register(modEventBus);
        FLTTrunkPlacers.TRUNK_PLACER_TYPES.register(modEventBus);
        FLTFoliagePlacers.FOLIAGE_PLACER_TYPES.register(modEventBus);
        FLTPlacementModifiers.PLACEMENT_MODIFIER_TYPES.register(modEventBus);
        // Todo 26.3及以后的版本，原版自带材料规则功能，本模组的此功能可以删除
        FLTMaterialRules.MATERIAL_RULES.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            DataInjectors.noiseRouterInjector("worldgen/noise_settings/overworld", "noiseRouterInjectorNormal");
            // DataInjectors.noiseRouterInjector("worldgen/noise_settings/amplified", "noiseRouterInjectorAmplified");
            // DataInjectors.noiseRouterInjector("worldgen/noise_settings/large_biomes", "noiseRouterInjectorLargeBiomes");

            DataInjectors.surfaceRuleInjector("worldgen/noise_settings/overworld", "surfaceRuleInjectorNormal");
            // DataInjectors.surfaceRuleInjector("worldgen/noise_settings/amplified", "surfaceRuleInjectorAmplified");
            // DataInjectors.surfaceRuleInjector("worldgen/noise_settings/large_biomes", "surfaceRuleInjectorLargeBiomes");

            // DataInjectors.worldPresetInjector("worldgen/world_preset/normal", "worldPresetInjectorNormal");
            // DataInjectors.worldPresetInjector("worldgen/world_preset/amplified", "worldPresetInjectorAmplified");
            // DataInjectors.worldPresetInjector("worldgen/world_preset/large_biome", "worldPresetInjectorLargeBiome");

            // DataInjectors.dimensionInjector("dimension/overworld", "dimensionInjectorNormal");

            FLTBlocks.registerPots();
            FLTBlocks.registerFlammability();
        });
    }
}
