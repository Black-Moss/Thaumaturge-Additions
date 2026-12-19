package com.blackmoss.thaumaturgeadditions.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Block.class)
public abstract class BlockMixin {
    @WrapMethod(method = "canPlaceBlockAt")
    protected boolean thaumaturgeadditions$canPlaceBlockAt(
            World worldIn,
            BlockPos pos,
            Operation<Boolean> original) {
        return original.call(worldIn, pos);
    }

    @WrapMethod(method = "neighborChanged")
    protected void thaumaturgeadditions$neighborChanged(
            IBlockState state,
            World worldIn,
            BlockPos pos,
            Block blockIn,
            BlockPos fromPos,
            Operation<Void> original) {
        original.call(state, worldIn, pos, blockIn, fromPos);
    }
}
