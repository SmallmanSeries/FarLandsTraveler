package com.smallmanseries.farlandstraveler.data.generators;

import com.smallmanseries.farlandstraveler.FarLandsTraveler;
import com.smallmanseries.farlandstraveler.common.block.FLTBlocks;
import com.smallmanseries.farlandstraveler.common.item.FLTItems;
import com.smallmanseries.farlandstraveler.data.resources.model.FLTTexturedModels;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Blocks;

public class FLTModelGen extends ModelProvider {
    public FLTModelGen(PackOutput output) {
        super(output, FarLandsTraveler.MODID);
    }

    @Override
    public void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        generateBlockModels(blockModels);
        generateItemModels(itemModels);
    }

    private void createGrassBlocks(BlockModelGenerators blockModels) {
        Material bottomTexture = TextureMapping.getBlockTexture(Blocks.DIRT);
        TextureMapping snowyMapping = new TextureMapping()
                .put(TextureSlot.BOTTOM, bottomTexture)
                .copyForced(TextureSlot.BOTTOM, TextureSlot.PARTICLE)
                .put(TextureSlot.TOP, TextureMapping.getBlockTexture(FLTBlocks.ANCIENT_GRASS_BLOCK.get(), "_top"))
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(FLTBlocks.ANCIENT_GRASS_BLOCK.get(), "_snow"));

        blockModels.createGrassLikeBlock(
                FLTBlocks.ANCIENT_GRASS_BLOCK.get(),
                BlockModelGenerators.variant(
                        BlockModelGenerators.plainModel(
                                TexturedModel.CUBE_TOP_BOTTOM
                                        .get(FLTBlocks.ANCIENT_GRASS_BLOCK.get())
                                        .updateTextures(m -> m.put(TextureSlot.BOTTOM, bottomTexture))
                                        .create(FLTBlocks.ANCIENT_GRASS_BLOCK.get(), blockModels.modelOutput)
                        )
                ),
                BlockModelGenerators.plainVariant(
                        ModelTemplates.CUBE_BOTTOM_TOP.createWithSuffix(FLTBlocks.ANCIENT_GRASS_BLOCK.get(), "_snow", snowyMapping, blockModels.modelOutput)
                )
        );
    }

    private void generateBlockModels(BlockModelGenerators blockModels) {
        // 测试方块
        blockModels.createTrivialCube(FLTBlocks.TEST_BLOCK.get());
        // 无效方块
        blockModels.createTrivialCube(FLTBlocks.INVALID_BLOCK.get());
        blockModels.createLeafLitter(FLTBlocks.INVALID_PLANE.get());
        // 地表方块
        blockModels.createTrivialCube(FLTBlocks.GLOWING_OBSIDIAN.get());
        blockModels.createTrivialBlock(FLTBlocks.ANCIENT_MOSS_BLOCK.get(), FLTTexturedModels.CUBE_ANCIENT);
        blockModels.createTrivialBlock(FLTBlocks.ANCIENT_STONE.get(), FLTTexturedModels.CUBE_ANCIENT);
        this.createGrassBlocks(blockModels);

        // 建筑方块
        blockModels.createTrivialCube(FLTBlocks.ANCIENT_BRICKS.get());

        // 树木
        blockModels.woodProvider(FLTBlocks.ANCIENT_LOG.get()).logWithHorizontal(FLTBlocks.ANCIENT_LOG.get());
        blockModels.createTrivialBlock(FLTBlocks.ANCIENT_LEAVES.get(), TexturedModel.LEAVES);

        // 其他植物
        // 小型花 & 小型花盆栽
        blockModels.createPlantWithDefaultItem(FLTBlocks.FAR_LANDS_ROSE.get(), FLTBlocks.POTTED_FAR_LANDS_ROSE.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.createPlantWithDefaultItem(FLTBlocks.CYAN_FAR_LANDS_ROSE.get(), FLTBlocks.POTTED_CYAN_FAR_LANDS_ROSE.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        blockModels.createPlantWithDefaultItem(FLTBlocks.FAR_LANDS_PAEONIA.get(), FLTBlocks.POTTED_FAR_LANDS_PAEONIA.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        // 树苗
        blockModels.createPlantWithDefaultItem(FLTBlocks.ANCIENT_SAPLING.get(), FLTBlocks.POTTED_ANCIENT_SAPLING.get(), BlockModelGenerators.PlantType.NOT_TINTED);
    }

    private void generateItemModels(ItemModelGenerators itemModels) {
        // 物品
        itemModels.generateFlatItem(FLTItems.PRIMITIVE_ENDER_CORE.get(), ModelTemplates.FLAT_ITEM);
        // 刷怪蛋
        itemModels.generateFlatItem(FLTItems.PRIMITIVE_ENDERMAN_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
        // 测试物品
        itemModels.generateFlatItem(FLTItems.TEST_ITEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(FLTItems.FAKE_CHUNK_MARKER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(FLTItems.SPAWN_TEST_ENTITY.get(), ModelTemplates.FLAT_ITEM);
    }
}
