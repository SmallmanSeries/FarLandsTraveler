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

public class HerobrineConstructionPools {

    public static final ResourceKey<StructureTemplatePool> PYRAMID = FLTTemplatePools.createKey("herobrine_constructions/pyramid");

    public static final ResourceKey<StructureTemplatePool> TUNNEL_START = FLTTemplatePools.createKey("herobrine_constructions/tunnel_start");
    public static final ResourceKey<StructureTemplatePool> TUNNELS = FLTTemplatePools.createKey("herobrine_constructions/tunnels");

    public static void bootstrap(BootstrapContext<StructureTemplatePool> context) {
        HolderGetter<StructureTemplatePool> templatePools = context.lookup(Registries.TEMPLATE_POOL);
        HolderGetter<StructureProcessorList> processorLists = context.lookup(Registries.PROCESSOR_LIST);
        Holder<StructureTemplatePool> empty = templatePools.getOrThrow(Pools.EMPTY);

        context.register(PYRAMID, new StructureTemplatePool(
                empty,
                ImmutableList.of(
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/pyramid_moss_1"), 1),
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/pyramid_moss_2"), 1),
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/pyramid_moss_3"), 1),
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/pyramid_moss_4"), 1),
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/pyramid_sandstone_1"), 1),
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/pyramid_sandstone_2"), 1),
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/pyramid_sandstone_3"), 1),
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/pyramid_sandstone_4"), 1)
                ),
                StructureTemplatePool.Projection.RIGID
        ));

        context.register(TUNNEL_START, new StructureTemplatePool(
                empty,
                ImmutableList.of(
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/tunnel_start"), 1)
                ),
                StructureTemplatePool.Projection.RIGID
        ));

        Holder<StructureProcessorList> tunnelTorches = processorLists.getOrThrow(FLTProcessorLists.HEROBRINE_TUNNEL_TORCHES);
        context.register(TUNNELS, new StructureTemplatePool(
                empty,
                ImmutableList.of(
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/tunnel_stairs"), 1),
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/tunnel_short", tunnelTorches), 1),
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/tunnel_middle", tunnelTorches), 1),
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/tunnel_long", tunnelTorches), 1),
                        Pair.of(StructurePoolElement.single("farlandstraveler:herobrine_constructions/tunnel_crossing"), 1)
                ),
                StructureTemplatePool.Projection.RIGID
        ));
    }
}
