package com.smallmanseries.farlandstraveler.common.worldgen.features;

import com.mojang.serialization.Codec;
import com.smallmanseries.farlandstraveler.common.worldgen.features.configurations.CrystalClusterConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

/**
 * 晶簇地物：一簇随机分布的柱状晶体，模仿现实中的晶簇。
 * <p>
 * 中心几根最高、往外按距离线性变矮、最外一圈最矮，
 * 柱子高度带有 ±1 格的随机起伏，根部地形会换成另一种方块。
 * <p>
 * 规模（{@link CrystalClusterConfiguration#radius()}）决定半径，密度
 * （{@link CrystalClusterConfiguration#density()}）决定每个位置出现高柱的概率：
 * 密度低时高柱稀疏，空出来的位置会按 {@link #SHORT_FILL_CHANCE} 的概率补充最矮的柱子。
 * <p>
 * 柱子生长时会先沿“朝地形”的方向找贴面（最多 {@link #MAX_SURFACE_DROP} 格，容忍洞穴地面的起伏），
 * 再从贴面往生长方向长，碰到不可替换的方块就提前结束，所以不会插进石头里，也不会捅穿天花板。
 */
public class CrystalClusterFeature extends Feature<CrystalClusterConfiguration> {

    // 每根柱子找贴面时允许的落差（洞穴地面/天花板不可能完全平，最多沿“朝地形”方向找这么多格）
    private static final int MAX_SURFACE_DROP = 3;
    // 密度不足时，空位里补充矮柱的比例上限（密度 0 时约一半空位会有矮柱）
    private static final float SHORT_FILL_CHANCE = 0.5F;
    // 每根柱子高度的随机起伏（±1 格）
    private static final int HEIGHT_JITTER = 1;

    public CrystalClusterFeature(Codec<CrystalClusterConfiguration> codec) {
        super(codec);
    }

    /**
     * 把晶簇范围内的地形方块替换成根部方块
     *
     * @param level  世界
     * @param random 随机源
     * @param origin 晶簇中心（贴面外那一格）
     * @param up     生长方向
     * @param config 配置
     */
    private void placeBase(WorldGenLevel level, RandomSource random, BlockPos origin, Direction up,
                                  CrystalClusterConfiguration config) {
        int baseRadius = config.baseRadius().sample(random);
        int baseDepth = config.baseDepth().sample(random);
        if (baseRadius <= 0 || baseDepth <= 0) {
            return;
        }

        Direction down = up.getOpposite();
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();

        for (int dx = -baseRadius; dx <= baseRadius; dx++) {
            for (int dz = -baseRadius; dz <= baseRadius; dz++) {
                if (dx * dx + dz * dz > baseRadius * baseRadius) {
                    continue;
                }

                cursor.set(origin).move(dx, 0, dz);
                // 先找到这个位置自己的贴面
                if (!moveToSurface(level, cursor, down)) {
                    continue;
                }

                for (int depth = 0; depth < baseDepth; depth++) {
                    if (!isTerrain(level, cursor)) {
                        break;
                    }
                    if (level.ensureCanWrite(cursor)) {
                        this.safeSetBlock(level, cursor, config.baseBlock().getState(level, random, cursor), Feature.isReplaceable(BlockTags.FEATURES_CANNOT_REPLACE));
                    }
                    cursor.move(down);
                }
            }
        }
    }

    /**
     * 放置一根晶体柱
     *
     * @param level  世界
     * @param random 随机源
     * @param start  起点（贴面外那一格，允许有起伏）
     * @param up     生长方向
     * @param height 目标高度
     * @param block  晶体的方块提供器
     * @return 至少放下了一格晶体就返回 true
     */
    private boolean placeColumn(WorldGenLevel level, RandomSource random, BlockPos start, Direction up,
                                       int height, BlockStateProvider block) {
        Direction down = up.getOpposite();
        BlockPos.MutableBlockPos cursor = start.mutable();
        if (!moveToSurface(level, cursor, down)) {
            return false;
        }

        // 贴面那一格本身还是地形，晶体从它外面一格开始
        cursor.move(up);
        boolean placed = false;

        for (int i = 0; i < height; i++) {
            if (!level.getBlockState(cursor).canBeReplaced() || !level.ensureCanWrite(cursor)) {
                break;
            }
            BlockState state = block.getState(level, random, cursor);
            this.safeSetBlock(level, cursor, state, Feature.isReplaceable(BlockTags.FEATURES_CANNOT_REPLACE));
            placed = true;
            cursor.move(up);
        }

        return placed;
    }

    /**
     * 沿“朝地形”的方向贴紧地形表面
     *
     * @param level  世界
     * @param cursor 起点，会被就地移动；成功时停在贴面的那个地形方块上
     * @param down   朝地形的方向
     * @return 找到贴面返回 true，悬空太远返回 false
     */
    private static boolean moveToSurface(WorldGenLevel level, BlockPos.MutableBlockPos cursor, Direction down) {
        for (int step = 0; step < MAX_SURFACE_DROP && level.getBlockState(cursor).canBeReplaced(); step++) {
            cursor.move(down);
        }
        return isTerrain(level, cursor);
    }

    /**
     * 是不是可以被替换的地形方块（非空气、非流体，避免把水或岩浆当成地面）
     *
     * @param level 世界
     * @param pos   位置
     * @return 是地形方块返回 true
     */
    private static boolean isTerrain(WorldGenLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return !state.isAir() && state.getFluidState().isEmpty();
    }

    @Override
    public boolean place(FeaturePlaceContext<CrystalClusterConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        CrystalClusterConfiguration config = context.config();
        Direction up = config.direction();

        int radius = config.radius().sample(random);
        int maxHeight = config.maxHeight().sample(random);
        int minHeight = Math.min(config.minHeight().sample(random), maxHeight);
        float density = Mth.clamp(config.density(), 0.0F, 1.0F);

        // 先把根部铺好，柱子再放置在根部上
        placeBase(level, random, origin, up, config);

        boolean placed = false;
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                if (dx * dx + dz * dz > radius * radius) {
                    continue;
                }

                // 到中心的归一化距离：0 = 中心，1 = 最外圈
                float distanceRatio = radius == 0 ? 0.0F : (float) (Math.sqrt(dx * dx + dz * dz) / radius);
                // 梯度高度（中心最高，往外线性降到最矮）
                int gradientHeight = Math.round(Mth.lerp(distanceRatio, maxHeight, minHeight));

                if (random.nextFloat() >= density) {
                    // 这个位置没放置高柱；密度越低，越容易补充一根矮柱，使得高柱之间露出矮柱
                    if (random.nextFloat() >= (1.0F - density) * SHORT_FILL_CHANCE) {
                        continue;
                    }
                    placed |= placeColumn(level, random, origin.offset(dx, 0, dz), up, minHeight, config.columnBlock());
                    continue;
                }

                int height = gradientHeight + random.nextInt(HEIGHT_JITTER * 2 + 1) - HEIGHT_JITTER;
                placed |= placeColumn(level, random, origin.offset(dx, 0, dz), up, Math.max(height, 1), config.columnBlock());
            }
        }

        return placed;
    }
}
