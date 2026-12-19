package com.blackmoss.thaumaturgeadditions.item;

import com.blackmoss.thaumaturgeadditions.registry.TACreativeModeTabs;
import thaumcraft.api.items.IScribeTools;
import thaumcraft.common.items.ItemTCBase;

public class RainbowScribingToolsItem extends ItemTCBase implements IScribeTools {
    public RainbowScribingToolsItem() {
        super("rainbow_scribing_tools");
        this.maxStackSize = 1;
        this.setMaxDamage(100);
        this.setHasSubtypes(false);
        this.setCreativeTab(TACreativeModeTabs.THAUMATURGE_ADDITIONS);
    }
}
