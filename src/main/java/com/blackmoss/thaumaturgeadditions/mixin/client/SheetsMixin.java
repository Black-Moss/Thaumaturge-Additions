package com.blackmoss.thaumaturgeadditions.mixin.client;

import com.blackmoss.thaumaturgeadditions.banner.AspectBannerPatterns;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Sheets.class)
public class SheetsMixin {
    @Inject(method = "getBannerSprite", at = @At("HEAD"), cancellable = true)
    private static void thaumaturgeadditions$onGetBannerSprite(
            Holder<BannerPattern> pattern,
            CallbackInfoReturnable<SpriteId> cir) {
        SpriteId sprite = thaumaturgeadditions$aspectSprite(pattern, false);
        if (sprite != null) {
            cir.setReturnValue(sprite);
        }
    }

    @Inject(method = "getShieldSprite", at = @At("HEAD"), cancellable = true)
    private static void thaumaturgeadditions$onGetShieldSprite(
            Holder<BannerPattern> pattern,
            CallbackInfoReturnable<SpriteId> cir) {
        SpriteId sprite = thaumaturgeadditions$aspectSprite(pattern, true);
        if (sprite != null) {
            cir.setReturnValue(sprite);
        }
    }

    @Unique
    @Nullable
    private static SpriteId thaumaturgeadditions$aspectSprite(Holder<BannerPattern> pattern, boolean shield) {
        String tag = AspectBannerPatterns.aspectTag(pattern);
        if (tag == null) {
            return null;
        }
        Minecraft minecraft = Minecraft.getInstance();
        HolderLookup.Provider registries = minecraft.getConnection() != null
                ? minecraft.getConnection().registryAccess()
                : (minecraft.level != null ? minecraft.level.registryAccess() : null);
        Holder<IAspect> aspect = AspectBannerPatterns.resolveAspect(registries, tag);
        if (aspect == null || !aspect.isBound() || aspect.value().texture() == null) {
            return null;
        }
        Identifier texture = shield
                ? AspectBannerPatterns.shieldSpriteId(aspect.value().texture())
                : aspect.value().texture();
        return new SpriteId(AspectBannerPatterns.ASPECT_ATLAS, texture);
    }
}
