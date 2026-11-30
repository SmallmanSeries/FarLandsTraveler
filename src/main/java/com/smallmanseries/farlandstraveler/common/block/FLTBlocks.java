package com.smallmanseries.farlandstraveler.common.block;

import com.smallmanseries.farlandstraveler.FarLandsTraveler;
import com.smallmanseries.farlandstraveler.client.sound.FLTSoundTypes;
import com.smallmanseries.farlandstraveler.common.item.BlockItemWithLore;
import com.smallmanseries.farlandstraveler.common.item.FLTItems;
import com.smallmanseries.farlandstraveler.common.misc.FLTTreeGrowers;
import com.smallmanseries.farlandstraveler.mixin.accessor.IFireBlockAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

public class FLTBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FarLandsTraveler.MODID);

    // 方块列表
    // 测试方块
    public static final DeferredBlock<Block> TEST_BLOCK = registerBlockItem("test_block", Block::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1346237208F, 30071926F)
                    .noLootTable()
    );

    public static final DeferredBlock<Block> INVALID_BLOCK = registerBlockItem("invalid_block", Block::new,
            () -> BlockBehaviour.Properties.of().noLootTable()
    );

    public static final DeferredBlock<Block> INVALID_PLANE = registerBlockItem("invalid_plane", LeafLitterBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .replaceable()
                    .noCollision()
                    .pushReaction(PushReaction.DESTROY)
                    .noLootTable()
    );

    // 地表方块
    public static final DeferredBlock<Block> GLOWING_OBSIDIAN = registerBlockItem("glowing_obsidian", Block::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_BLACK)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .lightLevel((state) -> 12)
                    .pushReaction(PushReaction.BLOCK)
                    .strength(50.0F, 1200.0F)
                    .sound(FLTSoundTypes.PE_STONE)
    );

    public static final DeferredBlock<Block> ANCIENT_MOSS_BLOCK = registerBlockItemWithLore("ancient_moss_block", Block::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GRASS)
                    .strength(0.6F)
                    .sound(FLTSoundTypes.CLASSIC_GRASS)
    );

    public static final DeferredBlock<Block> ANCIENT_STONE = registerBlockItem("ancient_stone", Block::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(1.5F, 6.0F)
                    .sound(FLTSoundTypes.CLASSIC_STONE)
    );

    public static final DeferredBlock<Block> ANCIENT_GRASS_BLOCK = registerBlockItemWithLore("ancient_grass_block", AncientGrassBlock::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GRASS)
                    .strength(0.6F)
                    .sound(FLTSoundTypes.CLASSIC_GRASS)
    );

    // 地底方块

    // 矿石

    // 建筑方块
    public static final DeferredBlock<Block> ANCIENT_BRICKS = registerBlockItem("ancient_bricks", Block::new,
            () -> BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_RED)
                    .instrument(NoteBlockInstrument.BASEDRUM)
                    .requiresCorrectToolForDrops()
                    .strength(2.0F, 6.0F)
                    .sound(FLTSoundTypes.CLASSIC_STONE)
    );

    // 树木及其制品（顺序：原木、木、去皮原木、去皮木、木板、楼梯、台阶、栅栏、栅栏门、门、活板门、压力板、按钮、树叶、繁花树叶（若有）、垂藤（若有）、光体（如白玉树晶）、其他）
    // 远古树（人类称呼） / 圣树（边境人的称呼）
    public static final DeferredBlock<Block> ANCIENT_LEAVES = registerBlockItem("ancient_leaves", p -> new TintedParticleLeavesBlock(0F, p),
            () -> leavesProperties(FLTSoundTypes.CLASSIC_GRASS)
    );

    public static final DeferredBlock<Block> ANCIENT_LOG = registerBlockItem("ancient_log", RotatedPillarBlock::new,
            () -> logProperties(MapColor.WOOD, MapColor.PODZOL, FLTSoundTypes.CLASSIC_WOOD).ignitedByLava()
    );

    // 苍境树

    // 白玉树

    // ...

    // 其他植物
    // 小型花
    public static final DeferredBlock<Block> FAR_LANDS_ROSE = registerBlockItem("far_lands_rose", (prop) -> new FlowerBlock(MobEffects.NIGHT_VISION, 5.0F, prop), () -> Block.Properties.ofFullCopy(Blocks.POPPY));
    public static final DeferredBlock<Block> CYAN_FAR_LANDS_ROSE = registerBlockItem("cyan_far_lands_rose", (prop) -> new FlowerBlock(MobEffects.NIGHT_VISION, 5.0F, prop), () -> Block.Properties.ofFullCopy(Blocks.POPPY));
    public static final DeferredBlock<Block> FAR_LANDS_PAEONIA = registerBlockItem("far_lands_paeonia", (prop) -> new FlowerBlock(MobEffects.NIGHT_VISION, 5.0F, prop), () -> Block.Properties.ofFullCopy(Blocks.POPPY));

    // 树苗
    public static final DeferredBlock<Block> ANCIENT_SAPLING = registerBlockItem("ancient_sapling",
            p -> new SaplingBlock(FLTTreeGrowers.ANCIENT, p),
            () -> Block.Properties.ofFullCopy(Blocks.OAK_SAPLING)
    );

    // 菌类（按植物处理）

    // 巨型菌类

    // 小型花盆栽
    public static final DeferredBlock<FlowerPotBlock> POTTED_FAR_LANDS_ROSE = BLOCKS.registerBlock("potted_far_lands_rose", (prop) -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, FAR_LANDS_ROSE, prop), () -> Block.Properties.ofFullCopy(Blocks.FLOWER_POT));
    public static final DeferredBlock<FlowerPotBlock> POTTED_CYAN_FAR_LANDS_ROSE = BLOCKS.registerBlock("potted_cyan_far_lands_rose", (prop) -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, CYAN_FAR_LANDS_ROSE, prop), () -> Block.Properties.ofFullCopy(Blocks.FLOWER_POT));
    public static final DeferredBlock<FlowerPotBlock> POTTED_FAR_LANDS_PAEONIA = BLOCKS.registerBlock("potted_far_lands_paeonia", (prop) -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, FAR_LANDS_PAEONIA, prop), () -> Block.Properties.ofFullCopy(Blocks.FLOWER_POT));

    // 树苗盆栽
    public static final DeferredBlock<FlowerPotBlock> POTTED_ANCIENT_SAPLING = BLOCKS.registerBlock("potted_ancient_sapling", (prop) -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, ANCIENT_SAPLING, prop), () -> Block.Properties.ofFullCopy(Blocks.FLOWER_POT));

    // 菌类盆栽


    // 属性模板
    private static BlockBehaviour.Properties leavesProperties(SoundType soundType) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.PLANT)
                .strength(0.2F)
                .randomTicks()
                .sound(soundType)
                .noOcclusion()
                .isValidSpawn(Blocks::never)
                .isSuffocating(FLTBlocks::neverPredict)
                .isViewBlocking(FLTBlocks::neverPredict)
                .ignitedByLava()
                .pushReaction(PushReaction.DESTROY)
                .isRedstoneConductor(FLTBlocks::neverPredict);
    }

    private static BlockBehaviour.Properties logProperties(MapColor topColor, MapColor sideColor, SoundType soundType) {
        return BlockBehaviour.Properties.of()
                .mapColor((state) -> state.getValue(RotatedPillarBlock.AXIS) == Direction.Axis.Y ? topColor : sideColor)
                .instrument(NoteBlockInstrument.BASS)
                .strength(2.0F)
                .sound(soundType);
    }

    public static Boolean neverPredict(BlockState state, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    // 注册
    private static <T extends Block> DeferredBlock<T> registerBlockItem(String name, Function<Block.Properties, T> function, Supplier<Block.Properties> prop) {
        DeferredBlock<T> obj = BLOCKS.register(name, (key) -> function.apply(prop.get().setId(ResourceKey.create(Registries.BLOCK, key))));
        FLTItems.ITEMS.register(name, (key) -> new BlockItem(obj.get(), new Item.Properties().setId(ResourceKey.create(Registries.ITEM, key)).useBlockDescriptionPrefix()));
        return obj;
    }

    private static <T extends Block> DeferredBlock<T> registerBlockItemWithLore(String name, Function<Block.Properties, T> function, Supplier<Block.Properties> prop) {
        DeferredBlock<T> obj = BLOCKS.register(name, (key) -> function.apply(prop.get().setId(ResourceKey.create(Registries.BLOCK, key))));
        FLTItems.ITEMS.register(name, (key) -> new BlockItemWithLore(obj.get(), new Item.Properties().setId(ResourceKey.create(Registries.ITEM, key)).useBlockDescriptionPrefix()));
        return obj;
    }

    public static void registerPots() {
        FlowerPotBlock pot = (FlowerPotBlock) Blocks.FLOWER_POT;
        pot.addPlant(BuiltInRegistries.BLOCK.getKey(FAR_LANDS_ROSE.get()), POTTED_FAR_LANDS_ROSE);
        pot.addPlant(BuiltInRegistries.BLOCK.getKey(CYAN_FAR_LANDS_ROSE.get()), POTTED_CYAN_FAR_LANDS_ROSE);
        pot.addPlant(BuiltInRegistries.BLOCK.getKey(FAR_LANDS_PAEONIA.get()), POTTED_FAR_LANDS_PAEONIA);
    }

    public static void registerFlammability() {
        IFireBlockAccessor fire = (IFireBlockAccessor) Blocks.FIRE;
        fire.invokeSetFlammable(FAR_LANDS_ROSE.get(), 60, 100);
        fire.invokeSetFlammable(CYAN_FAR_LANDS_ROSE.get(), 60, 100);
        fire.invokeSetFlammable(FAR_LANDS_PAEONIA.get(), 60, 100);

        fire.invokeSetFlammable(ANCIENT_LOG.get(), 9999, 9999);
        fire.invokeSetFlammable(ANCIENT_LEAVES.get(), 30, 60);
    }
}
