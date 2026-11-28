package com.smallmanseries.farlandstraveler.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.smallmanseries.farlandstraveler.common.block.FLTBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FireBlock.class)
public abstract class FireBlockMixin {

    /**
     * 数一数这个方块有几面附着有火焰
     *
     * @param level 世界
     * @param pos   方块位置
     * @return 相邻火焰的数量
     */
    @Unique
    private static int fLT_Project$countAdjacentFire(Level level, BlockPos pos) {
        int count = 0;
        for (Direction direction : Direction.values()) {
            if (level.getBlockState(pos.relative(direction)).is(Blocks.FIRE)) {
                count++;
            }
        }
        return count;
    }

    /**
     * 这团火旁边有没有只烧着一面的远古原木
     *
     * @param level   世界
     * @param firePos 火焰位置
     * @return 是否有
     */
    @Unique
    private static boolean fLT_Project$nextToLoneAncientLogFire(Level level, BlockPos firePos) {
        for (Direction direction : Direction.values()) {
            BlockPos logPos = firePos.relative(direction);
            if (level.getBlockState(logPos).is(FLTBlocks.ANCIENT_LOG.get()) && fLT_Project$countAdjacentFire(level, logPos) < 2) {
                return true;
            }
        }
        return false;
    }

    // 使远古树原木及相关木制品上必须有多于1面着火时才能被烧毁（这是MC alpha1.2.0到beta1.4之间的特性）
    @Inject(method = "checkBurnOut", at = @At("HEAD"), cancellable = true)
    private void protectAncientWood(Level level, BlockPos pos, int chance, RandomSource random, int age,
                                       Direction face, CallbackInfo ci) {
        if (level.getBlockState(pos).is(FLTBlocks.ANCIENT_LOG.get()) && fLT_Project$countAdjacentFire(level, pos) < 2) {
            ci.cancel();
        }
    }

    // 使附着在远古树原木上的火焰永不熄灭
    @WrapOperation(
            method = "tick",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerLevel;removeBlock(Lnet/minecraft/core/BlockPos;Z)Z",
                    ordinal = 3)
    )
    private boolean keepBurningNextToAncientLog(ServerLevel level, BlockPos pos, boolean moved, Operation<Boolean> original) {
        if (!fLT_Project$nextToLoneAncientLogFire(level, pos)) {
            return original.call(level, pos, moved);
        }
        return false;
    }
}
