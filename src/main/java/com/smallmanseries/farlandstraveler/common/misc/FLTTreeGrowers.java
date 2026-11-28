package com.smallmanseries.farlandstraveler.common.misc;

import com.smallmanseries.farlandstraveler.data.resources.feature.FLTConfiguredFeatures;
import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class FLTTreeGrowers {

    // 远古树
    public static final TreeGrower ANCIENT = new TreeGrower(
            "ancient",
            Optional.empty(),
            Optional.of(FLTConfiguredFeatures.ANCIENT_TREE),
            Optional.empty()
    );
}
