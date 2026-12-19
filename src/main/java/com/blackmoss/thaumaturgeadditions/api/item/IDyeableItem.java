package com.blackmoss.thaumaturgeadditions.api.item;

import net.minecraft.item.ItemStack;

public interface IDyeableItem {
    int getDyedColor(ItemStack stack);

    void setDyedColor(ItemStack stack, int color);

    int getDefaultDyedColorForMeta(int meta);
}
