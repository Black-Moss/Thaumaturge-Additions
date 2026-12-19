package com.blackmoss.thaumaturgeadditions.mixin;

import com.blackmoss.thaumaturgeadditions.block.HungryChestDoubleHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.tiles.devices.TileHungryChest;

@Mixin(TileHungryChest.class)
public abstract class TileHungryChestMixin {
    @Inject(method = "checkForAdjacentChests", at = @At("HEAD"), cancellable = true)
    private void thaumaturgeadditions$checkForAdjacentChests(CallbackInfo ci) {
        ci.cancel();
        HungryChestDoubleHelper.checkForAdjacentChests((TileHungryChest) (Object) this);
    }
}
