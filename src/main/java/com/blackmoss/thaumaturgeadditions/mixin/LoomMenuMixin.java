package com.blackmoss.thaumaturgeadditions.mixin;

import com.blackmoss.thaumaturgeadditions.banner.AspectBannerPatterns;
import com.blackmoss.thaumaturgeadditions.item.AspectBannerPatternItem;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import net.minecraft.core.Holder;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPattern;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(LoomMenu.class)
public abstract class LoomMenuMixin {
    @Shadow
    @Final
    Slot dyeSlot;

    @Shadow
    @Final
    private Slot patternSlot;

    @Shadow
    @Final
    private Slot resultSlot;

    @Inject(
            method = "getSelectablePatterns(Lnet/minecraft/world/item/ItemStack;)Ljava/util/List;",
            at = @At("HEAD"),
            cancellable = true)
    private void ta$aspectSelectablePatterns(
            ItemStack stack,
            CallbackInfoReturnable<List<Holder<BannerPattern>>> cir) {
        if (stack == null || stack.isEmpty() || !(stack.getItem() instanceof AspectBannerPatternItem)) {
            return;
        }
        Holder<IAspect> aspect = AspectBannerPatterns.aspectOf(stack);
        String tag = aspect != null && aspect.isBound() ? aspect.value().tag() : "aer";
        cir.setReturnValue(List.of(AspectBannerPatterns.patternForAspect(tag)));
    }

    @Inject(method = "setupResultSlot(Lnet/minecraft/core/Holder;)V", at = @At("RETURN"))
    private void ta$applyAspectPattern(Holder<BannerPattern> pattern, CallbackInfo ci) {
        Slot patternSlot = this.patternSlot;
        Slot dyeSlot = this.dyeSlot;
        Slot resultSlot = this.resultSlot;
        if (patternSlot == null || dyeSlot == null || resultSlot == null) {
            return;
        }
        ItemStack patternStack = patternSlot.getItem();
        if (patternStack.isEmpty() || !(patternStack.getItem() instanceof AspectBannerPatternItem)) {
            return;
        }
        ItemStack result = resultSlot.getItem();
        if (result.isEmpty()) {
            return;
        }
        Holder<IAspect> aspect = AspectBannerPatterns.aspectOf(patternStack);
        if (aspect == null) {
            aspect = AspectBannerPatterns.aspectOf(dyeSlot.getItem());
        }
        if (aspect == null || !aspect.isBound()) {
            return;
        }
        ItemStack dyeStack = dyeSlot.getItem();
        DyeColor color = !dyeStack.isEmpty() ? DyeColor.getColor(dyeStack) : null;
        AspectBannerPatterns.applyAspect(result, aspect, color);
    }
}
