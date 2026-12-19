package com.blackmoss.thaumaturgeadditions.client.tint;

import java.awt.Color;

import net.minecraft.item.ItemStack;

public final class RainbowTintSource {
    private static final long CycleTicks = 8_000L;

    public static int getColor(ItemStack stack, int tintIndex) {
        if (tintIndex == 0 || stack == null || stack.isEmpty()) {
            return -1;
        }
        long time = System.currentTimeMillis() + stack.getItem().hashCode() * 37L;
        float hue = (float) (time % CycleTicks) / CycleTicks;
        return Color.HSBtoRGB(hue, 1.0F, 1.0F);
    }
}
