package com.blackmoss.thaumaturgeadditions.proxy;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.block.HungryTrappedChestBlockEntity;
import com.blackmoss.thaumaturgeadditions.block.VoidBrainJarBlockEntity;
import com.blackmoss.thaumaturgeadditions.client.render.blockentity.HungryChestDoubleRenderer;
import com.blackmoss.thaumaturgeadditions.client.render.blockentity.HungryTrappedChestRenderer;
import com.blackmoss.thaumaturgeadditions.client.render.blockentity.VoidBrainJarRenderer;
import com.blackmoss.thaumaturgeadditions.client.render.item.HungryTrappedChestItemRenderer;
import com.blackmoss.thaumaturgeadditions.client.tint.RainbowTintSource;
import com.blackmoss.thaumaturgeadditions.item.VoidTravellerBootsItem;
import com.blackmoss.thaumaturgeadditions.registry.TAItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import thaumcraft.common.tiles.devices.TileHungryChest;

public class ClientProxy extends CommonProxy {
    @Override
    public void preInit(FMLPreInitializationEvent event) {
        super.preInit(event);
        ClientRegistry.bindTileEntitySpecialRenderer(VoidBrainJarBlockEntity.class, new VoidBrainJarRenderer());
        ClientRegistry.bindTileEntitySpecialRenderer(HungryTrappedChestBlockEntity.class,
                new HungryTrappedChestRenderer());
    }

    @Override
    public void onItemsRegistered() {
        ModelLoader.setCustomModelResourceLocation(TAItems.VOID_TRAVELLER_BOOTS, 0,
                new ModelResourceLocation(ThaumaturgeAdditions.id("void_traveller_boots"), "inventory"));
        ModelLoader.setCustomModelResourceLocation(TAItems.VOID_BRAIN_JAR, 0,
                new ModelResourceLocation(ThaumaturgeAdditions.id("void_brain_jar"), "inventory"));
        ModelLoader.setCustomModelResourceLocation(TAItems.RAINBOW_SCRIBING_TOOLS, 0,
                new ModelResourceLocation(ThaumaturgeAdditions.id("rainbow_scribing_tools"), "inventory"));
        ModelLoader.setCustomModelResourceLocation(TAItems.HUNGRY_TRAPPED_CHEST, 0,
                new ModelResourceLocation(ThaumaturgeAdditions.id("hungry_trapped_chest"), "inventory"));

        TAItems.HUNGRY_TRAPPED_CHEST.setTileEntityItemStackRenderer(new HungryTrappedChestItemRenderer());
    }

    @Override
    public void init(FMLInitializationEvent event) {
        super.init(event);
        ClientRegistry.bindTileEntitySpecialRenderer(TileHungryChest.class, new HungryChestDoubleRenderer());
        Item boots = TAItems.VOID_TRAVELLER_BOOTS;
        Minecraft.getMinecraft().getItemColors().registerItemColorHandler((stack, tintIndex) -> {
            if (tintIndex == 1) {
                return ((VoidTravellerBootsItem) stack.getItem()).getColor(stack);
            }
            return -1;
        }, boots);
        Minecraft.getMinecraft().getItemColors().registerItemColorHandler(
                RainbowTintSource::getColor,
                TAItems.RAINBOW_SCRIBING_TOOLS);
    }
}
