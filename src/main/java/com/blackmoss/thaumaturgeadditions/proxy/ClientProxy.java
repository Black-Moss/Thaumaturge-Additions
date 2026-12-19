package com.blackmoss.thaumaturgeadditions.proxy;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.registry.TAItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class ClientProxy implements IProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        Item boots = TAItems.VOID_TRAVELLER_BOOTS;
        ModelLoader.setCustomModelResourceLocation(boots, 0,
                new ModelResourceLocation(ThaumaturgeAdditions.id("void_traveller_boots"), "inventory"));
    }
}
