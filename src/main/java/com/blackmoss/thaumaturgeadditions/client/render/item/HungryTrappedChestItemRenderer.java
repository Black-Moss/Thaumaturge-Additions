package com.blackmoss.thaumaturgeadditions.client.render.item;

import com.blackmoss.thaumaturgeadditions.client.render.blockentity.HungryTrappedChestRenderer;
import net.minecraft.block.BlockChest;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityChest;

public final class HungryTrappedChestItemRenderer extends TileEntityItemStackRenderer {
    private final HungryTrappedChestRenderer chestRenderer = new HungryTrappedChestRenderer();
    private final TileEntityChest dummyChest = new TileEntityChest(BlockChest.Type.TRAP);

    @Override
    public void renderByItem(ItemStack stack, float partialTicks) {
        this.chestRenderer.render(this.dummyChest, 0.0D, 0.0D, 0.0D, partialTicks, -1, 1.0F);
    }
}
