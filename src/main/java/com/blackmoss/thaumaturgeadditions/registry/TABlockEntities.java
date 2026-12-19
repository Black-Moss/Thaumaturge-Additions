package com.blackmoss.thaumaturgeadditions.registry;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.block.HungryTrappedChestBlockEntity;
import com.blackmoss.thaumaturgeadditions.block.VoidBrainJarBlockEntity;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class TABlockEntities {
    public static void register() {
        GameRegistry.registerTileEntity(VoidBrainJarBlockEntity.class,
                ThaumaturgeAdditions.id("void_brain_jar"));
        GameRegistry.registerTileEntity(HungryTrappedChestBlockEntity.class,
                ThaumaturgeAdditions.id("hungry_trapped_chest"));
    }
}
