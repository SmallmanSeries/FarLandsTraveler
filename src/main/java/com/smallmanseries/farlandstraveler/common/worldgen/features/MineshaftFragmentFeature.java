package com.smallmanseries.farlandstraveler.common.worldgen.features;

import com.mojang.serialization.Codec;
import com.smallmanseries.farlandstraveler.common.worldgen.features.configurations.MineshaftFragmentConfiguration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.RailBlock;
import net.minecraft.world.level.block.WallTorchBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.RailShape;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

/**
 * 废弃矿道片段：一小段笔直的矿道，挂在天井的岩壁并延伸出来，形成一座座桥。
 * <p>
 * 生成方式与藤蔓类似：
 * <ol>
 *     <li>从生成点朝四个水平方向扫描最近的一面岩壁；</li>
 *     <li>贴着这面墙放置矿道锚点，往墙里嵌入 {@code embed_depth} 格，让根部埋在岩壁里；</li>
 *     <li>再朝墙的反方向（也就是天井内侧）伸出 {@code length} 格——伸进空腔里的那一段成为悬空木桥。</li>
 * </ol>
 * 矿道本体模仿原版 {@code MineshaftPieces.MineShaftCorridor}，宽 3、净高 2、顶层 80% 挖空，
 * 地板若为空气就铺设木板，每隔几格立木架子（两侧栅栏 + 顶部横梁），正中铺设一列断断续续的铁轨。
 * 原版会添加支撑用的木桩和悬挂锁链（{@code fillPillarDownOrChainUp}），这里<b>不实现</b>。
 * <p>
 * 不放置蜘蛛网。因为蜘蛛和它们的食物无法适应边境之地的环境，不能长期呆在边境之地结网。
 */
public class MineshaftFragmentFeature extends Feature<MineshaftFragmentConfiguration> {

    // 矿道半宽：横向 ±1 → 总宽 3 格
    private static final int HALF_WIDTH = 1;
    // 顶部那一层被挖空的概率（原版是 0.8）
    private static final float CEILING_CLEAR_CHANCE = 0.8F;
    // 木架顶部横梁的高度（相对矿道地面）
    private static final int BEAM_HEIGHT = 2;

    public MineshaftFragmentFeature(Codec<MineshaftFragmentConfiguration> codec) {
        super(codec);
    }

    /**
     * 朝四个水平方向找最近的一面岩壁
     *
     * @param level     世界
     * @param origin    生成点
     * @param maxSearch 最远搜索距离
     * @return 墙所在的方向；这个距离内找不到墙就返回 null
     */
    private static Direction findWallDirection(WorldGenLevel level, BlockPos origin, int maxSearch) {
        Direction nearest = null;
        int nearestDistance = Integer.MAX_VALUE;

        for (Direction direction : Direction.Plane.HORIZONTAL) {
            for (int step = 1; step <= maxSearch; step++) {
                BlockPos pos = origin.relative(direction, step);
                if (!isOpen(level, pos)) {
                    // 只有结实的方块面才算墙（树叶、栅栏之类不算）
                    if (level.getBlockState(pos).isFaceSturdy(level, pos, direction.getOpposite())
                            && step < nearestDistance
                            // 检测墙后面是不是水，减少矿井钻透含水层
                            && level.getBlockState(pos.relative(direction, 2)).getFluidState().isEmpty()) {
                        nearest = direction;
                        nearestDistance = step;
                    }
                    break;
                }
            }
        }

        return nearest;
    }

    /**
     * 这一格是不是空旷的（空气），用来找墙和判断伸出去的路有没有被堵住
     *
     * @param level 世界
     * @param pos   位置
     * @return 是否空旷
     */
    private static boolean isOpen(WorldGenLevel level, BlockPos pos) {
        return level.getBlockState(pos).isAir();
    }

    /**
     * 以一定概率放置方块
     *
     * @param level       世界
     * @param pos         位置
     * @param state       要放的方块
     * @param random      随机数源
     * @param probability 放置成功的可能性
     */
    private static void maybeSetBlock(WorldGenLevel level, BlockPos pos, BlockState state, RandomSource random, float probability) {
        if (random.nextFloat() < probability) {
            setBlock(level, pos, state);
        }
    }

    /**
     * 对栅栏方块的特殊操作，使得栅栏能够连接到侧壁上
     *
     * @param level     世界
     * @param pos       位置
     * @param fence     栅栏的方块状态
     * @param direction 检查是否需要连接的方向
     * @return 放置是否成功
     */
    private static boolean setFenceBlock(WorldGenLevel level, BlockPos pos, BlockState fence, Direction direction) {
        BlockPos relative = pos.relative(direction);
        if (level.getBlockState(relative).isFaceSturdy(level, relative, direction.getOpposite())) {
            return setBlock(level, pos, switch (direction) {
                case NORTH -> fence.setValue(FenceBlock.NORTH, true);
                case SOUTH -> fence.setValue(FenceBlock.SOUTH, true);
                case WEST -> fence.setValue(FenceBlock.WEST, true);
                case EAST -> fence.setValue(FenceBlock.EAST, true);
                default -> fence;
            });
        }
        return setBlock(level, pos, fence);
    }

    /**
     * 带边界保护的放置
     *
     * @param level 世界
     * @param pos   位置
     * @param state 要放的方块
     * @return 放置是否成功
     */
    private static boolean setBlock(WorldGenLevel level, BlockPos pos, BlockState state) {
        if (!level.ensureCanWrite(pos)) {
            return false;
        }
        level.setBlock(pos, state, 2);
        return true;
    }

    @Override
    public boolean place(FeaturePlaceContext<MineshaftFragmentConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        MineshaftFragmentConfiguration config = context.config();

        // 找最近的一面墙，找不到说明这里离岩壁太远，生成失败
        Direction wallDirection = findWallDirection(level, origin, config.wallSearch());
        if (wallDirection == null) {
            return false;
        }

        // 贴墙的那一格空气，作为矿道的基准点
        BlockPos anchor = origin;
        for (int step = 0; step < config.wallSearch(); step++) {
            BlockPos next = anchor.relative(wallDirection);
            if (!isOpen(level, next)) {
                break;
            }
            anchor = next;
        }

        // 朝墙的反方向生成，伸进空腔的那一段就是桥，此外往墙里嵌入几格
        Direction out = wallDirection.getOpposite();
        Direction side = out.getClockWise();
        int length = config.length().sample(random);
        int embedDepth = config.embedDepth().sample(random);
        int interval = Math.max(1, config.supportInterval());

        BlockState planks = config.planks().getState(level, random, anchor);
        BlockState fence = config.fence().getState(level, random, anchor);
        BlockState caveAir = Blocks.CAVE_AIR.defaultBlockState();
        BlockState rail = Blocks.RAIL.defaultBlockState().setValue(
                RailBlock.SHAPE,
                out.getAxis() == Direction.Axis.Z ? RailShape.NORTH_SOUTH : RailShape.EAST_WEST
        );
        BlockState torch = Blocks.WALL_TORCH.defaultBlockState();

        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        boolean placed = false;

        // 从墙里（负值）一直铺到空腔里（正值）
        for (int step = -embedDepth; step <= length; step++) {
            BlockPos center = anchor.relative(out, step);

            // 1) 挖出隧道，同时对地面做处理，如果悬空则铺设桥梁
            for (int offset = -HALF_WIDTH; offset <= HALF_WIDTH; offset++) {
                BlockPos column = center.relative(side, offset);

                cursor.set(column).move(Direction.DOWN);
                if (level.getBlockState(cursor).canBeReplaced()) {
                    placed |= setBlock(level, cursor, planks);
                }

                for (int dy = 0; dy <= 1; dy++) {
                    cursor.set(column).move(Direction.UP, dy);
                    setBlock(level, cursor, caveAir);
                }

                if (random.nextFloat() < CEILING_CLEAR_CHANCE) {
                    cursor.set(column).move(Direction.UP, 2);
                    setBlock(level, cursor, caveAir);
                }
            }

            // 2) 每隔几格立一个木架，模仿原版废弃矿井。横梁有概率断掉，没断掉的横梁上有概率放火把
            if (Math.floorMod(step, interval) == 0) {
                for (int dy = 0; dy <= 1; dy++) {
                    cursor.set(center.relative(side, -HALF_WIDTH)).move(Direction.UP, dy);
                    setFenceBlock(level, cursor, fence, side.getOpposite());
                    cursor.set(center.relative(side, HALF_WIDTH)).move(Direction.UP, dy);
                    setFenceBlock(level, cursor, fence, side);
                }
                for (int offset = -HALF_WIDTH; offset <= HALF_WIDTH; offset++) {
                    cursor.set(center.relative(side, offset)).move(Direction.UP, BEAM_HEIGHT);
                    if (offset == 0) {
                        if (random.nextInt(4) != 0) {
                            setBlock(level, cursor, planks);
                            maybeSetBlock(level, cursor.relative(wallDirection), torch.setValue(WallTorchBlock.FACING, wallDirection), random, 0.05F);
                            maybeSetBlock(level, cursor.relative(out), torch.setValue(WallTorchBlock.FACING, out), random, 0.05F);
                        }
                    } else {
                        setBlock(level, cursor, planks);
                    }
                }
            }

            // 3) 铁轨：铺在桥面正中，随机缺格，看起来断断续续
            if (random.nextFloat() < config.railChance()) {
                cursor.set(center);
                if (level.getBlockState(cursor).isAir()) {
                    placed |= setBlock(level, cursor, rail);
                }
            }
        }

        return placed;
    }
}
