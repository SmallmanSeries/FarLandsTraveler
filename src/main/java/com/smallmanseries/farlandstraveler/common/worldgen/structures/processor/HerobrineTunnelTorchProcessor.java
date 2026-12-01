package com.smallmanseries.farlandstraveler.common.worldgen.structures.processor;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import org.jspecify.annotations.Nullable;

/**
 * Herobrine 矿道的红石火把处理器。
 * <p>
 * 在通道的第二格高度上随机放置插在右边墙上的红石火把
 */
public class HerobrineTunnelTorchProcessor extends StructureProcessor {

    public static final MapCodec<HerobrineTunnelTorchProcessor> CODEC = RecordCodecBuilder.mapCodec(
            inst -> inst.group(
                    Codec.intRange(1, 32).fieldOf("spacing").orElse(4).forGetter(HerobrineTunnelTorchProcessor::spacing),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("chance").orElse(0.6F).forGetter(HerobrineTunnelTorchProcessor::chance)
            ).apply(inst, HerobrineTunnelTorchProcessor::new)
    );

    // 火把放置的墙在模板坐标系中的方向。走廊沿 +Z 延伸，右手边是 -X
    private static final Direction TORCH_FACING = Direction.WEST;

    private final int spacing;
    private final float chance;

    public HerobrineTunnelTorchProcessor(int spacing, float chance) {
        this.spacing = spacing;
        this.chance = chance;
    }

    public int spacing() {
        return this.spacing;
    }

    public float chance() {
        return this.chance;
    }

    @Override
    public StructureTemplate.@Nullable StructureBlockInfo process(
            LevelReader level,
            net.minecraft.core.BlockPos targetPosition,
            net.minecraft.core.BlockPos referencePos,
            StructureTemplate.StructureBlockInfo originalBlockInfo,
            StructureTemplate.StructureBlockInfo processedBlockInfo,
            StructurePlaceSettings settings,
            @Nullable StructureTemplate template
    ) {
        // 只处理走廊上层的那一格空气
        if (originalBlockInfo.pos().getY() != 1 || !processedBlockInfo.state().isAir()) {
            return processedBlockInfo;
        }
        // 每隔 spacing 格尝试一次，再用随机数决定是否放置
        if (originalBlockInfo.pos().getZ() % this.spacing != 0) {
            return processedBlockInfo;
        }
        RandomSource random = settings.getRandom(originalBlockInfo.pos());
        if (random.nextFloat() >= this.chance) {
            return processedBlockInfo;
        }

        // 直接放置火把会浮空。这里把模板朝向按结构放置的镜像/旋转转换成世界朝向，再用 canSurvive 判断一次。
        Direction worldFacing = settings.getRotation().rotate(settings.getMirror().mirror(TORCH_FACING));
        BlockState worldTorch = Blocks.REDSTONE_WALL_TORCH.defaultBlockState()
                .setValue(HorizontalDirectionalBlock.FACING, worldFacing);
        if (!worldTorch.canSurvive(level, processedBlockInfo.pos())) {
            return processedBlockInfo;
        }

        return new StructureTemplate.StructureBlockInfo(
                processedBlockInfo.pos(),
                Blocks.REDSTONE_WALL_TORCH.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, TORCH_FACING),
                null
        );
    }

    @Override
    protected StructureProcessorType<?> getType() {
        return FLTStructureProcessorTypes.HEROBRINE_TUNNEL_TORCH.get();
    }
}
