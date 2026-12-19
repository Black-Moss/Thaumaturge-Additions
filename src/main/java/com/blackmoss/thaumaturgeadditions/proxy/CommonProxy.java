package com.blackmoss.thaumaturgeadditions.proxy;

import com.blackmoss.thaumaturgeadditions.config.ThaumaturgeAdditionsServerConfig;
import com.blackmoss.thaumaturgeadditions.registry.TABlockEntities;
import com.blackmoss.thaumaturgeadditions.registry.TAFocusEffects;
import com.blackmoss.thaumaturgeadditions.registry.TARecipes;
import com.blackmoss.thaumaturgeadditions.registry.TAResearch;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy implements IProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        ThaumaturgeAdditionsServerConfig.load(event);
        TABlockEntities.register();
    }

    @Override
    public void init(FMLInitializationEvent event) {
        TAFocusEffects.register();
        TARecipes.register();
        TAResearch.register();
    }
}
