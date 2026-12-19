package com.blackmoss.thaumaturgeadditions.client.render.blockentity;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import thaumcraft.common.blocks.devices.BlockHungryChest;
import thaumcraft.common.tiles.devices.TileHungryChest;

public final class HungryChestDoubleRenderer extends TileEntitySpecialRenderer<TileHungryChest> {
    private static final ResourceLocation TEXTURE_SINGLE =
            new ResourceLocation("thaumcraft", "textures/models/chesthungry.png");
    private static final ResourceLocation TEXTURE_LEFT =
            ThaumaturgeAdditions.rl("textures/entity/chest/hungry_left.png");
    private static final ResourceLocation TEXTURE_RIGHT =
            ThaumaturgeAdditions.rl("textures/entity/chest/hungry_right.png");

    private final ModelChest simpleChest = new ModelChest();
    private final HungryChestHalfModel leftChest = new HungryChestHalfModel(true);
    private final HungryChestHalfModel rightChest = new HungryChestHalfModel(false);

    @Override
    public void render(
            TileHungryChest chest,
            double x, double y, double z,
            float partialTicks,
            int destroyStage,
            float alpha) {
        if (chest == null) {
            return;
        }

        GlStateManager.enableDepth();
        GlStateManager.depthFunc(515);
        GlStateManager.depthMask(true);

        int rotation = 0;
        if (chest.hasWorld()) {
            IBlockState state = chest.getWorld().getBlockState(chest.getPos());
            if (state.getBlock() instanceof BlockHungryChest) {
                rotation = rotationFor(state.getValue(BlockHungryChest.FACING));
            }
            chest.checkForAdjacentChests();
        }

        if (chest.adjacentChestZNeg != null || chest.adjacentChestXNeg != null) {
            return;
        }

        boolean doubleChest = chest.adjacentChestXPos != null || chest.adjacentChestZPos != null;

        if (destroyStage >= 0) {
            this.bindChestTexture(DESTROY_STAGES[destroyStage]);
            GlStateManager.matrixMode(5890);
            GlStateManager.pushMatrix();
            GlStateManager.scale(8.0F, 4.0F, 1.0F);
            GlStateManager.translate(0.0625F, 0.0625F, 0.0625F);
            GlStateManager.matrixMode(5888);
        } else if (!doubleChest) {
            this.bindChestTexture(TEXTURE_SINGLE);
        }

        GlStateManager.pushMatrix();
        GlStateManager.enableRescaleNormal();
        if (destroyStage < 0) {
            GlStateManager.color(1.0F, 1.0F, 1.0F, alpha);
        }
        GlStateManager.translate((float) x, (float) y + 1.0F, (float) z + 1.0F);
        GlStateManager.scale(1.0F, -1.0F, -1.0F);
        GlStateManager.translate(0.5F, 0.5F, 0.5F);

        if (rotation == 180 && chest.adjacentChestXPos != null) {
            GlStateManager.translate(1.0F, 0.0F, 0.0F);
        }
        if (rotation == -90 && chest.adjacentChestZPos != null) {
            GlStateManager.translate(0.0F, 0.0F, -1.0F);
        }

        GlStateManager.rotate((float) rotation, 0.0F, 1.0F, 0.0F);
        GlStateManager.translate(-0.5F, -0.5F, -0.5F);

        float lidAngle = getLidAngle(chest, partialTicks);

        if (doubleChest) {
            if (destroyStage < 0) {
                this.bindChestTexture(TEXTURE_LEFT);
            }
            this.leftChest.chestLid.rotateAngleX = lidAngle;
            this.leftChest.renderAll();

            if (destroyStage < 0) {
                this.bindChestTexture(TEXTURE_RIGHT);
            }
            this.rightChest.chestLid.rotateAngleX = lidAngle;
            this.rightChest.renderAll();
        } else {
            this.simpleChest.chestLid.rotateAngleX = lidAngle;
            this.simpleChest.renderAll();
        }

        GlStateManager.disableRescaleNormal();
        GlStateManager.popMatrix();
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);

        if (destroyStage >= 0) {
            GlStateManager.matrixMode(5890);
            GlStateManager.popMatrix();
            GlStateManager.matrixMode(5888);
        }
    }

    private static float getLidAngle(TileEntityChest chest, float partialTicks) {
        float f = chest.prevLidAngle + (chest.lidAngle - chest.prevLidAngle) * partialTicks;
        if (chest.adjacentChestZNeg != null) {
            float f1 = chest.adjacentChestZNeg.prevLidAngle
                    + (chest.adjacentChestZNeg.lidAngle - chest.adjacentChestZNeg.prevLidAngle) * partialTicks;
            if (f1 > f) {
                f = f1;
            }
        }
        if (chest.adjacentChestXNeg != null) {
            float f2 = chest.adjacentChestXNeg.prevLidAngle
                    + (chest.adjacentChestXNeg.lidAngle - chest.adjacentChestXNeg.prevLidAngle) * partialTicks;
            if (f2 > f) {
                f = f2;
            }
        }
        f = 1.0F - f;
        f = 1.0F - f * f * f;
        return -(f * ((float) Math.PI / 2.0F));
    }

    private static int rotationFor(EnumFacing facing) {
        if (facing == null) {
            return 0;
        }
        return switch (facing) {
            case NORTH -> 180;
            case WEST -> 90;
            case EAST -> -90;
            default -> 0;
        };
    }

    private void bindChestTexture(ResourceLocation texture) {
        Minecraft.getMinecraft().getTextureManager().bindTexture(texture);
    }
}
