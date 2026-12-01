package com.smallmanseries.farlandstraveler.common.misc;

import com.smallmanseries.farlandstraveler.FarLandsTraveler;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class FLTTags {
    public static class Items {
        public static final TagKey<Item> ANVIL_SQUASHABLE = createTag("anvil_squashable"); // 铁砧可以砸到的物品，一般是用于铁砧合成的（比如原始末影核心）
        public static final TagKey<Item> ILLUSION_EFFECT_NO_EFFECT = createTag("illusion_effect_no_effect"); // 手持打上此标签的物品可以与假区块中的方块正常交互
        public static final TagKey<Item> ILLUSION_EFFECT_IMMUNE = createTag("illusion_effect_immune"); // 生物穿戴打上此标签的物品后，将免疫假区块
        public static final TagKey<Item> FREEZING_DESERT_PROTECTION = createTag("freezing_desert_protection"); // 背包里有打上此标签的物品时，客户端不会被冻结沙漠冻结

        private static TagKey<Item> createTag(String name) {
            return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FarLandsTraveler.MODID, name));
        }
    }

    public static class Blocks {
        public static final TagKey<Block> ILLUSION_EFFECT_NO_EFFECT = createTag("illusion_effect_no_effect"); // 打上此标签的方块不受假区块的影响，即使处在假区块中也依然有碰撞、遮挡光照、可以交互

        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(FarLandsTraveler.MODID, name));
        }
    }

    public static class EntityTypes {
        public static final TagKey<EntityType<?>> ILLUSION_EFFECT_IMMUNE = createTag("illusion_effect_immune"); // 打上此标签的实体免疫假区块。用于边境之地原生生物

        private static TagKey<EntityType<?>> createTag(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(FarLandsTraveler.MODID, name));
        }
    }

    public static class Biomes {
        public static final TagKey<Biome> HAS_STRUCTURE_AV_NORMAL = createTag("has_structure/abandoned_village/normal");
        public static final TagKey<Biome> HAS_STRUCTURE_EB_INDEV_COBBLESTONE = createTag("has_structure/explorer_base/indev_cobblestone");
        public static final TagKey<Biome> HAS_STRUCTURE_EB_INDEV_WOOD = createTag("has_structure/explorer_base/indev_wood");
        public static final TagKey<Biome> HAS_STRUCTURE_FLYING_HOUSE = createTag("has_structure/flying_house");
        public static final TagKey<Biome> HAS_STRUCTURE_HEROBRINE_CONSTRUCTIONS = createTag("has_structure/herobrine_constructions");
        public static final TagKey<Biome> HAS_STRUCTURE_BRICK_PYRAMID = createTag("has_structure/brick_pyramid");
        public static final TagKey<Biome> HAS_STRUCTURE_NETHER_TOWER = createTag("has_structure/nether_tower");
        public static final TagKey<Biome> SPAWNS_PRIMITIVE_ENDERMAN = createTag("spawns_primitive_enderman");
        public static final TagKey<Biome> IS_FAR_LANDS_EDGE = createTag("is_far_lands_edge");
        public static final TagKey<Biome> IS_FAR_LANDS = createTag("is_far_lands");

        private static TagKey<Biome> createTag(String name) {
            return TagKey.create(Registries.BIOME, Identifier.fromNamespaceAndPath(FarLandsTraveler.MODID, name));
        }
    }
}
