package com.blackmoss.thaumaturgeadditions.client.render.blockentity;

import com.blackmoss.thaumaturgeadditions.block.VoidBrainJarBlockEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import thaumcraft.client.renderers.models.block.ModelBrain;
import thaumcraft.client.renderers.models.block.ModelJar;

public final class VoidBrainJarRenderer extends TileEntitySpecialRenderer<VoidBrainJarBlockEntity> {
    private static final ResourceLocation TEXTURE_BRAIN =
            new ResourceLocation("thaumcraft", "textures/models/brain2.png");
    private static final ResourceLocation TEXTURE_BRINE =
            new ResourceLocation("thaumcraft", "textures/models/jarbrine.png");

    private final ModelJar jar = new ModelJar();
    private final ModelBrain brain = new ModelBrain();

    @Override
    public void render(VoidBrainJarBlockEntity tileEntity, double x, double y, double z, float partialTicks,
                       int destroyStage, float alpha) {
        if (tileEntity == null) {
            return;
        }

        float bob = MathHelper.sin(Minecraft.getMinecraft().player.ticksExisted / 14.0F) * 0.03F + 0.03F;
        float rotationDelta = tileEntity.rotation - tileEntity.rotationB;
        while (rotationDelta >= (float) Math.PI) {
            rotationDelta -= (float) (Math.PI * 2.0D);
        }
        while (rotationDelta < -(float) Math.PI) {
            rotationDelta += (float) (Math.PI * 2.0D);
        }
        float rotation = tileEntity.rotationB + rotationDelta * partialTicks;

        GlStateManager.pushMatrix();
        GlStateManager.disableCull();
        GlStateManager.translate((float) x + 0.5F, (float) y + 0.01F, (float) z + 0.5F);
        GlStateManager.rotate(180.0F, 1.0F, 0.0F, 0.0F);
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);

        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, -0.8F + bob, 0.0F);
        GlStateManager.rotate(rotation * 180.0F / (float) Math.PI, 0.0F, 1.0F, 0.0F);
        GlStateManager.rotate(-90.0F, 0.0F, 1.0F, 0.0F);
        bindTexture(TEXTURE_BRAIN);
        GlStateManager.scale(0.4F, 0.4F, 0.4F);
        brain.render();
        GlStateManager.popMatrix();

        GlStateManager.pushMatrix();
        bindTexture(TEXTURE_BRINE);
        jar.renderBrine();
        GlStateManager.popMatrix();

        GlStateManager.popMatrix();
        GlStateManager.enableCull();
    }
}
