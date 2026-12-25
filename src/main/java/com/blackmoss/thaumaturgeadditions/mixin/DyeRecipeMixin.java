package com.blackmoss.thaumaturgeadditions.mixin;

import com.blackmoss.thaumaturgeadditions.banner.AspectBannerPatterns;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.DyeRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(DyeRecipe.class)
public class DyeRecipeMixin {
    @Inject(
            method = "assemble(Lnet/minecraft/world/item/crafting/CraftingInput;)Lnet/minecraft/world/item/ItemStack;",
            at = @At("RETURN"),
            cancellable = true)
    private void thaumaturgeadditions$onAssemble(CraftingInput input, CallbackInfoReturnable<ItemStack> cir) {
        ItemStack result = cir.getReturnValue();
        if (result == null || result.isEmpty()) {
            return;
        }
        Holder<IAspect> aspect = null;
        DyeColor color = null;
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            if (aspect == null) {
                aspect = AspectBannerPatterns.aspectOf(stack);
            }
            if (color == null) {
                color = stack.get(DataComponents.DYE);
            }
        }
        if (aspect != null) {
            AspectBannerPatterns.applyAspect(result, aspect, color);
            cir.setReturnValue(result);
        }
    }
}
