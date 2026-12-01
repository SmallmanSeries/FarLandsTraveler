package com.smallmanseries.farlandstraveler.data.resources.structure;

import com.smallmanseries.farlandstraveler.FarLandsTraveler;
import com.smallmanseries.farlandstraveler.common.misc.FLTTags;
import com.smallmanseries.farlandstraveler.common.worldgen.FLTBiomes;
import com.smallmanseries.farlandstraveler.common.worldgen.structures.OOTSLaboratoryStructure;
import com.smallmanseries.farlandstraveler.common.worldgen.structures.abandonedvillage.AbandonedVillagePreset;
import com.smallmanseries.farlandstraveler.common.worldgen.structures.abandonedvillage.AbandonedVillageStructure;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.heightproviders.BiasedToBottomHeight;
import net.minecraft.world.level.levelgen.heightproviders.ConstantHeight;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.TerrainAdjustment;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;

import java.util.List;
import java.util.Optional;

public class FLTStructureData {

    // 探境者基地
    public static final ResourceKey<Structure> EB_INDEV_COBBLESTONE = createKey("explorer_base/indev_cobblestone");
    public static final ResourceKey<Structure> EB_INDEV_WOOD = createKey("explorer_base/indev_wood");

    // 岩石之令实验室部件
    public static final ResourceKey<Structure> OOTSLAB_EXTERIOR = createKey("oots_laboratory/exterior");
    public static final ResourceKey<Structure> OOTSLAB_GATE = createKey("oots_laboratory/gate");
    public static final ResourceKey<Structure> OOTSLAB_MAZE = createKey("oots_laboratory/maze");
    public static final ResourceKey<Structure> OOTSLAB_COTTAGE = createKey("oots_laboratory/cottage");
    public static final ResourceKey<Structure> OOTSLAB_BASEMENT = createKey("oots_laboratory/basement");

    // 废弃村庄
    public static final ResourceKey<Structure> AV_NORMAL = createKey("abandoned_village/normal");

    // 飞屋
    public static final ResourceKey<Structure> FLYING_HOUSE = createKey("flying_house");

    // herobrine遗迹：小型金字塔与矿道（暂用探境者基地的木屋和圆石屋模板占位）
    public static final ResourceKey<Structure> HEROBRINE_PYRAMID = createKey("ruins/herobrine_pyramid");
    public static final ResourceKey<Structure> HEROBRINE_TUNNEL = createKey("ruins/herobrine_tunnel");

    // 红砖金字塔
    public static final ResourceKey<Structure> BRICK_PYRAMID = createKey("brick_pyramid");

    // 下界塔：绯红石林里的远古遗迹，固定生成在世界底部往上 5 格
    public static final ResourceKey<Structure> NETHER_TOWER = createKey("nether_tower");

    private static ResourceKey<Structure> createKey(String name) {
        return ResourceKey.create(Registries.STRUCTURE, Identifier.fromNamespaceAndPath(FarLandsTraveler.MODID, name));
    }

    public static void bootstrap(BootstrapContext<Structure> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<StructureTemplatePool> templates = context.lookup(Registries.TEMPLATE_POOL);

        context.register(
                EB_INDEV_COBBLESTONE,
                new JigsawStructure(
                        new Structure.StructureSettings.Builder(biomes.getOrThrow(FLTTags.Biomes.HAS_STRUCTURE_EB_INDEV_COBBLESTONE))
                                .generationStep(GenerationStep.Decoration.UNDERGROUND_STRUCTURES)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        templates.getOrThrow(ExplorerBasePools.INDEV_COBBLESTONE),
                        Optional.of(Identifier.fromNamespaceAndPath(FarLandsTraveler.MODID, "base_anchor")),
                        1,
                        BiasedToBottomHeight.of(VerticalAnchor.absolute(64), VerticalAnchor.absolute(192), 1),
                        true,
                        Optional.empty(),
                        new JigsawStructure.MaxDistance(6),
                        List.of(),
                        JigsawStructure.DEFAULT_DIMENSION_PADDING,
                        JigsawStructure.DEFAULT_LIQUID_SETTINGS
                )
        );

        context.register(
                EB_INDEV_WOOD,
                new JigsawStructure(
                        new Structure.StructureSettings.Builder(biomes.getOrThrow(FLTTags.Biomes.HAS_STRUCTURE_EB_INDEV_WOOD))
                                .generationStep(GenerationStep.Decoration.SURFACE_STRUCTURES)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        templates.getOrThrow(ExplorerBasePools.INDEV_WOOD),
                        Optional.of(Identifier.fromNamespaceAndPath(FarLandsTraveler.MODID, "base_anchor")),
                        1,
                        ConstantHeight.of(VerticalAnchor.absolute(0)),
                        true,
                        Optional.of(Heightmap.Types.WORLD_SURFACE_WG),
                        new JigsawStructure.MaxDistance(6),
                        List.of(),
                        JigsawStructure.DEFAULT_DIMENSION_PADDING,
                        JigsawStructure.DEFAULT_LIQUID_SETTINGS
                )
        );

        context.register(
                OOTSLAB_EXTERIOR,
                new OOTSLaboratoryStructure(
                        new Structure.StructureSettings.Builder(HolderSet.direct(biomes.getOrThrow(FLTBiomes.OOTS_LABORATORY)))
                                .generationStep(GenerationStep.Decoration.VEGETAL_DECORATION)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        new BlockPos(-12550829, 62, -12550788),
                        "exterior"
                )
        );

        context.register(
                OOTSLAB_GATE,
                new OOTSLaboratoryStructure(
                        new Structure.StructureSettings.Builder(HolderSet.direct(biomes.getOrThrow(FLTBiomes.OOTS_LABORATORY)))
                                .generationStep(GenerationStep.Decoration.VEGETAL_DECORATION)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        new BlockPos(-12550838, 62, -12550788),
                        "gate"
                )
        );

        context.register(
                OOTSLAB_MAZE,
                new OOTSLaboratoryStructure(
                        new Structure.StructureSettings.Builder(HolderSet.direct(biomes.getOrThrow(FLTBiomes.OOTS_LABORATORY)))
                                .generationStep(GenerationStep.Decoration.VEGETAL_DECORATION)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        new BlockPos(-12550974, 51, -12550764),
                        "maze"
                )
        );

        context.register(
                OOTSLAB_COTTAGE,
                new OOTSLaboratoryStructure(
                        new Structure.StructureSettings.Builder(HolderSet.direct(biomes.getOrThrow(FLTBiomes.OOTS_LABORATORY)))
                                .generationStep(GenerationStep.Decoration.VEGETAL_DECORATION)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        new BlockPos(-12551187, 43, -12550664),
                        "cottage"
                )
        );

        context.register(
                OOTSLAB_BASEMENT,
                new OOTSLaboratoryStructure(
                        new Structure.StructureSettings.Builder(HolderSet.direct(biomes.getOrThrow(FLTBiomes.OOTS_LABORATORY)))
                                .generationStep(GenerationStep.Decoration.VEGETAL_DECORATION)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        new BlockPos(-12551320, 33, -12550737),
                        "basement"
                )
        );

        context.register(
                AV_NORMAL,
                new AbandonedVillageStructure(
                        new Structure.StructureSettings.Builder(biomes.getOrThrow(FLTTags.Biomes.HAS_STRUCTURE_AV_NORMAL))
                                .generationStep(GenerationStep.Decoration.SURFACE_STRUCTURES)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        6,
                        AbandonedVillagePreset.createDefault()
                )
        );

        context.register(
                FLYING_HOUSE,
                new JigsawStructure(
                        new Structure.StructureSettings.Builder(biomes.getOrThrow(FLTTags.Biomes.HAS_STRUCTURE_FLYING_HOUSE))
                                .generationStep(GenerationStep.Decoration.TOP_LAYER_MODIFICATION)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        templates.getOrThrow(FlyingHousePools.FLYING_HOUSE),
                        Optional.empty(),
                        1,
                        ConstantHeight.of(VerticalAnchor.belowTop(18)),
                        true,
                        Optional.empty(),
                        new JigsawStructure.MaxDistance(6),
                        List.of(),
                        JigsawStructure.DEFAULT_DIMENSION_PADDING,
                        JigsawStructure.DEFAULT_LIQUID_SETTINGS
                )
        );

        // herobrine的建筑
        context.register(
                HEROBRINE_PYRAMID,
                new JigsawStructure(
                        new Structure.StructureSettings.Builder(biomes.getOrThrow(FLTTags.Biomes.HAS_STRUCTURE_HEROBRINE_CONSTRUCTIONS))
                                .generationStep(GenerationStep.Decoration.SURFACE_STRUCTURES)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        templates.getOrThrow(HerobrineConstructionPools.PYRAMID),
                        Optional.empty(),
                        1,
                        ConstantHeight.of(VerticalAnchor.absolute(1)),
                        true,
                        Optional.of(Heightmap.Types.WORLD_SURFACE_WG),
                        new JigsawStructure.MaxDistance(6),
                        List.of(),
                        JigsawStructure.DEFAULT_DIMENSION_PADDING,
                        JigsawStructure.DEFAULT_LIQUID_SETTINGS
                )
        );
        context.register(
                HEROBRINE_TUNNEL,
                new JigsawStructure(
                        new Structure.StructureSettings.Builder(biomes.getOrThrow(FLTTags.Biomes.HAS_STRUCTURE_HEROBRINE_CONSTRUCTIONS))
                                .generationStep(GenerationStep.Decoration.SURFACE_STRUCTURES)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        templates.getOrThrow(HerobrineConstructionPools.TUNNEL_START),
                        Optional.of(Identifier.fromNamespaceAndPath(FarLandsTraveler.MODID, "herobrine_constructions/tunnel_start")),
                        6,
                        ConstantHeight.of(VerticalAnchor.absolute(-4)),
                        true,
                        Optional.of(Heightmap.Types.WORLD_SURFACE_WG),
                        new JigsawStructure.MaxDistance(100),
                        List.of(),
                        JigsawStructure.DEFAULT_DIMENSION_PADDING,
                        JigsawStructure.DEFAULT_LIQUID_SETTINGS
                )
        );

        // 红砖金字塔。目前只有个壳子，房间后续补充
        context.register(
                BRICK_PYRAMID,
                new JigsawStructure(
                        new Structure.StructureSettings.Builder(biomes.getOrThrow(FLTTags.Biomes.HAS_STRUCTURE_BRICK_PYRAMID))
                                .generationStep(GenerationStep.Decoration.SURFACE_STRUCTURES)
                                .terrainAdapation(TerrainAdjustment.BEARD_THIN)
                                .build(),
                        templates.getOrThrow(BrickPyramidPools.PYRAMID),
                        Optional.of(Identifier.fromNamespaceAndPath(FarLandsTraveler.MODID, "brick_pyramid_anchor")),
                        1,
                        ConstantHeight.of(VerticalAnchor.absolute(256)), // todo 关联世界高度
                        true,
                        Optional.empty(),
                        new JigsawStructure.MaxDistance(6),
                        List.of(),
                        JigsawStructure.DEFAULT_DIMENSION_PADDING,
                        JigsawStructure.DEFAULT_LIQUID_SETTINGS
                )
        );

        // 下界塔
        // 单块模板（17x34x17），没有拼接口，也不需要投影到地表高度：
        // 起点高度用 above_bottom(5)，即“世界底部往上 5 格”，换过世界高度也能跟着贴底。
        context.register(
                NETHER_TOWER,
                new JigsawStructure(
                        new Structure.StructureSettings.Builder(biomes.getOrThrow(FLTTags.Biomes.HAS_STRUCTURE_NETHER_TOWER))
                                .generationStep(GenerationStep.Decoration.UNDERGROUND_STRUCTURES)
                                .terrainAdapation(TerrainAdjustment.NONE)
                                .build(),
                        templates.getOrThrow(NetherTowerPools.NETHER_TOWER),
                        Optional.empty(),
                        1,
                        ConstantHeight.of(VerticalAnchor.aboveBottom(5)),
                        true,
                        Optional.empty(),
                        new JigsawStructure.MaxDistance(6),
                        List.of(),
                        JigsawStructure.DEFAULT_DIMENSION_PADDING,
                        JigsawStructure.DEFAULT_LIQUID_SETTINGS
                )
        );
    }
}
