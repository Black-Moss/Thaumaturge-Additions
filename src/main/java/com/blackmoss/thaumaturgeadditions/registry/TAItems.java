package com.blackmoss.thaumaturgeadditions.registry;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.item.VoidTravellerBootsItem;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = ThaumaturgeAdditions.MODID)
public final class TAItems {

    public static final VoidTravellerBootsItem VOID_TRAVELLER_BOOTS = new VoidTravellerBootsItem("void_traveller_boots");

    @SubscribeEvent
    public static void onRegisterItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(VOID_TRAVELLER_BOOTS);
    }
}
