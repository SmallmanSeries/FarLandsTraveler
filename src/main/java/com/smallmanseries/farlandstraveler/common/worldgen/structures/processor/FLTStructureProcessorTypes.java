package com.smallmanseries.farlandstraveler.common.worldgen.structures.processor;

import com.smallmanseries.farlandstraveler.FarLandsTraveler;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * 结构处理器类型
 */
public class FLTStructureProcessorTypes {

    public static final DeferredRegister<StructureProcessorType<?>> PROCESSOR_TYPES =
            DeferredRegister.create(Registries.STRUCTURE_PROCESSOR, FarLandsTraveler.MODID);

    // Herobrine 矿道的红石火把
    public static final DeferredHolder<StructureProcessorType<?>, StructureProcessorType<HerobrineTunnelTorchProcessor>> HEROBRINE_TUNNEL_TORCH =
            PROCESSOR_TYPES.register("herobrine_tunnel_torch", () -> () -> HerobrineTunnelTorchProcessor.CODEC);
}
