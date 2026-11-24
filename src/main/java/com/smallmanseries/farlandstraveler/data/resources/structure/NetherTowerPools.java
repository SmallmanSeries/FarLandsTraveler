package com.smallmanseries.farlandstraveler.data.resources.structure;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.Pools;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;

public class NetherTowerPools {

    // 下界塔（单块模板，带做旧处理器）
    public static final ResourceKey<StructureTemplatePool> NETHER_TOWER = FLTTemplatePools.createKey("nether_tower");

    public static void bootstrap(BootstrapContext<StructureTemplatePool> context) {
        HolderGetter<StructureTemplatePool> templatePools = context.lookup(Registries.TEMPLATE_POOL);
        HolderGetter<StructureProcessorList> processorLists = context.lookup(Registries.PROCESSOR_LIST);
        Holder<StructureTemplatePool> empty = templatePools.getOrThrow(Pools.EMPTY);

        context.register(NETHER_TOWER, new StructureTemplatePool(
                empty,
                ImmutableList.of(
                        Pair.of(
                                StructurePoolElement.single(
                                        "farlandstraveler:nether_tower",
                                        processorLists.getOrThrow(FLTProcessorLists.NETHER_TOWER_AGING)
                                ),
                                1
                        )
                ),
                StructureTemplatePool.Projection.RIGID
        ));
    }
}
