package com.blackmoss.thaumaturgeadditions.proxy;

import com.blackmoss.thaumaturgeadditions.config.ThaumaturgeAdditionsServerConfig;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy implements IProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        ThaumaturgeAdditionsServerConfig.load(event);
    }

    @Override
    public void init(FMLInitializationEvent event) {
    }
}
