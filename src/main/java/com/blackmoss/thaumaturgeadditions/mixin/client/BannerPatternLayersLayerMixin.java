package com.blackmoss.thaumaturgeadditions.mixin.client;

import com.blackmoss.thaumaturgeadditions.banner.AspectBannerPatterns;
import com.leclowndu93150.thaumaturge.api.aspect.AspectComponents;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BannerPatternLayers.Layer.class)
public abstract class BannerPatternLayersLayerMixin {
    @Inject(method = "description", at = @At("HEAD"), cancellable = true)
    private void thaumaturgeadditions$aspectDescription(CallbackInfoReturnable<MutableComponent> cir) {
        BannerPatternLayers.Layer self = (BannerPatternLayers.Layer) (Object) this;
        String tag = AspectBannerPatterns.aspectTag(self.pattern());
        if (tag == null) {
            return;
        }
        String key = self.pattern().value().translationKey() + "." + self.color().getName();
        Minecraft mc = Minecraft.getInstance();
        HolderLookup.Provider registries = mc.level != null ? mc.level.registryAccess() : null;
        Holder<IAspect> aspect = AspectBannerPatterns.resolveAspect(registries, tag);
        MutableComponent aspectName = aspect != null
                ? AspectComponents.name(aspect)
                : Component.translatable("tooltip.thaumaturge.aspect.unknown");
        cir.setReturnValue(Component.translatable(key, aspectName));
    }
}
