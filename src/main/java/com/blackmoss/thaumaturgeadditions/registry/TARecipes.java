package com.blackmoss.thaumaturgeadditions.registry;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.api.crafting.InfusionRecipe;
import thaumcraft.api.crafting.ShapelessArcaneRecipe;
import thaumcraft.api.items.ItemsTC;

public final class TARecipes {
    public static void register() {
        ResourceLocation arcaneId = ThaumaturgeAdditions.rl("void_brain_jar_arcane");
        ThaumcraftApi.addArcaneCraftingRecipe(arcaneId,
                new ShapelessArcaneRecipe(arcaneId,
                        "WARDEDJARS",
                        50,
                        new AspectList().add(Aspect.ENTROPY, 1),
                        new ItemStack(TABlocks.VOID_BRAIN_JAR), new Object[]{new ItemStack(BlocksTC.jarBrain)}));

        ThaumcraftApi.addInfusionCraftingRecipe(ThaumaturgeAdditions.rl("void_brain_jar_infusion"),
                new InfusionRecipe("WARDEDJARS", new ItemStack(TABlocks.VOID_BRAIN_JAR), 2,
                        new AspectList()
                                .add(Aspect.MIND, 25)
                                .add(Aspect.SENSES, 25)
                                .add(Aspect.UNDEAD, 25),
                        new ItemStack(BlocksTC.jarVoid), ItemsTC.brain, Items.SPIDER_EYE,
                        Items.WATER_BUCKET, Items.SPIDER_EYE));
    }
}
