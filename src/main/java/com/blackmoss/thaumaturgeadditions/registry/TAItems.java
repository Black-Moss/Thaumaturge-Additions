package com.blackmoss.thaumaturgeadditions.registry;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.item.VoidTravellerBootsItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = ThaumaturgeAdditions.MODID)
public final class TAItems {
    public static final VoidTravellerBootsItem VOID_TRAVELLER_BOOTS = new VoidTravellerBootsItem("void_traveller_boots");
    public static final ItemBlock VOID_BRAIN_JAR = createVoidBrainJarItem();

    private static ItemBlock createVoidBrainJarItem() {
        ItemBlock item = new ItemBlock(TABlocks.VOID_BRAIN_JAR);
        item.setRegistryName(ThaumaturgeAdditions.MODID, "void_brain_jar");
        return item;
    }

    @SubscribeEvent
    public static void onRegisterItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(VOID_TRAVELLER_BOOTS);
        event.getRegistry().register(VOID_BRAIN_JAR);
        ThaumaturgeAdditions.proxy.onItemsRegistered();
    }
}
