package com.blackmoss.thaumaturgeadditions.registry;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;

public final class TACreativeModeTabs {
    public static final CreativeTabs THAUMATURGE_ADDITIONS = new CreativeTabs("thaumaturgeadditions") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(TAItems.VOID_TRAVELLER_BOOTS);
        }

        @Override
        public String getTranslationKey() {
            return "item_group." + this.getTabLabel();
        }
    };
}
