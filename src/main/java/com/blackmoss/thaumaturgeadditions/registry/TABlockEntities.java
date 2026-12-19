package com.blackmoss.thaumaturgeadditions.registry;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.block.VoidBrainJarBlockEntity;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class TABlockEntities {
    public static void register() {
        GameRegistry.registerTileEntity(VoidBrainJarBlockEntity.class,
                ThaumaturgeAdditions.id("void_brain_jar"));
    }
}
