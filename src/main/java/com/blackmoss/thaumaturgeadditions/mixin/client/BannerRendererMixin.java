package com.blackmoss.thaumaturgeadditions.mixin.client;

import com.blackmoss.thaumaturgeadditions.banner.AspectBannerPatterns;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BannerRenderer;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.resources.model.sprite.SpriteGetter;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.world.item.DyeColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BannerRenderer.class)
public class BannerRendererMixin {
    @Inject(method = "submitPatternLayer", at = @At("HEAD"), cancellable = true)
    private static <S> void thaumaturgeadditions$onSubmitPatternLayer(
            SpriteGetter sprites,
            PoseStack poseStack,
            SubmitNodeCollector submitNodeCollector,
            int lightCoords,
            int overlayCoords,
            Model<S> model,
            S state,
            SpriteId sprite,
            DyeColor color,
            ModelFeatureRenderer.CrumblingOverlay breakProgress,
            CallbackInfo ci) {
        if (sprite == null || !AspectBannerPatterns.ASPECT_ATLAS.equals(sprite.atlasLocation())) {
            return;
        }
        ci.cancel();
        submitNodeCollector.submitModel(model, state, poseStack, RenderTypes.bannerPattern(sprite.atlasLocation()),
                lightCoords,
                overlayCoords,
                color != null ? color.getTextureDiffuseColor() : -1,
                sprites.get(sprite),
                0,
                breakProgress);
    }
}
