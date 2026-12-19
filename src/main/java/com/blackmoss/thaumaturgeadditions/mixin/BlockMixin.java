package com.blackmoss.thaumaturgeadditions.mixin;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Block.class)
public abstract class BlockMixin {
    @Inject(method = "canPlaceBlockAt", at = @At("HEAD"))
    protected void thaumaturgeadditions$canPlaceBlockAt(
            World worldIn,
            BlockPos pos,
            CallbackInfoReturnable<Boolean> cir) {
    }

    @Inject(method = "neighborChanged", at = @At("HEAD"))
    protected void thaumaturgeadditions$neighborChanged(
            IBlockState state,
            World worldIn,
            BlockPos pos,
            Block blockIn,
            BlockPos fromPos,
            CallbackInfo ci) {
    }
}
