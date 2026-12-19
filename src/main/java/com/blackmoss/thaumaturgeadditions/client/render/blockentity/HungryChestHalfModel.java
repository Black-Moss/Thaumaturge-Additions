package com.blackmoss.thaumaturgeadditions.client.render.blockentity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public final class HungryChestHalfModel extends ModelBase {
    public final ModelRenderer chestLid;
    public final ModelRenderer chestBelow;
    public final ModelRenderer chestKnob;

    public HungryChestHalfModel(boolean leftHalf) {
        this.textureWidth = 64;
        this.textureHeight = 64;

        float bodyX = leftHalf ? 15.0F : 0.0F;
        float knobX = leftHalf ? 0.0F : -1.0F;

        this.chestLid = new ModelRenderer(this, 0, 0);
        this.chestLid.setTextureSize(64, 64);
        this.chestLid.addBox(bodyX, -5.0F, -14.0F, 15, 5, 14, 0.0F);
        this.chestLid.setRotationPoint(1.0F, 7.0F, 15.0F);

        this.chestKnob = new ModelRenderer(this, 0, 0);
        this.chestKnob.setTextureSize(64, 64);
        this.chestKnob.addBox(knobX, -2.0F, -15.0F, 1, 4, 1, 0.0F);
        this.chestKnob.setRotationPoint(16.0F, 7.0F, 15.0F);

        this.chestBelow = new ModelRenderer(this, 0, 19);
        this.chestBelow.setTextureSize(64, 64);
        this.chestBelow.addBox(bodyX, 0.0F, 0.0F, 15, 10, 14, 0.0F);
        this.chestBelow.setRotationPoint(1.0F, 6.0F, 1.0F);
    }

    public void renderAll() {
        this.chestKnob.rotateAngleX = this.chestLid.rotateAngleX;
        this.chestLid.render(0.0625F);
        this.chestKnob.render(0.0625F);
        this.chestBelow.render(0.0625F);
    }
}
