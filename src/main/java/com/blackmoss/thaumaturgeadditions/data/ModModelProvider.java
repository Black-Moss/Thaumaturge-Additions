package com.blackmoss.thaumaturgeadditions.data;

import com.blackmoss.lazycat.model.LazyCatModelProvider;
import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.registry.TABlocks;
import com.blackmoss.thaumaturgeadditions.registry.TAItems;
import net.minecraft.data.PackOutput;

public final class ModModelProvider extends LazyCatModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, ThaumaturgeAdditions.MODID);
    }

    @Override
    protected void addModels() {
        itemFlat(TAItems.SOPHISTICATED_BACKPACKS_ARCANE_CHARGER_UPGRADE.get());
        itemFlat(TAItems.SOPHISTICATED_BACKPACKS_ARCANE_WORKBENCH_UPGRADE.get());
        itemFlat(TAItems.TRAVELERS_BACKPACK_ARCANE_CHARGER_UPGRADE.get());
        itemFlat(TAItems.TRAVELERS_BACKPACK_ARCANE_WORKBENCH_UPGRADE.get());

        itemTwoLayered(TAItems.RAINBOW_SCRIBING_TOOLS.get(),
                getItemModelId(TAItems.RAINBOW_SCRIBING_TOOLS.get()),
                ThaumaturgeAdditions.id("item/rainbow_scribing_tools_overlay"));
        itemTwoLayered(TAItems.VOID_TRAVELLER_BOOTS.get(),
                getItemModelId(TAItems.VOID_TRAVELLER_BOOTS.get()),
                ThaumaturgeAdditions.id("item/void_traveller_boots_overlay"));
        itemTwoLayered(TAItems.ASPECT_BANNER_PATTERN.get(),
                ThaumaturgeAdditions.id("item/aspect_banner_pattern"),
                ThaumaturgeAdditions.id("item/aspect_banner_pattern_overlay"));

        blockBlockState(TABlocks.EVERBURNING_URN.get());
        blockItemModel(TABlocks.EVERBURNING_URN.get());
    }
}
