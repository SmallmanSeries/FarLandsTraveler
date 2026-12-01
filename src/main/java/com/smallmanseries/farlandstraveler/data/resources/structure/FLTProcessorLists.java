package com.smallmanseries.farlandstraveler.data.resources.structure;

import com.smallmanseries.farlandstraveler.FarLandsTraveler;
import com.smallmanseries.farlandstraveler.common.worldgen.structures.processor.HerobrineTunnelTorchProcessor;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockRotProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;

import java.util.List;

/**
 * 结构处理器列表
 */
public class FLTProcessorLists {

    public static final ResourceKey<StructureProcessorList> NETHER_TOWER_AGING = createKey("nether_tower_aging");

    // Herobrine 矿道的红石火把
    public static final ResourceKey<StructureProcessorList> HEROBRINE_TUNNEL_TORCHES = createKey("herobrine_constructions/tunnel_torches");

    private static ResourceKey<StructureProcessorList> createKey(String name) {
        return ResourceKey.create(Registries.PROCESSOR_LIST, Identifier.fromNamespaceAndPath(FarLandsTraveler.MODID, name));
    }

    public static void bootstrap(BootstrapContext<StructureProcessorList> context) {
        HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);

        // 下界塔做旧，模拟反应核的运行（下界反应核运行结束后会使塔损坏）
        context.register(NETHER_TOWER_AGING, new StructureProcessorList(List.of(
                new BlockRotProcessor(blocks.getOrThrow(BlockTags.BASE_STONE_NETHER), 0.64F)
        )));

        // Herobrine 矿道红石火把
        context.register(HEROBRINE_TUNNEL_TORCHES, new StructureProcessorList(List.of(
                new HerobrineTunnelTorchProcessor(4, 0.8F)
        )));
    }
}
