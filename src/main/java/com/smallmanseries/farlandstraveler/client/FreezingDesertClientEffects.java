package com.smallmanseries.farlandstraveler.client;

import com.smallmanseries.farlandstraveler.Config;
import com.smallmanseries.farlandstraveler.FarLandsTraveler;
import com.smallmanseries.farlandstraveler.common.misc.FLTTags;
import com.smallmanseries.farlandstraveler.common.worldgen.FLTBiomes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.TickRateManager;
import net.minecraft.world.entity.player.Inventory;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

/**
 * 真·冻结沙漠。
 * <p>
 * 当开始下雪时，客户端将被冻结，同时随机接收服务端的同步来产生“卡顿”感
 * <p>
 * 实现方式全部在客户端：客户端的 {@code TickRateManager} 是每个 level 一份、公开可写，
 * {@code Minecraft.isLevelRunningNormally()} 就是读取的它，所以本地把它冻结之后粒子引擎、环境音效更新、
 * 世界时间、非玩家实体全部停止——观感就是“整个游戏卡住了”。
 * <p>
 * <b>为什么冻结时玩家还能动</b>：原版 {@code isEntityFrozen} 永远排除玩家，所以玩家自己还能动，
 * 只有世界被冻结。这与原版 {@code /tick freeze} 的表现一致。
 * <p>
 * <b>为什么会“跳变”</b>：冻结期间客户端 {@code ClientLevel.tickTime()} 被跳过，
 * 游戏时间只有收到服务端的 {@code ClientboundSetTimePacket}（{@code MinecraftServer.tickChildren}
 * 里每 20 刻一次的强制同步）时才前进。所以用“游戏时间一次性跳了 2 刻以上”当同步信号，
 * 在那一刻取消冻结 1 刻，让客户端把积压的实体插值/动画推进一步，这时候玩家就会看到跳变。
 * <p>
 * 同步是否成功由 {@code freezing_desert_sync_failure_chance} 决定：失败就继续冻结，
 * 下一次成功时补上的跨度更大。
 * <p>
 * 背包里有 {@link FLTTags.Items#FREEZING_DESERT_PROTECTION} 标签的物品时不冻结、同步也必定成功。
 * 物品检查只在同步时刻做（每秒一次），不用每刻扫描背包。
 */
@EventBusSubscriber(modid = FarLandsTraveler.MODID, value = Dist.CLIENT)
public class FreezingDesertClientEffects {

    // 上一次查询到的游戏时间，-1 表示还没初始化
    private static long lastGameTime = -1L;
    // 正在同步（跳变）
    private static boolean pendingSyncTicks;
    // 当前这次冻结是不是本机制引起的（不去动服务端 /tick freeze 冻住的状态）
    private static boolean frozenByUs;
    // 上次同步时查到的是否“持有护身物品”，一次同步内有效
    private static boolean protectedFromFreeze;

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        ClientLevel level = minecraft.level;
        if (player == null || level == null) {
            resetState(level);
            return;
        }

        TickRateManager manager = level.tickRateManager();

        // 判断是否在冻结沙漠生物群系且正在下雪
        if (!level.getBiome(player.blockPosition()).is(FLTBiomes.FREEZING_DESERT) || !level.isRaining()) {
            releaseFreeze(manager);
            lastGameTime = -1L;
            return;
        }

        // 冻结期间游戏时间只能靠服务端的每秒同步前进，“跳了 2 刻以上”就是一次同步
        long gameTime = level.getGameTime();
        if (lastGameTime < 0L) {
            // 刚进群系：先初始化，顺便判定一次护身物品，免得进来先冻一秒
            lastGameTime = gameTime;
            protectedFromFreeze = hasProtection(player);
        } else {
            boolean synced = gameTime - lastGameTime > 1;
            lastGameTime = gameTime;
            if (synced) {
                // 每秒才检查一次背包，开销可以忽略
                protectedFromFreeze = hasProtection(player);
                if (!protectedFromFreeze && manager.isFrozen()
                        && level.getRandom().nextDouble() >= Config.FREEZING_DESERT_SYNC_FAILURE_CHANCE.getAsDouble()) {
                    pendingSyncTicks = true;
                }
            }
        }

        // 当背包里有特定物品时不冻结
        if (protectedFromFreeze) {
            releaseFreeze(manager);
            return;
        }

        if (pendingSyncTicks) {
            // 同步开始，出现跳变
            releaseFreeze(manager);
        } else if (!manager.isFrozen()) {
            // 其余时间一律冻结
            manager.setFrozen(true);
            frozenByUs = true;
        }
    }

    /**
     * 背包里有没有护身物品
     *
     * @param player 本地玩家
     * @return 任意一格装了这个标签的物品就是 true
     */
    private static boolean hasProtection(LocalPlayer player) {
        Inventory inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            if (inventory.getItem(slot).is(FLTTags.Items.FREEZING_DESERT_PROTECTION)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 解除本机制引起的冻结
     *
     * @param manager 本地刻速率管理器
     */
    private static void releaseFreeze(TickRateManager manager) {
        pendingSyncTicks = false;
        if (frozenByUs) {
            manager.setFrozen(false);
            frozenByUs = false;
        }
    }

    /**
     * 重置状态，用于在世界没了（回主菜单、切维度）时把状态清干净
     *
     * @param level 当前世界，可能为 null
     */
    private static void resetState(ClientLevel level) {
        lastGameTime = -1L;
        if (level != null) {
            releaseFreeze(level.tickRateManager());
        } else {
            pendingSyncTicks = false;
            frozenByUs = false;
        }
    }
}
