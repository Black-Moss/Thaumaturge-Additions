package com.blackmoss.thaumaturgeadditions.registry;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.api.crafting.InfusionRecipe;
import thaumcraft.api.crafting.ShapedArcaneRecipe;
import thaumcraft.api.crafting.ShapelessArcaneRecipe;
import thaumcraft.api.items.ItemsTC;

@Mod.EventBusSubscriber(modid = ThaumaturgeAdditions.MODID)
public final class TARecipes {
    @SubscribeEvent
    public static void onRegisterRecipes(RegistryEvent.Register<IRecipe> event) {
        ResourceLocation id = ThaumaturgeAdditions.rl("rainbow_scribing_tools_alt");
        ShapelessOreRecipe recipe = new ShapelessOreRecipe(id,
                new ItemStack(TAItems.RAINBOW_SCRIBING_TOOLS),
                new ItemStack(TAItems.RAINBOW_SCRIBING_TOOLS), "dye");
        recipe.setRegistryName(id);
        event.getRegistry().register(recipe);
    }

    public static void register() {
        ResourceLocation arcaneId = ThaumaturgeAdditions.rl("arcane_workbench/void_brain_jar");
        ThaumcraftApi.addArcaneCraftingRecipe(arcaneId,
                new ShapelessArcaneRecipe(arcaneId,
                        "WARDEDJARS",
                        50,
                        new AspectList().add(Aspect.ENTROPY, 1),
                        new ItemStack(TABlocks.VOID_BRAIN_JAR), new Object[]{new ItemStack(BlocksTC.jarBrain)}));

        ResourceLocation hungryTrappedChestShapelessId = ThaumaturgeAdditions.rl("arcane_workbench/hungry_trapped_chest_shapeless");
        ThaumcraftApi.addArcaneCraftingRecipe(hungryTrappedChestShapelessId,
                new ShapelessArcaneRecipe(hungryTrappedChestShapelessId,
                        "HUNGRYTRAPPEDCHEST",
                        10,
                        new AspectList(),
                        new ItemStack(TABlocks.HUNGRY_TRAPPED_CHEST),
                        new Object[]{new ItemStack(BlocksTC.hungryChest), new ItemStack(Blocks.TRIPWIRE_HOOK)}));

        ResourceLocation hungryTrappedChestShapedId = ThaumaturgeAdditions.rl("arcane_workbench/hungry_trapped_chest_shaped");
        ThaumcraftApi.addArcaneCraftingRecipe(hungryTrappedChestShapedId,
                new ShapedArcaneRecipe(hungryTrappedChestShapedId,
                        "HUNGRYTRAPPEDCHEST",
                        25,
                        new AspectList(),
                        new ItemStack(TABlocks.HUNGRY_TRAPPED_CHEST),
                        "PTP",
                        "PHP",
                        "PPP",
                        'P', new ItemStack(BlocksTC.plankGreatwood),
                        'T', "trapdoorWood",
                        'H', new ItemStack(Blocks.TRIPWIRE_HOOK)));

        ThaumcraftApi.addInfusionCraftingRecipe(ThaumaturgeAdditions.rl("infusion/void_brain_jar"),
                new InfusionRecipe("WARDEDJARS", new ItemStack(TABlocks.VOID_BRAIN_JAR), 2,
                        new AspectList()
                                .add(Aspect.MIND, 25)
                                .add(Aspect.SENSES, 25)
                                .add(Aspect.UNDEAD, 25),
                        new ItemStack(BlocksTC.jarVoid), ItemsTC.brain, Items.SPIDER_EYE,
                        Items.WATER_BUCKET, Items.SPIDER_EYE));

        ThaumcraftApi.addInfusionCraftingRecipe(ThaumaturgeAdditions.rl("infusion/void_traveller_boots"),
                new InfusionRecipe("VOIDTRAVELLERBOOTS", new ItemStack(TAItems.VOID_TRAVELLER_BOOTS), 6,
                        new AspectList()
                                .add(Aspect.METAL, 25)
                                .add(Aspect.WATER, 25)
                                .add(Aspect.VOID, 30)
                                .add(Aspect.CRAFT, 25)
                                .add(Aspect.ELDRITCH, 25)
                                .add(Aspect.FLIGHT, 50)
                                .add(Aspect.MOTION, 50),
                        new ItemStack(ItemsTC.voidBoots),
                        new ItemStack(ItemsTC.travellerBoots),
                        "plateVoid",
                        "plateVoid",
                        new ItemStack(ItemsTC.salisMundus),
                        new ItemStack(ItemsTC.fabric),
                        "leather"));

        ResourceLocation rainbowId = ThaumaturgeAdditions.rl("infusion/rainbow_scribing_tools");
        ThaumcraftApi.addInfusionCraftingRecipe(rainbowId,
                new InfusionRecipe("RAINBOWSCRIBINGTOOLS", new ItemStack(TAItems.RAINBOW_SCRIBING_TOOLS), 2,
                        new AspectList()
                                .add(Aspect.CRAFT, 25)
                                .add(Aspect.ORDER, 25),
                        new ItemStack(ItemsTC.scribingTools),
                        "dyeBlack",
                        "dyeRed",
                        "dyeGreen",
                        "dyeBrown",
                        "dyeBlue",
                        "dyePurple",
                        "dyeCyan",
                        "dyeLightGray",
                        "dyeGray",
                        "dyePink",
                        "dyeLime",
                        "dyeYellow",
                        "dyeLightBlue",
                        "dyeMagenta",
                        "dyeOrange",
                        "dyeWhite"));
    }
}
