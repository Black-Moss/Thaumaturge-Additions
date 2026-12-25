package com.blackmoss.thaumaturgeadditions.mixin;

import com.blackmoss.thaumaturgeadditions.banner.AspectBannerPatterns;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LoomMenu.class)
public class LoomMenuMixin {
    @Shadow
    @Final
    private Slot dyeSlot;
    @Shadow
    @Final
    private Slot patternSlot;
    @Shadow
    @Final
    private Slot resultSlot;

    @Unique
    @Nullable
    private static Holder<IAspect> thaumaturgeadditions$firstAspect(ItemStack first, ItemStack second) {
        Holder<IAspect> aspect = AspectBannerPatterns.aspectOf(first);
        return aspect != null ? aspect : AspectBannerPatterns.aspectOf(second);
    }

    @Inject(method = "setupResultSlot", at = @At("RETURN"))
    private void thaumaturgeadditions$onSetupResultSlot(Holder<BannerPattern> pattern, CallbackInfo ci) {
        ItemStack banner = this.resultSlot.getItem();
        if (banner.isEmpty()) {
            return;
        }
        Holder<IAspect> aspect = thaumaturgeadditions$firstAspect(this.patternSlot.getItem(), this.dyeSlot.getItem());
        if (aspect == null) {
            return;
        }
        DyeColor color = this.dyeSlot.getItem().get(DataComponents.DYE);
        AspectBannerPatterns.applyAspect(banner, aspect, color);
    }
}
