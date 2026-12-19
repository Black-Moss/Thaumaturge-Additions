package com.blackmoss.thaumaturgeadditions.recipe;

import com.blackmoss.thaumaturgeadditions.api.item.IDyeableItem;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.RecipesArmorDyes;
import net.minecraft.world.World;
import net.minecraftforge.oredict.DyeUtils;

import java.util.ArrayList;
import java.util.List;

public final class VoidTravellerBootsDyeRecipe extends RecipesArmorDyes {
    public static final VoidTravellerBootsDyeRecipe INSTANCE = new VoidTravellerBootsDyeRecipe();

    @Override
    public boolean matches(InventoryCrafting inv, World worldIn) {
        boolean hasItem = false;
        boolean hasDye = false;
        for (int i = 0; i < Math.min(inv.getSizeInventory(), 9); ++i) {
            ItemStack stack = inv.getStackInSlot(i);
            if (stack == null || stack.isEmpty()) {
                continue;
            }
            if (stack.getItem() instanceof IDyeableItem) {
                if (hasItem) {
                    return false;
                }
                hasItem = true;
            } else if (DyeUtils.isDye(stack)) {
                hasDye = true;
            } else {
                return false;
            }
        }
        return hasItem && hasDye;
    }

    @Override
    public ItemStack getCraftingResult(InventoryCrafting inv) {
        ItemStack toDye = ItemStack.EMPTY;
        List<ItemStack> dyes = new ArrayList<>();
        for (int i = 0; i < Math.min(inv.getSizeInventory(), 9); ++i) {
            ItemStack stack = inv.getStackInSlot(i);
            if (stack == null || stack.isEmpty()) {
                continue;
            }
            if (stack.getItem() instanceof IDyeableItem) {
                if (!toDye.isEmpty()) {
                    return ItemStack.EMPTY;
                }
                toDye = stack;
            } else if (DyeUtils.isDye(stack)) {
                dyes.add(stack);
            } else {
                return ItemStack.EMPTY;
            }
        }
        if (toDye.isEmpty() || dyes.isEmpty()) {
            return ItemStack.EMPTY;
        }
        ItemStack result = toDye.copy();
        result.setCount(1);
        IDyeableItem item = (IDyeableItem) result.getItem();
        int oldColor = item.getDyedColor(result);
        float[] components = new float[]{
                (oldColor >> 16 & 0xFF) / 255.0F,
                (oldColor >> 8 & 0xFF) / 255.0F,
                (oldColor & 0xFF) / 255.0F
        };
        float max = Math.max(components[0], Math.max(components[1], components[2]));
        for (ItemStack dye : dyes) {
            EnumDyeColor dyeColorEnum = DyeUtils.colorFromStack(dye).orElse(null);
            if (dyeColorEnum == null) {
                continue;
            }
            float[] dyeColor = dyeColorEnum.getColorComponentValues();
            components[0] += dyeColor[0];
            components[1] += dyeColor[1];
            components[2] += dyeColor[2];
            max += Math.max(dyeColor[0], Math.max(dyeColor[1], dyeColor[2]));
        }
        int divisor = dyes.size() + 1;
        float avgMax = max / divisor;
        components[0] /= divisor;
        components[1] /= divisor;
        components[2] /= divisor;
        float currentMax = Math.max(components[0], Math.max(components[1], components[2]));
        float gain = currentMax > 0.0F ? avgMax / currentMax : 1.0F;
        components[0] *= gain;
        components[1] *= gain;
        components[2] *= gain;
        int newColor = ((int) (components[0] * 255) << 16)
                | ((int) (components[1] * 255) << 8)
                | (int) (components[2] * 255);
        item.setDyedColor(result, newColor);
        return result;
    }

    @Override
    public boolean isDynamic() {
        return true;
    }
}
