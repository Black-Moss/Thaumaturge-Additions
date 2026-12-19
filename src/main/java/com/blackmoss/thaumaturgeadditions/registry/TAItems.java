package com.blackmoss.thaumaturgeadditions.registry;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.item.VoidTravellerBootsItem;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = ThaumaturgeAdditions.MODID)
public final class TAItems {
    public static final ItemBlock VOID_BRAIN_JAR = (ItemBlock) new ItemBlock(TABlocks.VOID_BRAIN_JAR)
            .setRegistryName(ThaumaturgeAdditions.MODID, "void_brain_jar");
    public static final ItemBlock HUNGRY_TRAPPED_CHEST = (ItemBlock) new ItemBlock(TABlocks.HUNGRY_TRAPPED_CHEST)
            .setRegistryName(ThaumaturgeAdditions.MODID, "hungry_trapped_chest");

    public static final VoidTravellerBootsItem VOID_TRAVELLER_BOOTS = (VoidTravellerBootsItem) new VoidTravellerBootsItem()
            .setRegistryName("void_traveller_boots")
            .setTranslationKey(ThaumaturgeAdditions.MODID + ".void_traveller_boots");

    public static final Item RAINBOW_SCRIBING_TOOLS = new Item()
            .setRegistryName(ThaumaturgeAdditions.MODID, "rainbow_scribing_tools")
            .setTranslationKey(ThaumaturgeAdditions.MODID + ".rainbow_scribing_tools")
            .setMaxStackSize(1)
            .setMaxDamage(100)
            .setCreativeTab(CreativeTabs.TOOLS);

    @SubscribeEvent
    public static void onRegisterItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(VOID_TRAVELLER_BOOTS);
        event.getRegistry().register(VOID_BRAIN_JAR);
        event.getRegistry().register(HUNGRY_TRAPPED_CHEST);
        event.getRegistry().register(RAINBOW_SCRIBING_TOOLS);
        ThaumaturgeAdditions.proxy.onItemsRegistered();
    }
}
