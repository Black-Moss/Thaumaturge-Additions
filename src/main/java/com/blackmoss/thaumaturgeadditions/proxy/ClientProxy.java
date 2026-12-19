package com.blackmoss.thaumaturgeadditions.proxy;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.item.VoidTravellerBootsItem;
import com.blackmoss.thaumaturgeadditions.registry.TAItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class ClientProxy extends CommonProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        super.preInit(event);
        Item boots = TAItems.VOID_TRAVELLER_BOOTS;
        ModelLoader.setCustomModelResourceLocation(boots, 0,
                new ModelResourceLocation(ThaumaturgeAdditions.id("void_traveller_boots"), "inventory"));
    }

    @Override
    public void init(FMLInitializationEvent event) {
        Item boots = TAItems.VOID_TRAVELLER_BOOTS;
        Minecraft.getMinecraft().getItemColors().registerItemColorHandler((stack, tintIndex) -> {
            if (tintIndex == 1) {
                return ((VoidTravellerBootsItem) stack.getItem()).getColor(stack);
            }
            return -1;
        }, boots);
    }
}
