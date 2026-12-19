package com.blackmoss.thaumaturgeadditions;

import com.blackmoss.thaumaturgeadditions.proxy.IProxy;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(
        modid = ThaumaturgeAdditions.MODID,
        name = ThaumaturgeAdditions.MOD_NAME,
        version = ThaumaturgeAdditions.VERSION,
        guiFactory = "com.blackmoss.thaumaturgeadditions.client.gui.ThaumaturgeAdditionsGuiFactory")
public class ThaumaturgeAdditions {
    public static final String MODID = "thaumaturgeadditions";
    public static final String MOD_NAME = "Thaumaturge Additions";
    public static final String VERSION = "1.2.5";
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    @SidedProxy(modId = ThaumaturgeAdditions.MODID,
            clientSide = "com.blackmoss.thaumaturgeadditions.proxy.ClientProxy",
            serverSide = "com.blackmoss.thaumaturgeadditions.proxy.CommonProxy")
    public static IProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
    }

    public static String id(String path) {
        return "%s:%s".formatted(MODID, path);
    }

    public static ResourceLocation rl(String path) {
        return new ResourceLocation(MODID, path);
    }
}
