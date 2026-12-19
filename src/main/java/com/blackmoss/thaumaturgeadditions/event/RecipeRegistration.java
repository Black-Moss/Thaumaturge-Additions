package com.blackmoss.thaumaturgeadditions.event;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.recipe.VoidTravellerBootsDyeRecipe;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = ThaumaturgeAdditions.MODID)
public final class RecipeRegistration {
    @SubscribeEvent
    public static void onRegisterRecipes(RegistryEvent.Register<IRecipe> event) {
        VoidTravellerBootsDyeRecipe.INSTANCE.setRegistryName(
                new ResourceLocation(ThaumaturgeAdditions.MODID, "void_traveller_boots_dyed"));
        event.getRegistry().register(VoidTravellerBootsDyeRecipe.INSTANCE);
    }
}
