package com.blackmoss.thaumaturgeadditions.block;

import com.blackmoss.thaumaturgeadditions.registry.TABlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import thaumcraft.api.ThaumcraftInvHelper;

import java.util.Random;

public class HungryTrappedChestBlockEntity extends TileEntityChest {
    private static final int PULSE_DURATION_TICKS = 4;
    private static final int PULSE_EVENT = 2;
    public int pulseStrength;
    public int pulseTicks;
    public int lidCloseTimer;
    private AxisAlignedBB swallowBox;

    public HungryTrappedChestBlockEntity() {
        super(BlockChest.Type.TRAP);
    }

    public int getPulseStrength() {
        return this.pulseStrength;
    }

    @Override
    public BlockChest.Type getChestType() {
        return BlockChest.Type.TRAP;
    }

    @Override
    public String getName() {
        return this.hasCustomName() ? super.getName() : HungryTrappedChestBlock.CHEST_TITLE_KEY;
    }

    @Override
    public void update() {
        if (this.world == null) {
            return;
        }
        super.update();
        if (this.world.isRemote) {
            return;
        }
        BlockPos pos = this.pos;
        IBlockState state = this.world.getBlockState(pos);
        if (state.getBlock() != TABlocks.HUNGRY_TRAPPED_CHEST) {
            return;
        }
        Block block = state.getBlock();
        if (this.lidCloseTimer > 0 && --this.lidCloseTimer == 0) {
            this.world.addBlockEvent(pos, block, 1, 0);
        }
        boolean pulseChanged = false;
        if (this.pulseTicks > 0 && --this.pulseTicks == 0) {
            this.pulseStrength = 0;
            pulseChanged = true;
        }
        boolean swallowed = false;
        int pulse = 0;
        if (swallowBox == null) {
            swallowBox = new AxisAlignedBB(pos.getX() - 0.1D, pos.getY(), pos.getZ() - 0.1D,
                    pos.getX() + 1.1D, pos.getY() + 1.3D, pos.getZ() + 1.1D);
        }
        for (EntityItem item : this.world.getEntitiesWithinAABB(EntityItem.class, swallowBox)) {
            if (item.isDead || item.getItem().isEmpty()) {
                continue;
            }
            ItemStack stack = item.getItem();
            int limit = stack.getMaxStackSize();
            int accepted = this.swallow(this.world, pos, item, this.world.rand);
            if (accepted > 0) {
                swallowed = true;
                pulse = Math.max(pulse, signalFor(accepted, limit));
            }
        }
        if (swallowed) {
            this.markDirty();
            this.lidCloseTimer = PULSE_DURATION_TICKS;
            this.world.addBlockEvent(pos, block, 1, 1);
        }
        if (pulse > 0) {
            this.pulseStrength = pulse;
            this.pulseTicks = PULSE_DURATION_TICKS;
            pulseChanged = true;
        }
        if (pulseChanged) {
            this.world.addBlockEvent(pos, block, PULSE_EVENT, this.pulseStrength);
            this.notifyRedstone(this.world, pos, block);
        }
    }

    private int swallow(World world, BlockPos pos, EntityItem item, Random random) {
        ItemStack stack = item.getItem();
        int originalCount = stack.getCount();
        ItemStack remainder = ThaumcraftInvHelper.insertStackAt(world, pos, EnumFacing.UP, stack.copy(), false);
        int remaining = remainder == null ? originalCount : remainder.getCount();
        int accepted = originalCount - remaining;
        if (accepted <= 0) {
            return 0;
        }
        if (remaining <= 0) {
            item.setDead();
        } else {
            stack.shrink(accepted);
        }
        item.playSound(SoundEvents.ENTITY_GENERIC_EAT, 0.25F,
                (random.nextFloat() - random.nextFloat()) * 0.2F + 1.0F);
        return accepted;
    }

    private static int signalFor(int accepted, int limit) {
        if (accepted <= 0 || limit <= 0) {
            return 0;
        }
        float fraction = Math.min(1.0F, (float) accepted / (float) limit);
        return MathHelper.clamp((int) Math.floor(fraction * 15.0F), 1, 15);
    }

    private void notifyRedstone(World world, BlockPos pos, Block block) {
        notifyAt(world, pos, block);
        for (EnumFacing facing : EnumFacing.HORIZONTALS) {
            BlockPos neighborPos = pos.offset(facing);
            if (world.getBlockState(neighborPos).getBlock() == block) {
                notifyAt(world, neighborPos, block);
            }
        }
    }

    private static void notifyAt(World world, BlockPos pos, Block block) {
        world.notifyNeighborsOfStateChange(pos, block, false);
        world.notifyNeighborsOfStateChange(pos.down(), block, false);
        world.updateComparatorOutputLevel(pos, block);
    }

    @Override
    public boolean receiveClientEvent(int id, int type) {
        if (id == PULSE_EVENT) {
            this.pulseStrength = MathHelper.clamp(type, 0, 15);
            return true;
        }
        return super.receiveClientEvent(id, type);
    }

    @Override
    public void closeInventory(EntityPlayer player) {
        if (!player.isSpectator() && this.getBlockType() == TABlocks.HUNGRY_TRAPPED_CHEST) {
            --this.numPlayersUsing;
            this.world.addBlockEvent(this.pos, this.getBlockType(), 1, this.numPlayersUsing);
            this.world.notifyNeighborsOfStateChange(this.pos, this.getBlockType(), false);
            this.world.notifyNeighborsOfStateChange(this.pos.down(), this.getBlockType(), false);
        }
    }

    @Override
    protected TileEntityChest getAdjacentChest(EnumFacing side) {
        if (this.world == null) {
            return null;
        }
        BlockPos neighborPos = this.pos.offset(side);
        if (this.world.getBlockState(neighborPos).getBlock() != TABlocks.HUNGRY_TRAPPED_CHEST) {
            return null;
        }
        TileEntity tileentity = this.world.getTileEntity(neighborPos);
        if (!(tileentity instanceof TileEntityChest neighbor)) {
            return null;
        }
        notifyNeighbor(neighbor, this, side.getOpposite());
        return neighbor;
    }

    private static void notifyNeighbor(TileEntityChest neighbor, TileEntityChest current, EnumFacing side) {
        if (current.isInvalid()) {
            neighbor.adjacentChestChecked = false;
            return;
        }
        if (!neighbor.adjacentChestChecked) {
            return;
        }
        TileEntityChest cached;
        switch (side) {
            case NORTH:
                cached = neighbor.adjacentChestZNeg;
                break;
            case SOUTH:
                cached = neighbor.adjacentChestZPos;
                break;
            case EAST:
                cached = neighbor.adjacentChestXPos;
                break;
            case WEST:
                cached = neighbor.adjacentChestXNeg;
                break;
            default:
                return;
        }
        if (cached != current) {
            neighbor.adjacentChestChecked = false;
        }
    }
}
