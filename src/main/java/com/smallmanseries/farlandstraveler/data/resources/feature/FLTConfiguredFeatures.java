package com.smallmanseries.farlandstraveler.data.resources.feature;

import com.google.common.collect.ImmutableList;
import com.smallmanseries.farlandstraveler.FarLandsTraveler;
import com.smallmanseries.farlandstraveler.common.block.FLTBlocks;
import com.smallmanseries.farlandstraveler.common.worldgen.features.FLTFeatures;
import com.smallmanseries.farlandstraveler.common.worldgen.features.configurations.*;
import com.smallmanseries.farlandstraveler.common.worldgen.features.configurations.SpikeConfiguration;
import com.smallmanseries.farlandstraveler.common.worldgen.features.foliageplacers.AtlasFoliagePlacer;
import com.smallmanseries.farlandstraveler.common.worldgen.features.trunkplacers.AtlasTrunkPlacer;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.features.VegetationFeatures;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.TreePlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeafLitterBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.featuresize.FeatureSize;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.*;
import net.minecraft.world.level.levelgen.feature.stateproviders.*;
import net.minecraft.world.level.levelgen.feature.treedecorators.*;
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.minecraft.world.level.levelgen.synth.NormalNoise;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public class FLTConfiguredFeatures {

    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWER_FAR_LANDS_PLAINS = createKey("flower_far_lands_plains");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BOLDER_TREE = createKey("bolder_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_BOLDER_TREE = createKey("fancy_bolder_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OPAL_TREE = createKey("opal_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_TREE = createKey("ancient_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RARE_INVERTED_TREES = createKey("rare_inverted_trees");

    // 边境之地边缘装饰
    public static final ResourceKey<ConfiguredFeature<?, ?>> WALL_OF_BLOOM_BUSH = createKey("wall_of_bloom_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WALL_OF_BLOOM_CHERRY_CASCADE = createKey("wall_of_bloom_cherry_cascade");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WALL_OF_GREEN_BUSH = createKey("wall_of_green_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WALL_OF_GREEN_MEGA_VINE = createKey("wall_of_green_mega_vine");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WALL_OF_GREEN_MOSS = createKey("wall_of_green_moss");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WALL_OF_GREEN_TREES = createKey("wall_of_green_trees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WALL_OF_ICE_ICICLE = createKey("wall_of_ice_icicle");

    // 边境森林
    public static final ResourceKey<ConfiguredFeature<?, ?>> WOOD_LANDS_FLOWERS = createKey("wood_lands_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WOOD_LANDS_TALL_BOLDER = createKey("wood_lands_tall_bolder");
    public static final ResourceKey<ConfiguredFeature<?, ?>> IMAGINARBOR = createKey("imaginarbor");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VOIDVIOLET = createKey("voidviolet");
    public static final ResourceKey<ConfiguredFeature<?, ?>> VOIDVIOLET_LEAF_LITTER = createKey("voidviolet_leaf_litter");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WOOD_LANDS_INVERTED_BOLDER = createKey("wood_lands_inverted_bolder");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WOOD_LANDS_TALL_INVERTED_BOLDER = createKey("wood_lands_tall_inverted_bolder");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WOOD_LANDS_TREE_ON_TREE = createKey("wood_lands_tree_on_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WOOD_LANDS_TREES = createKey("wood_lands_trees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WOOD_LANDS_NORMAL_TREES = createKey("wood_lands_normal_trees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_BOLDER_TREE = createKey("fallen_bolder_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_OPAL_TREE = createKey("fallen_opal_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BOLDER_TREE_BEES_LEAF_LITTER = createKey("bolder_tree_bees_leaf_litter");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OPAL_TREE_BEES_LEAF_LITTER = createKey("opal_tree_bees_leaf_litter");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_BOLDER_TREE_BEES_LEAF_LITTER = createKey("fancy_bolder_tree_bees_leaf_litter");

    // 飘浮草原 / 繁星草原
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOATING_PLAINS_GRASS = createKey("floating_plains_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOATING_PLAINS_TALL_GRASS = createKey("floating_plains_tall_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOATING_PLAINS_FLOWERS = createKey("floating_plains_flowers");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOATING_PLAINS_FIREFLY_BUSH = createKey("floating_plains_firefly_bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> STARLIT_PLAINS_GLOWSTONE = createKey("starlit_plains_glowstone");

    // 无叶树林
    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAFLESS_BOLDER_TREE = createKey("leafless_bolder_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAFLESS_FANCY_BOLDER_TREE = createKey("leafless_fancy_bolder_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAFLESS_OPAL_TREE = createKey("leafless_opal_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAFLESS_FOREST_TREES = createKey("leafless_forest_trees");

    // 擎天森林
    public static final ResourceKey<ConfiguredFeature<?, ?>> ATLAS_TREE = createKey("atlas_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BARE_ATLAS_TREE = createKey("bare_atlas_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL_ATLAS_TREE = createKey("small_atlas_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKY_ISLAND_LAWN = createKey("sky_island_lawn");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKY_ISLAND_POND = createKey("sky_island_pond");
    public static final ResourceKey<ConfiguredFeature<?, ?>> RUINS_PILLAR = createKey("ruins_pillar");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PODZOL_PATCH = createKey("podzol_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKY_REACHING_FOREST_TREES = createKey("sky_reaching_forest_trees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SKY_REACHING_FOREST_ISLANDS = createKey("sky_reaching_forest_islands");

    // 边境花田
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOOM_BOLDER_TREE_RED = createKey("bloom_bolder_tree_red");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOOM_BOLDER_TREE_ORANGE = createKey("bloom_bolder_tree_orange");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOOM_BOLDER_TREE_LIGHT_BLUE = createKey("bloom_bolder_tree_light_blue");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOOM_BOLDER_TREE_PINK = createKey("bloom_bolder_tree_pink");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOOM_BOLDER_TREE_YELLOW = createKey("bloom_bolder_tree_yellow");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FANCY_BLOOM_BOLDER_TREE = createKey("fancy_bloom_bolder_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWER_LANDS_NORMAL_TREES = createKey("flower_lands_normal_trees");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWER_LANDS_TREES = createKey("flower_lands_trees");

    // 冰原沙漠 / 冻结沙漠
    public static final ResourceKey<ConfiguredFeature<?, ?>> ICE_SPIKE = createKey("ice_spike");

    // 边境圣域
    public static final ResourceKey<ConfiguredFeature<?, ?>> HOLY_LANDS_ROSES = createKey("holy_lands_roses");
    public static final ResourceKey<ConfiguredFeature<?, ?>> HOLY_LANDS_DANDELIONS = createKey("holy_lands_dandelions");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ANCIENT_PILLAR = createKey("ancient_pillar");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OBSIDIAN_WALL = createKey("obsidian_wall");

    // 绯红石林：发光的黑曜石晶体（地面向上、天花板向下）
    public static final ResourceKey<ConfiguredFeature<?, ?>> CRIMSON_STONE_FLOOR_CRYSTALS = createKey("crimson_stone_floor_crystals");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CRIMSON_STONE_CEILING_CRYSTALS = createKey("crimson_stone_ceiling_crystals");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CRIMSON_STONE_SINGLE_CRYSTAL = createKey("crimson_stone_single_crystal");

    // 天井生物群系
    public static final ResourceKey<ConfiguredFeature<?, ?>> CUBE_TREE = createKey("cube_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> MINERS_WELLS_MINESHAFT = createKey("miners_wells_mineshaft");

    private static ResourceKey<ConfiguredFeature<?, ?>> createKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, Identifier.fromNamespaceAndPath(FarLandsTraveler.MODID, name));
    }

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        RuleTest naturalStone = new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD);
        HolderGetter<PlacedFeature> placedFeatures = context.lookup(Registries.PLACED_FEATURE);

        Holder<PlacedFeature> fancyOakChecked = placedFeatures.getOrThrow(TreePlacements.FANCY_OAK_CHECKED);
        Holder<PlacedFeature> wallOfGreenBush = placedFeatures.getOrThrow(FLTPlacedFeatures.WALL_OF_GREEN_BUSH);
        Holder<PlacedFeature> fallenJungle = placedFeatures.getOrThrow(TreePlacements.FALLEN_JUNGLE_TREE);
        Holder<PlacedFeature> jungleTreeChecked = placedFeatures.getOrThrow(TreePlacements.JUNGLE_TREE_CHECKED);
        Holder<PlacedFeature> grassChecked = placedFeatures.getOrThrow(FLTPlacedFeatures.GRASS_CHECKED);
        Holder<PlacedFeature> seagrassChecked = placedFeatures.getOrThrow(FLTPlacedFeatures.SEAGRASS_CHECKED);

        // 无叶树林
        Holder<PlacedFeature> leaflessBolder = placedFeatures.getOrThrow(FLTPlacedFeatures.LEAFLESS_BOLDER_TREE);
        Holder<PlacedFeature> leaflessFancyBolder = placedFeatures.getOrThrow(FLTPlacedFeatures.LEAFLESS_FANCY_BOLDER_TREE);
        Holder<PlacedFeature> leaflessOpal = placedFeatures.getOrThrow(FLTPlacedFeatures.LEAFLESS_OPAL_TREE);

        // 边境森林
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
        Holder<ConfiguredFeature<?, ?>> oak = configuredFeatures.getOrThrow(BOLDER_TREE);
        Holder<ConfiguredFeature<?, ?>> tallOak = configuredFeatures.getOrThrow(WOOD_LANDS_TALL_BOLDER);
        Holder<PlacedFeature> normalWoodLandsTrees = placedFeatures.getOrThrow(FLTPlacedFeatures.WOOD_LANDS_NORMAL_TREES);
        Holder<PlacedFeature> tallBolder = placedFeatures.getOrThrow(FLTPlacedFeatures.WOOD_LANDS_TALL_BOLDER);
        Holder<PlacedFeature> invertedBolder = placedFeatures.getOrThrow(FLTPlacedFeatures.WOOD_LANDS_INVERTED_BOLDER);
        Holder<PlacedFeature> tallInvertedBolder = placedFeatures.getOrThrow(FLTPlacedFeatures.WOOD_LANDS_TALL_INVERTED_BOLDER);
        Holder<PlacedFeature> imaginarbor = placedFeatures.getOrThrow(FLTPlacedFeatures.IMAGINARBOR);
        Holder<PlacedFeature> voidviolet = placedFeatures.getOrThrow(FLTPlacedFeatures.VOIDVIOLET);
        Holder<PlacedFeature> treeOnTree = placedFeatures.getOrThrow(FLTPlacedFeatures.WOOD_LANDS_TREE_ON_TREE);
        Holder<PlacedFeature> fallenBolderTree = placedFeatures.getOrThrow(FLTPlacedFeatures.FALLEN_BOLDER_TREE);
        Holder<PlacedFeature> fallenOpalTree = placedFeatures.getOrThrow(FLTPlacedFeatures.FALLEN_OPAL_TREE);
        Holder<PlacedFeature> bolderTreeBeesLeafLitter = placedFeatures.getOrThrow(FLTPlacedFeatures.BOLDER_TREE_BEES_LEAF_LITTER);
        Holder<PlacedFeature> opalTreeBeesLeafLitter = placedFeatures.getOrThrow(FLTPlacedFeatures.OPAL_TREE_BEES_LEAF_LITTER);
        Holder<PlacedFeature> fancyBolderTreeBeesLeafLitter = placedFeatures.getOrThrow(FLTPlacedFeatures.FANCY_BOLDER_TREE_BEES_LEAF_LITTER);

        // 装饰器
        BeehiveDecorator beehive0002 = new BeehiveDecorator(0.002F);
        PlaceOnGroundDecorator sparseLeafLitter = new PlaceOnGroundDecorator(
                96, 4, 2, new WeightedStateProvider(VegetationFeatures.leafLitterPatchBuilder(1, 3))
        );
        PlaceOnGroundDecorator thickLeafLitter = new PlaceOnGroundDecorator(
                150, 2, 2, new WeightedStateProvider(VegetationFeatures.leafLitterPatchBuilder(1, 4))
        );
        PlaceOnGroundDecorator voidVioletLeafLitter = new PlaceOnGroundDecorator(
                128, 3, 2, new WeightedStateProvider(segmentedBlockPatch(FLTBlocks.INVALID_PLANE.get(), 1, 4, LeafLitterBlock.AMOUNT, LeafLitterBlock.FACING))
        );

        // 边境平原花的配置
        SimpleBlockConfiguration farFlowersConfig = new SimpleBlockConfiguration(
                new NoiseThresholdProvider(
                        1346237208L,
                        new NormalNoise.NoiseParameters(0, 1.0),
                        0.005F,
                        -0.8F,
                        0.33333334F,
                        FLTBlocks.FAR_LANDS_ROSE.get().defaultBlockState(),
                        List.of(
                                Blocks.ORANGE_TULIP.defaultBlockState(),
                                Blocks.RED_TULIP.defaultBlockState(),
                                Blocks.PINK_TULIP.defaultBlockState(),
                                Blocks.WHITE_TULIP.defaultBlockState()
                        ),
                        List.of(
                                FLTBlocks.FAR_LANDS_ROSE.get().defaultBlockState(),
                                FLTBlocks.CYAN_FAR_LANDS_ROSE.get().defaultBlockState(),
                                Blocks.OXEYE_DAISY.defaultBlockState(), // 百变菊
                                Blocks.CORNFLOWER.defaultBlockState()
                        )
                )
        );

        // 普通边境平原花
        FeatureUtils.register(
                context,
                FLOWER_FAR_LANDS_PLAINS,
                Feature.SIMPLE_BLOCK,
                farFlowersConfig
        );

        FeatureUtils.register(
                context,
                WALL_OF_BLOOM_BUSH,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(Blocks.OAK_LOG),
                        new StraightTrunkPlacer(1, 0, 0),
                        BlockStateProvider.simple(Blocks.OAK_LEAVES),
                        new BushFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1), 2),
                        new TwoLayersFeatureSize(0, 0, 0)
                ).build()
        );

        FeatureUtils.register(
                context,
                WALL_OF_BLOOM_CHERRY_CASCADE,
                FLTFeatures.CASCADE.get(),
                new CascadeConfiguration(
                        Blocks.CHERRY_LOG.defaultBlockState(),
                        Blocks.CHERRY_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true).setValue(LeavesBlock.WATERLOGGED, false),
                        UniformFloat.of(2.5F, 3.2F),
                        UniformFloat.of(0.14F, 0.17F),
                        BlockPredicate.matchesTag(BlockTags.SUBSTRATE_OVERWORLD)
                )
        );

        FeatureUtils.register(
                context,
                WALL_OF_GREEN_BUSH,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(Blocks.JUNGLE_LOG),
                        new StraightTrunkPlacer(1, 0, 0),
                        BlockStateProvider.simple(Blocks.OAK_LEAVES),
                        new BushFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1), 2),
                        new TwoLayersFeatureSize(0, 0, 0)
                ).decorators(List.of(
                        new LeaveVineDecorator(0.25F)
                )).build()
        );

        FeatureUtils.register(
                context,
                WALL_OF_GREEN_MEGA_VINE,
                FLTFeatures.MEGA_VINE.get(),
                new MegaVineConfiguration(
                        Blocks.JUNGLE_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true).setValue(LeavesBlock.WATERLOGGED, false),
                        BlockPredicate.matchesTag(BlockTags.SUBSTRATE_OVERWORLD)
                )
        );

        FeatureUtils.register(
                context,
                WALL_OF_GREEN_MOSS,
                Feature.ORE,
                new OreConfiguration(
                        naturalStone,
                        Blocks.MOSSY_COBBLESTONE.defaultBlockState(),
                        64
                )
        );

        FeatureUtils.register(
                context,
                WALL_OF_GREEN_TREES,
                Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(
                        List.of(
                                new WeightedPlacedFeature(fancyOakChecked, 0.1F),
                                new WeightedPlacedFeature(wallOfGreenBush, 0.64F),
                                new WeightedPlacedFeature(fallenJungle, 0.0125F)
                        ),
                        jungleTreeChecked
                )
        );

        FeatureUtils.register(
                context,
                WALL_OF_ICE_ICICLE,
                Feature.BLOCK_COLUMN,
                new BlockColumnConfiguration(
                        List.of(
                                BlockColumnConfiguration.layer(
                                        new WeightedListInt(
                                                WeightedList.<IntProvider>builder()
                                                        .add(UniformInt.of(1, 4), 8)
                                                        .add(UniformInt.of(4, 6), 2)
                                                        .build()
                                        ),
                                        SimpleStateProvider.simple(Blocks.ICE)
                                )
                        ),
                        Direction.DOWN,
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        true
                )
        );

        // 通用倒树
        FeatureUtils.register(
                context,
                RARE_INVERTED_TREES,
                Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(
                        List.of(new WeightedPlacedFeature(tallInvertedBolder, 0.25F)),
                        invertedBolder
                )
        );

        // 高树
        FeatureUtils.register(
                context,
                WOOD_LANDS_TALL_BOLDER,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(Blocks.OAK_LOG),
                        new StraightTrunkPlacer(17, 5, 0),
                        BlockStateProvider.simple(Blocks.OAK_LEAVES),
                        new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                        new TwoLayersFeatureSize(1, 0, 1)
                ).ignoreVines().build()
        );

        // 虚树
        FeatureUtils.register(
                context,
                IMAGINARBOR,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(Blocks.BROWN_STAINED_GLASS),
                        new StraightTrunkPlacer(4, 2, 0),
                        BlockStateProvider.simple(Blocks.GREEN_STAINED_GLASS),
                        new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                        new TwoLayersFeatureSize(1, 0, 1)
                ).ignoreVines().build()
        );

        // 玄紫树
        FeatureUtils.register(
                context,
                VOIDVIOLET,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(FLTBlocks.INVALID_BLOCK.get()),
                        new StraightTrunkPlacer(5, 2, 1),
                        BlockStateProvider.simple(FLTBlocks.INVALID_BLOCK.get()),
                        new SpruceFoliagePlacer(UniformInt.of(2, 3), UniformInt.of(0, 2), UniformInt.of(1, 2)),
                        new TwoLayersFeatureSize(2, 0, 2)
                ).build()
        );

        // 带落叶堆的玄紫树
        FeatureUtils.register(
                context,
                VOIDVIOLET_LEAF_LITTER,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(FLTBlocks.INVALID_BLOCK.get()),
                        new StraightTrunkPlacer(5, 2, 1),
                        BlockStateProvider.simple(FLTBlocks.INVALID_BLOCK.get()),
                        new SpruceFoliagePlacer(UniformInt.of(2, 3), UniformInt.of(0, 2), UniformInt.of(1, 2)),
                        new TwoLayersFeatureSize(2, 0, 2)
                ).ignoreVines().decorators(List.of(voidVioletLeafLitter)).build()
        );

        // 倒树
        FeatureUtils.register(
                context,
                WOOD_LANDS_INVERTED_BOLDER,
                FLTFeatures.TRANSFORMED.get(),
                new TransformedConfiguration(oak, false, true, false, 0)
        );

        // 高倒树
        FeatureUtils.register(
                context,
                WOOD_LANDS_TALL_INVERTED_BOLDER,
                FLTFeatures.TRANSFORMED.get(),
                new TransformedConfiguration(tallOak, false, true, false, 0)
        );

        // 树上树
        FeatureUtils.register(
                context,
                WOOD_LANDS_TREE_ON_TREE,
                FLTFeatures.STACKED_TREE.get(),
                new StackedTreeConfiguration(oak, oak, 48)
        );

        // 边境森林小型花（边境芍药等）
        FeatureUtils.register(
                context,
                WOOD_LANDS_FLOWERS,
                Feature.SIMPLE_RANDOM_SELECTOR,
                new SimpleRandomFeatureConfiguration(
                        HolderSet.direct(
                                PlacementUtils.inlinePlaced(
                                        Feature.SIMPLE_BLOCK,
                                        new SimpleBlockConfiguration(BlockStateProvider.simple(FLTBlocks.FAR_LANDS_PAEONIA.get())),
                                        CountPlacement.of(64),
                                        RandomOffsetPlacement.ofTriangle(7, 3),
                                        BlockPredicateFilter.forPredicate(BlockPredicate.ONLY_IN_AIR_PREDICATE)
                                )

                        )
                )
        );

        // 边境森林的普通树种：苍境树、珍异苍境树、白玉树，生成参考原版森林。
        FeatureUtils.register(
                context,
                WOOD_LANDS_NORMAL_TREES,
                Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(
                        List.of(
                                new WeightedPlacedFeature(fallenOpalTree, 0.0025F),
                                new WeightedPlacedFeature(opalTreeBeesLeafLitter, 0.2F),
                                new WeightedPlacedFeature(fancyBolderTreeBeesLeafLitter, 0.1F),
                                new WeightedPlacedFeature(fallenBolderTree, 0.0125F)
                        ),
                        bolderTreeBeesLeafLitter
                )
        );

        // 边境森林的树种选择：默认是普通树种，另外有小概率生成专属树种。
        // 权重按顺序依次判定，所以最终出现概率约为各项之和；玄紫树的权重最小。
        FeatureUtils.register(
                context,
                WOOD_LANDS_TREES,
                Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(
                        List.of(
                                new WeightedPlacedFeature(tallBolder, 0.01F),
                                new WeightedPlacedFeature(imaginarbor, 0.01F),
                                new WeightedPlacedFeature(treeOnTree, 0.04F),
                                new WeightedPlacedFeature(voidviolet, 0.005F),
                                new WeightedPlacedFeature(invertedBolder, 0.004F),
                                new WeightedPlacedFeature(tallInvertedBolder, 0.001F)
                        ),
                        normalWoodLandsTrees
                )
        );

        FeatureUtils.register(context, FALLEN_BOLDER_TREE, Feature.FALLEN_TREE,
                createFallenTrees(
                        Blocks.OAK_LOG,
                        4,
                        7)
                        .stumpDecorators(
                                ImmutableList.of(
                                        TrunkVineDecorator.INSTANCE)
                        ).build()
        );
        FeatureUtils.register(context, FALLEN_OPAL_TREE, Feature.FALLEN_TREE, createFallenTrees(
                Blocks.BIRCH_LOG,
                5,
                8)
                .build()
        );

        // 未装饰的苍境树/珍异苍境树/白玉树
        FeatureUtils.register(
                context, BOLDER_TREE, Feature.TREE, createStraightBlobTree(
                        Blocks.OAK_LOG,
                        Blocks.OAK_LEAVES,
                        4,
                        2,
                        0,
                        2
                ).ignoreVines().build()
        );
        FeatureUtils.register(
                context,
                FANCY_BOLDER_TREE,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(Blocks.OAK_LOG),
                        new FancyTrunkPlacer(3, 11, 0),
                        BlockStateProvider.simple(Blocks.OAK_LEAVES),
                        new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))
                )
                        .ignoreVines().build()
        );
        FeatureUtils.register(
                context, OPAL_TREE, Feature.TREE, createStraightBlobTree(
                        Blocks.BIRCH_LOG,
                        Blocks.BIRCH_LEAVES,
                        5,
                        2,
                        0,
                        2
                ).ignoreVines().build()
        );

        // 已装饰的苍境树/珍异苍境树/白玉树
        FeatureUtils.register(
                context, BOLDER_TREE_BEES_LEAF_LITTER, Feature.TREE, createStraightBlobTree(
                        Blocks.OAK_LOG,
                        Blocks.OAK_LEAVES,
                        4,
                        2,
                        0,
                        2
                ).ignoreVines().decorators(List.of(beehive0002, sparseLeafLitter, thickLeafLitter)).build()
        );
        FeatureUtils.register(
                context,
                FANCY_BOLDER_TREE_BEES_LEAF_LITTER,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(Blocks.OAK_LOG),
                        new FancyTrunkPlacer(3, 11, 0),
                        BlockStateProvider.simple(Blocks.OAK_LEAVES),
                        new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))
                )
                        .ignoreVines().decorators(List.of(beehive0002, sparseLeafLitter, thickLeafLitter)).build()
        );
        FeatureUtils.register(
                context, OPAL_TREE_BEES_LEAF_LITTER, Feature.TREE, createStraightBlobTree(
                        Blocks.BIRCH_LOG,
                        Blocks.BIRCH_LEAVES,
                        5,
                        2,
                        0,
                        2
                ).ignoreVines().decorators(List.of(beehive0002, sparseLeafLitter, thickLeafLitter)).build()
        );

        // 浮空植物
        // 矮草丛：成丛地长在同一个高度平面上
        FeatureUtils.register(
                context,
                FLOATING_PLAINS_GRASS,
                FLTFeatures.FLOATING_PLANT.get(),
                new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.SHORT_GRASS))
        );

        // 高草丛
        FeatureUtils.register(
                context,
                FLOATING_PLAINS_TALL_GRASS,
                FLTFeatures.FLOATING_PLANT.get(),
                new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.TALL_GRASS))
        );

        // 花，与普通边境花地物一样，只是地物类型改成飘浮植物
        FeatureUtils.register(
                context,
                FLOATING_PLAINS_FLOWERS,
                FLTFeatures.FLOATING_PLANT.get(),
                farFlowersConfig
        );

        // 萤火虫灌木丛
        FeatureUtils.register(
                context,
                FLOATING_PLAINS_FIREFLY_BUSH,
                FLTFeatures.FLOATING_PLANT.get(),
                new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.FIREFLY_BUSH))
        );

        // 繁星草原的荧石：实心方块，用原版简单方块地物即可
        FeatureUtils.register(
                context,
                STARLIT_PLAINS_GLOWSTONE,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.GLOWSTONE))
        );

        // 无叶树
        // 无叶苍境树
        FeatureUtils.register(
                context,
                LEAFLESS_BOLDER_TREE,
                Feature.TREE,
                createLeaflessTree(Blocks.OAK_LOG, new StraightTrunkPlacer(4, 2, 0), new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().build()
        );

        // 无叶珍异苍境树
        FeatureUtils.register(
                context,
                LEAFLESS_FANCY_BOLDER_TREE,
                Feature.TREE,
                createLeaflessTree(Blocks.OAK_LOG, new FancyTrunkPlacer(3, 11, 0),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)))
                        .ignoreVines().build()
        );

        // 无叶白玉树
        FeatureUtils.register(
                context,
                LEAFLESS_OPAL_TREE,
                Feature.TREE,
                createLeaflessTree(Blocks.BIRCH_LOG, new StraightTrunkPlacer(5, 2, 0), new TwoLayersFeatureSize(1, 0, 1))
                        .ignoreVines().build()
        );

        // 无叶树林的树种
        FeatureUtils.register(
                context,
                LEAFLESS_FOREST_TREES,
                Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(
                        List.of(
                                new WeightedPlacedFeature(leaflessFancyBolder, 0.1F),
                                new WeightedPlacedFeature(leaflessOpal, 0.2F)
                        ),
                        leaflessBolder
                )
        );

        // 擎天森林 --------------------------
        // 擎天树：树干用自定义的 3×3 放置器把树冠顶锚定在世界顶部附近（默认314~319，与地形高度无关）
        // 树冠用自定义放置器，分为云杉式锥形段和顶部的“伞”
        // 树叶不可腐烂，不然会变成“掉帧森林”的！！！“伞”的最外圈半径10，离树干已经超出原版7格传播范围
        FeatureUtils.register(
                context,
                ATLAS_TREE,
                Feature.TREE,
                createAtlasTree(
                        new AtlasTrunkPlacer(
                                Optional.empty(),
                                8,
                                1,
                                2,
                                12
                        ),
                        new AtlasFoliagePlacer(
                                43,
                                7,
                                4,
                                3,
                                5,
                                10,
                                4,
                                0.5F
                        )
                ).build()
        );

        // 光杆变种：只顶着个“伞”的光棍
        FeatureUtils.register(
                context,
                BARE_ATLAS_TREE,
                Feature.TREE,
                createAtlasTree(
                        new AtlasTrunkPlacer(
                                Optional.empty(),
                                8,
                                1,
                                2,
                                12
                        ),
                        new AtlasFoliagePlacer(
                                0,
                                7,
                                4,
                                3,
                                5,
                                10,
                                4,
                                0.5F
                        )
                ).build()
        );

        // 小型擎天树：暂时完全复用原版云杉，本轮概念设计及可行性验证完毕后制作专属方块替换
        FeatureUtils.register(
                context,
                SMALL_ATLAS_TREE,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(Blocks.SPRUCE_LOG),
                        new StraightTrunkPlacer(5, 2, 1),
                        BlockStateProvider.simple(Blocks.SPRUCE_LEAVES),
                        new SpruceFoliagePlacer(UniformInt.of(2, 3), UniformInt.of(0, 2), UniformInt.of(1, 2)),
                        new TwoLayersFeatureSize(2, 0, 2)
                ).ignoreVines().build()
        );

        // 擎天森林的浮岛：草方块 + 泥土构成类似末地小岛的小空岛，检测到下方有树叶才会生成。
        // 用配置里的 decorations 字段挂上“岛上的东西”，因为 26.1.2 没有 sequence 地物。
        Holder<PlacedFeature> skyIslandLawnChecked = placedFeatures.getOrThrow(FLTPlacedFeatures.SKY_ISLAND_LAWN_CHECKED);
        Holder<PlacedFeature> skyIslandPondChecked = placedFeatures.getOrThrow(FLTPlacedFeatures.SKY_ISLAND_POND_CHECKED);

        // 废墟的方块柱：橡木木板、圆石。
        // 岛面已经贴着世界顶部，所以柱子大多会被限高截断——要的就是这个效果
        FeatureUtils.register(
                context,
                RUINS_PILLAR,
                Feature.BLOCK_COLUMN,
                new BlockColumnConfiguration(
                        List.of(
                                BlockColumnConfiguration.layer(UniformInt.of(0, 2), BlockStateProvider.simple(Blocks.COBBLESTONE)),
                                BlockColumnConfiguration.layer(UniformInt.of(1, 3), BlockStateProvider.simple(Blocks.OAK_PLANKS))
                        ),
                        Direction.UP,
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        false
                )
        );

        // 空岛（两个变种“草坪”和“水塘”，都有概率生成废墟）
        Holder<PlacedFeature> skyIslandRuins = placedFeatures.getOrThrow(FLTPlacedFeatures.SKY_ISLAND_RUINS);
        // 草坪：空岛 + 平原的草，概率生成废墟
        FeatureUtils.register(
                context,
                SKY_ISLAND_LAWN,
                FLTFeatures.SKY_ISLAND.get(),
                createSkyIsland(
                        Optional.empty(),
                        Optional.of(
                                List.of(
                                        new WeightedPlacedFeature(grassChecked, 1.0F),
                                        new WeightedPlacedFeature(skyIslandRuins, 0.6F)
                                )
                        )
                )
        );

        // 水塘：中间有个水塘的空岛 + 河流的水草（海草），概率生成废墟
        FeatureUtils.register(
                context,
                SKY_ISLAND_POND,
                FLTFeatures.SKY_ISLAND.get(),
                createSkyIsland(
                        Optional.of(SimpleStateProvider.simple(Blocks.WATER)),
                        Optional.of(
                                List.of(
                                        new WeightedPlacedFeature(grassChecked, 1.0F),
                                        new WeightedPlacedFeature(seagrassChecked, 1.0F),
                                        new WeightedPlacedFeature(skyIslandRuins, 0.4F)
                                )
                        )
                )
        );

        // 浮岛变种共用一个位置：默认草坪，其次是水塘
        FeatureUtils.register(
                context,
                SKY_REACHING_FOREST_ISLANDS,
                Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(
                        List.of(
                                new WeightedPlacedFeature(skyIslandPondChecked, 0.3F)
                        ),
                        skyIslandLawnChecked
                )
        );

        // 灰化土斑块：参考原版巨型针叶林的灰化土，用原版 disk 地物在地表把泥土类方块换成灰化土
        FeatureUtils.register(
                context,
                PODZOL_PATCH,
                Feature.DISK,
                new DiskConfiguration(
                        BlockStateProvider.simple(Blocks.PODZOL),
                        BlockPredicate.matchesTag(BlockTags.DIRT),
                        UniformInt.of(2, 4),
                        1
                )
        );

        // 擎天森林的树种：小型擎天树打底，散布巨型擎天树，偶尔有光杆擎天树
        Holder<PlacedFeature> atlasTreeChecked = placedFeatures.getOrThrow(FLTPlacedFeatures.ATLAS_TREE_CHECKED);
        Holder<PlacedFeature> bareAtlasTreeChecked = placedFeatures.getOrThrow(FLTPlacedFeatures.BARE_ATLAS_TREE_CHECKED);
        Holder<PlacedFeature> smallAtlasTreeChecked = placedFeatures.getOrThrow(FLTPlacedFeatures.SMALL_ATLAS_TREE_CHECKED);
        FeatureUtils.register(
                context,
                SKY_REACHING_FOREST_TREES,
                Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(
                        List.of(
                                new WeightedPlacedFeature(atlasTreeChecked, 0.45F),
                                new WeightedPlacedFeature(bareAtlasTreeChecked, 0.1F)
                        ),
                        smallAtlasTreeChecked
                )
        );

        // 边境花田 --------------------------
        // 繁花苍境树：普通橡树的形状，树叶暂时用彩色羊毛代替，共五种颜色
        FeatureUtils.register(context, BLOOM_BOLDER_TREE_RED, Feature.TREE, createBloomBolderTree(Blocks.RED_WOOL).build());
        FeatureUtils.register(context, BLOOM_BOLDER_TREE_ORANGE, Feature.TREE, createBloomBolderTree(Blocks.ORANGE_WOOL).build());
        FeatureUtils.register(
                context, BLOOM_BOLDER_TREE_LIGHT_BLUE, Feature.TREE, createBloomBolderTree(Blocks.LIGHT_BLUE_WOOL).build()
        );
        FeatureUtils.register(context, BLOOM_BOLDER_TREE_PINK, Feature.TREE, createBloomBolderTree(Blocks.PINK_WOOL).build());
        FeatureUtils.register(context, BLOOM_BOLDER_TREE_YELLOW, Feature.TREE, createBloomBolderTree(Blocks.YELLOW_WOOL).build());

        // 珍异繁花苍境树：珍异橡树的形状，一棵树上五种颜色随机分布
        FeatureUtils.register(
                context,
                FANCY_BLOOM_BOLDER_TREE,
                Feature.TREE,
                new TreeConfiguration.TreeConfigurationBuilder(
                        BlockStateProvider.simple(Blocks.OAK_LOG),
                        new FancyTrunkPlacer(3, 11, 0),
                        bloomWools(),
                        new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4),
                        new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4))
                )
                        .ignoreVines().build()
        );

        // 五种颜色平分：前四项各 20%，剩下的 20% 落到默认项（红色）
        Holder<PlacedFeature> bloomRed = placedFeatures.getOrThrow(FLTPlacedFeatures.BLOOM_BOLDER_TREE_RED_CHECKED);
        Holder<PlacedFeature> bloomOrange = placedFeatures.getOrThrow(FLTPlacedFeatures.BLOOM_BOLDER_TREE_ORANGE_CHECKED);
        Holder<PlacedFeature> bloomLightBlue = placedFeatures.getOrThrow(FLTPlacedFeatures.BLOOM_BOLDER_TREE_LIGHT_BLUE_CHECKED);
        Holder<PlacedFeature> bloomPink = placedFeatures.getOrThrow(FLTPlacedFeatures.BLOOM_BOLDER_TREE_PINK_CHECKED);
        Holder<PlacedFeature> bloomYellow = placedFeatures.getOrThrow(FLTPlacedFeatures.BLOOM_BOLDER_TREE_YELLOW_CHECKED);
        FeatureUtils.register(
                context,
                FLOWER_LANDS_NORMAL_TREES,
                Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(
                        List.of(
                                new WeightedPlacedFeature(bloomOrange, 0.2F),
                                new WeightedPlacedFeature(bloomLightBlue, 0.2F),
                                new WeightedPlacedFeature(bloomPink, 0.2F),
                                new WeightedPlacedFeature(bloomYellow, 0.2F)
                        ),
                        bloomRed
                )
        );

        // 花田的树种：少数珍异繁花苍境树，其余是普通繁花苍境树
        Holder<PlacedFeature> fancyBloomBolderTree = placedFeatures.getOrThrow(FLTPlacedFeatures.FANCY_BLOOM_BOLDER_TREE_CHECKED);
        Holder<PlacedFeature> flowerLandsNormalTrees = placedFeatures.getOrThrow(FLTPlacedFeatures.FLOWER_LANDS_NORMAL_TREES);
        FeatureUtils.register(
                context,
                FLOWER_LANDS_TREES,
                Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(
                        List.of(
                                new WeightedPlacedFeature(fancyBloomBolderTree, 0.08F)
                        ),
                        flowerLandsNormalTrees
                )
        );

        // 冰原沙漠 / 冻结沙漠 --------------------------
        // 冰刺，罕见生成与冻结沙漠的巨型尖刺地物
        FeatureUtils.register(
                context,
                ICE_SPIKE,
                FLTFeatures.SPIKE.get(),
                new SpikeConfiguration(
                        BlockStateProvider.simple(Blocks.PACKED_ICE),
                        BlockPredicate.solid(),
                        BlockPredicate.replaceable(),
                        UniformInt.of(24, 44),
                        0.14F
                )
        );

        // 边境圣域 --------------------------
        // 远古树
        FeatureUtils.register(
                context, ANCIENT_TREE, Feature.TREE, createStraightBlobTree(
                        FLTBlocks.ANCIENT_LOG.get(),
                        FLTBlocks.ANCIENT_LEAVES.get(),
                        4,
                        2,
                        0,
                        2
                ).ignoreVines().build()
        );
        // 边境玫瑰与蒲公英
        FeatureUtils.register(
                context,
                HOLY_LANDS_ROSES,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(FLTBlocks.FAR_LANDS_ROSE.get()))
        );
        FeatureUtils.register(
                context,
                HOLY_LANDS_DANDELIONS,
                Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(Blocks.DANDELION))
        );

        // 远古石柱：2×2，顶层远古苔藓块，第二层苔藓/石头各半，其余全是远古石头
        FeatureUtils.register(
                context,
                ANCIENT_PILLAR,
                FLTFeatures.ANCIENT_PILLAR.get(),
                new AncientPillarConfiguration(
                        BlockStateProvider.simple(FLTBlocks.ANCIENT_MOSS_BLOCK.get()),
                        BlockStateProvider.simple(FLTBlocks.ANCIENT_STONE.get()),
                        BlockPredicate.matchesBlocks(FLTBlocks.ANCIENT_GRASS_BLOCK.get()),
                        UniformInt.of(3, 5)
                )
        );

        // 黑曜石墙：沿 x = 0 / z = 0 铺开的黑曜石
        FeatureUtils.register(
                context,
                OBSIDIAN_WALL,
                Feature.BLOCK_COLUMN,
                new BlockColumnConfiguration(
                        List.of(BlockColumnConfiguration.layer(ConstantInt.of(3), BlockStateProvider.simple(Blocks.OBSIDIAN))),
                        Direction.UP,
                        BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE,
                        false
                )
        );

        // 绯红石林 --------------------------
        // 晶簇：中心高、外圈矮的一簇发光的黑曜石柱，根部把地形换成下界岩
        BlockStateProvider crystalBlock = RuleBasedStateProvider
                .builder(BlockStateProvider.simple(FLTBlocks.GLOWING_OBSIDIAN.get()))
                .ifTrueThenProvide(BlockPredicate.matchesBlocks(Blocks.WATER), Blocks.OBSIDIAN)
                .build();
        BlockStateProvider crystalBase = BlockStateProvider.simple(Blocks.NETHERRACK);

        // 地板晶簇
        FeatureUtils.register(
                context,
                CRIMSON_STONE_FLOOR_CRYSTALS,
                FLTFeatures.CRYSTAL_CLUSTER.get(),
                new CrystalClusterConfiguration(
                        crystalBlock,
                        crystalBase,
                        Direction.UP,
                        UniformInt.of(4, 6),
                        UniformInt.of(5, 7),
                        UniformInt.of(1, 2),
                        0.3F,
                        UniformInt.of(4, 6),
                        UniformInt.of(1, 2)
                )
        );

        // 天花板晶簇：与地板的同一套参数，整体倒挂
        FeatureUtils.register(
                context,
                CRIMSON_STONE_CEILING_CRYSTALS,
                FLTFeatures.CRYSTAL_CLUSTER.get(),
                new CrystalClusterConfiguration(
                        crystalBlock,
                        crystalBase,
                        Direction.DOWN,
                        UniformInt.of(4, 6),
                        UniformInt.of(5, 7),
                        UniformInt.of(1, 2),
                        0.3F,
                        UniformInt.of(4, 6),
                        UniformInt.of(1, 2)
                )
        );

        // 单独的一根晶柱
        FeatureUtils.register(
                context,
                CRIMSON_STONE_SINGLE_CRYSTAL,
                Feature.SIMPLE_RANDOM_SELECTOR,
                new SimpleRandomFeatureConfiguration(
                        HolderSet.direct(
                                PlacementUtils.inlinePlaced(
                                        Feature.BLOCK_COLUMN,
                                        new BlockColumnConfiguration(
                                                List.of(BlockColumnConfiguration.layer(UniformInt.of(1, 5), crystalBlock)),
                                                Direction.DOWN,
                                                BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE,
                                                false
                                        ),
                                        EnvironmentScanPlacement.scanningFor(Direction.UP, BlockPredicate.solid(), BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, 12),
                                        RandomOffsetPlacement.vertical(ConstantInt.of(-1))
                                ),
                                PlacementUtils.inlinePlaced(
                                        Feature.BLOCK_COLUMN,
                                        new BlockColumnConfiguration(
                                                List.of(BlockColumnConfiguration.layer(UniformInt.of(1, 5), crystalBlock)),
                                                Direction.UP,
                                                BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE,
                                                false
                                        ),
                                        EnvironmentScanPlacement.scanningFor(Direction.DOWN, BlockPredicate.solid(), BlockPredicate.ONLY_IN_AIR_OR_WATER_PREDICATE, 12),
                                        RandomOffsetPlacement.vertical(ConstantInt.of(1))
                                )
                        )
                )
        );

        // 立方之井 --------------------------
        // 立方树：樱花瀑布的废案
        FeatureUtils.register(
                context,
                CUBE_TREE,
                FLTFeatures.CUBE_TREE.get(),
                new CascadeConfiguration(
                        Blocks.OAK_LOG.defaultBlockState(),
                        Blocks.OAK_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true),
                        UniformFloat.of(3.0F, 5.0F),
                        ConstantFloat.of(1.0F),
                        BlockPredicate.matchesTag(BlockTags.SUBSTRATE_OVERWORLD)
                )
        );

        // 矿工之井 --------------------------
        // 废弃矿道片段：一段笔直矿道，木桥 + 木架 + 断断续续的铁轨
        FeatureUtils.register(
                context,
                MINERS_WELLS_MINESHAFT,
                FLTFeatures.MINESHAFT_FRAGMENT.get(),
                new MineshaftFragmentConfiguration(
                        BlockStateProvider.simple(Blocks.OAK_PLANKS),
                        BlockStateProvider.simple(Blocks.OAK_FENCE),
                        UniformInt.of(16, 20),
                        UniformInt.of(3, 6),
                        8,
                        0.6F,
                        5
                )
        );

    }

    /**
     * 生成一个落叶堆装饰器
     *
     * @param block             用于组成落叶堆的方块（一般是与枯叶堆类似的，一格能放多个的方块）
     * @param minState          最少一格放几个
     * @param maxState          最多一格放几个
     * @param amountProperty    该方块用来规定一个方块里放几个的属性
     * @param directionProperty 该方块的朝向属性
     * @return 落叶堆装饰器
     */
    private static WeightedList.Builder<BlockState> segmentedBlockPatch(Block block, int minState, int maxState, IntegerProperty amountProperty, EnumProperty<Direction> directionProperty) {
        WeightedList.Builder<BlockState> segmentedBlocks = WeightedList.builder();

        for (int amount = minState; amount <= maxState; ++amount) {
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                segmentedBlocks.add(block.defaultBlockState().setValue(amountProperty, amount).setValue(directionProperty, direction), 1);
            }
        }

        return segmentedBlocks;
    }

    /**
     * 擎天树/光杆擎天树共用的外表配置
     *
     * @param trunkPlacer   树干放置器
     * @param foliagePlacer 树冠放置器
     * @return 树配置的构建器
     */
    private static TreeConfiguration.TreeConfigurationBuilder createAtlasTree(TrunkPlacer trunkPlacer, FoliagePlacer foliagePlacer) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(Blocks.SPRUCE_LOG),
                trunkPlacer,
                BlockStateProvider.simple(Blocks.SPRUCE_LEAVES.defaultBlockState().setValue(LeavesBlock.PERSISTENT, true)),
                foliagePlacer,
                new TwoLayersFeatureSize(1, 1, 1)
        )
                .ignoreVines()
                // 参考原版巨型云杉：树干底下铺一层灰化土
                .decorators(List.of(new AlterGroundDecorator(
                        RuleBasedStateProvider.ifTrueThenProvide(BlockPredicate.matchesTag(BlockTags.BENEATH_TREE_PODZOL_REPLACEABLE), Blocks.PODZOL)
                )));
    }

    /**
     * 擎天森林浮岛三个变种共用的外观：草方块 + 泥土、半径 8~12、厚度 3~5，并要求下方 depth 格内有树叶托着
     *
     * @param pondStateProvider 用于水塘的方块（留空则不生成水塘）
     * @param decorations       一个列表，用于空岛上面的装饰地物
     * @return 空岛配置
     */
    private static SkyIslandConfiguration createSkyIsland(Optional<BlockStateProvider> pondStateProvider, Optional<List<WeightedPlacedFeature>> decorations) {
        return new SkyIslandConfiguration(
                BlockStateProvider.simple(Blocks.GRASS_BLOCK),
                BlockStateProvider.simple(Blocks.DIRT),
                UniformInt.of(8, 12),
                UniformInt.of(3, 5),
                BlockPredicate.matchesTag(BlockTags.LEAVES),
                pondStateProvider,
                decorations
        );
    }

    /**
     * 繁花苍境树：普通橡树的形状
     *
     * @param leaves 当树叶用的方块
     * @return 树配置的构建器
     */
    private static TreeConfiguration.TreeConfigurationBuilder createBloomBolderTree(Block leaves) {
        return createStraightBlobTree(Blocks.OAK_LOG, leaves, 4, 2, 0, 2).ignoreVines();
    }

    /**
     * 珍异繁花苍境树的树叶：五种颜色同权重，逐格随机，同一棵树上5种颜色都会出现
     *
     * @return 加权方块状态提供器
     */
    private static WeightedStateProvider bloomWools() {
        return new WeightedStateProvider(
                WeightedList.<BlockState>builder()
                        .add(Blocks.RED_WOOL.defaultBlockState(), 1)
                        .add(Blocks.ORANGE_WOOL.defaultBlockState(), 1)
                        .add(Blocks.LIGHT_BLUE_WOOL.defaultBlockState(), 1)
                        .add(Blocks.PINK_WOOL.defaultBlockState(), 1)
                        .add(Blocks.YELLOW_WOOL.defaultBlockState(), 1)
                        .build()
        );
    }

    private static FallenTreeConfiguration.FallenTreeConfigurationBuilder createFallenTrees(Block logBlock, int minLength, int maxLength) {
        return new FallenTreeConfiguration.FallenTreeConfigurationBuilder(BlockStateProvider.simple(logBlock), UniformInt.of(minLength, maxLength))
                .logDecorators(
                        ImmutableList.of(
                                new AttachedToLogsDecorator(
                                        0.1F,
                                        new WeightedStateProvider(
                                                WeightedList.<BlockState>builder()
                                                        .add(Blocks.RED_MUSHROOM.defaultBlockState(), 2)
                                                        .add(Blocks.BROWN_MUSHROOM.defaultBlockState(), 1)
                                        ),
                                        List.of(Direction.UP)
                                )
                        )
                );
    }

    private static TreeConfiguration.TreeConfigurationBuilder createStraightBlobTree(
            Block oakLog, Block oakLeaves, int baseHeight, int heightRandA, int heightRandB, int blobRadius
    ) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(oakLog),
                new StraightTrunkPlacer(baseHeight, heightRandA, heightRandB),
                BlockStateProvider.simple(oakLeaves),
                new BlobFoliagePlacer(ConstantInt.of(blobRadius), ConstantInt.of(0), 3),
                new TwoLayersFeatureSize(1, 0, 1)
        );
    }

    // 无叶树基础配置
    private static TreeConfiguration.TreeConfigurationBuilder createLeaflessTree(
            Block logBlock, TrunkPlacer trunkPlacer, FeatureSize minimumSize) {
        return new TreeConfiguration.TreeConfigurationBuilder(
                BlockStateProvider.simple(logBlock),
                trunkPlacer,
                BlockStateProvider.simple(Blocks.AIR),
                new BlobFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0), 3),
                minimumSize
        );
    }
}
