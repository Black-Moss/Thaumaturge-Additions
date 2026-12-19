package com.blackmoss.thaumaturgeadditions.mixin;

import com.blackmoss.thaumaturgeadditions.block.HungryChestDoubleHelper;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thaumcraft.common.blocks.devices.BlockHungryChest;

@Mixin(BlockHungryChest.class)
public abstract class BlockHungryChestMixin extends BlockMixin {
    @Override
    protected boolean thaumaturgeadditions$canPlaceBlockAt(
            World worldIn,
            BlockPos pos,
            Operation<Boolean> original) {
        return HungryChestDoubleHelper.canPlaceAt(worldIn, pos);
    }

    @Override
    protected void thaumaturgeadditions$neighborChanged(
            IBlockState state,
            World worldIn,
            BlockPos pos,
            Block blockIn,
            BlockPos fromPos,
            Operation<Void> original) {
        HungryChestDoubleHelper.onNeighborChanged(worldIn, pos);
    }

    @Inject(method = "onBlockPlacedBy", at = @At("HEAD"), cancellable = true)
    private void thaumaturgeadditions$onBlockPlacedBy(
            World worldIn,
            BlockPos pos,
            IBlockState state,
            EntityLivingBase placer,
            ItemStack stack,
            CallbackInfo ci) {
        HungryChestDoubleHelper.onBlockPlacedBy(worldIn, pos, state, placer, stack);
        ci.cancel();
    }

    @Inject(method = "breakBlock", at = @At("HEAD"))
    private void thaumaturgeadditions$breakBlock(
            World worldIn,
            BlockPos pos,
            IBlockState state,
            CallbackInfo ci) {
        HungryChestDoubleHelper.invalidateNeighbors(worldIn, pos);
    }

    @Inject(method = "onBlockActivated", at = @At("HEAD"), cancellable = true)
    private void thaumaturgeadditions$onBlockActivated(
            World world,
            BlockPos pos,
            IBlockState state,
            EntityPlayer player,
            EnumHand hand,
            EnumFacing side,
            float hitX, float hitY, float hitZ,
            CallbackInfoReturnable<Boolean> cir) {
        if (world.isRemote) {
            cir.setReturnValue(true);
            return;
        }
        cir.setReturnValue(HungryChestDoubleHelper.openContainer(world, pos, player));
    }

    @Inject(method = "getComparatorInputOverride", at = @At("HEAD"), cancellable = true)
    private void thaumaturgeadditions$getComparatorInputOverride(
            IBlockState state,
            World worldIn,
            BlockPos pos,
            CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(HungryChestDoubleHelper.getComparatorLevel(worldIn, pos));
    }

    @Inject(method = "rotateBlock", at = @At("HEAD"), cancellable = true)
    private void thaumaturgeadditions$rotateBlock(
            World world,
            BlockPos pos,
            EnumFacing axis,
            CallbackInfoReturnable<Boolean> cir) {
        if (HungryChestDoubleHelper.isDouble(world, pos)) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "getBoundingBox", at = @At("HEAD"), cancellable = true)
    private void thaumaturgeadditions$getBoundingBox(
            IBlockState state,
            IBlockAccess source,
            BlockPos pos,
            CallbackInfoReturnable<AxisAlignedBB> cir) {
        cir.setReturnValue(HungryChestDoubleHelper.getBoundingBox(source, pos));
    }

    @Inject(method = "getCollisionBoundingBox", at = @At("HEAD"), cancellable = true)
    private void thaumaturgeadditions$getCollisionBoundingBox(
            IBlockState state,
            IBlockAccess worldIn,
            BlockPos pos,
            CallbackInfoReturnable<AxisAlignedBB> cir) {
        cir.setReturnValue(HungryChestDoubleHelper.getBoundingBox(worldIn, pos));
    }
}
