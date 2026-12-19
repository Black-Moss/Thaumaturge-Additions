package com.blackmoss.thaumaturgeadditions.registry;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.block.VoidBrainJarBlock;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = ThaumaturgeAdditions.MODID)
public final class TABlocks {
    public static final VoidBrainJarBlock VOID_BRAIN_JAR = new VoidBrainJarBlock();

    @SubscribeEvent
    public static void onRegisterBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().register(VOID_BRAIN_JAR);
    }
}
