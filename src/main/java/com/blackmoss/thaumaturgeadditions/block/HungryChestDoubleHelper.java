package com.blackmoss.thaumaturgeadditions.block;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryLargeChest;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.ILockableContainer;
import net.minecraft.world.World;
import thaumcraft.common.blocks.devices.BlockHungryChest;
import thaumcraft.common.tiles.devices.TileHungryChest;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public final class HungryChestDoubleHelper {
    public static final String LARGE_CHEST_TITLE_KEY = "gui.thaumaturgeadditions.large_hungry_chest.title";
    private static final EnumFacing[] HORIZONTALS = new EnumFacing[]{
            EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.WEST
    };
    private static final EnumFacing[] PAIR_SEARCH_ORDER = new EnumFacing[]{
            EnumFacing.WEST, EnumFacing.EAST, EnumFacing.NORTH, EnumFacing.SOUTH
    };
    private static final AxisAlignedBB NORTH_CHEST_AABB = new AxisAlignedBB(
            0.0625D, 0.0D,
            0.0D, 0.9375D,
            0.875D, 0.9375D);
    private static final AxisAlignedBB SOUTH_CHEST_AABB = new AxisAlignedBB(
            0.0625D, 0.0D,
            0.0625D, 0.9375D,
            0.875D, 1.0D);
    private static final AxisAlignedBB WEST_CHEST_AABB = new AxisAlignedBB(
            0.0D, 0.0D,
            0.0625D, 0.9375D,
            0.875D, 0.9375D);
    private static final AxisAlignedBB EAST_CHEST_AABB = new AxisAlignedBB(
            0.0625D, 0.0D,
            0.0625D, 1.0D,
            0.875D, 0.9375D);
    private static final AxisAlignedBB NOT_CONNECTED_AABB = new AxisAlignedBB(
            0.0625D, 0.0D,
            0.0625D, 0.9375D,
            0.875D, 0.9375D);

    public static boolean canPlaceAt(World worldIn, BlockPos pos) {
        return canPlaceAt(worldIn, pos, block -> block instanceof BlockHungryChest);
    }

    public static boolean canPlaceAt(World worldIn, BlockPos pos, Predicate<Block> matches) {
        if (!worldIn.getBlockState(pos).getBlock().isReplaceable(worldIn, pos)) {
            return false;
        }
        int adjacent = 0;
        for (EnumFacing facing : HORIZONTALS) {
            BlockPos neighborPos = pos.offset(facing);
            if (!matches.test(worldIn.getBlockState(neighborPos).getBlock())) {
                continue;
            }
            if (isDouble(worldIn, neighborPos, matches)) {
                return false;
            }
            adjacent++;
        }
        return adjacent <= 1;
    }

    public static boolean isDouble(IBlockAccess worldIn, BlockPos pos) {
        return isDouble(worldIn, pos, block -> block instanceof BlockHungryChest);
    }

    public static boolean isDouble(IBlockAccess worldIn, BlockPos pos, Predicate<Block> matches) {
        for (EnumFacing facing : HORIZONTALS) {
            if (matches.test(worldIn.getBlockState(pos.offset(facing)).getBlock())) {
                return true;
            }
        }
        return false;
    }

    public static void onBlockPlacedBy(
            World worldIn,
            BlockPos pos,
            IBlockState state,
            EntityLivingBase placer,
            ItemStack stack) {
        EnumFacing placedFacing = placer != null ? placer.getHorizontalFacing().getOpposite() : EnumFacing.NORTH;
        List<BlockPos> neighbors = new ArrayList<>();
        for (EnumFacing facing : HORIZONTALS) {
            BlockPos neighborPos = pos.offset(facing);
            if (worldIn.getBlockState(neighborPos).getBlock() instanceof BlockHungryChest) {
                neighbors.add(neighborPos);
            }
        }

        if (neighbors.size() == 1) {
            BlockPos neighborPos = neighbors.getFirst();
            IBlockState neighborState = worldIn.getBlockState(neighborPos);
            boolean alongX = neighborPos.getX() != pos.getX();
            EnumFacing pairedFacing;
            if (alongX) {
                pairedFacing = placedFacing.getAxis() == EnumFacing.Axis.Z ? placedFacing : EnumFacing.NORTH;
            } else {
                pairedFacing = placedFacing.getAxis() == EnumFacing.Axis.X ? placedFacing : EnumFacing.EAST;
            }
            state = state.withProperty(BlockHungryChest.FACING, pairedFacing);
            neighborState = neighborState.withProperty(BlockHungryChest.FACING, pairedFacing);
            worldIn.setBlockState(neighborPos, neighborState, 3);
            worldIn.setBlockState(pos, state, 3);
        } else {
            state = state.withProperty(BlockHungryChest.FACING, placedFacing);
            worldIn.setBlockState(pos, state, 3);
        }

        resetChestCache(worldIn, pos);
        for (EnumFacing facing : HORIZONTALS) {
            BlockPos neighborPos = pos.offset(facing);
            if (worldIn.getBlockState(neighborPos).getBlock() instanceof BlockHungryChest) {
                resetChestCache(worldIn, neighborPos);
            }
        }

        if (stack != null && stack.hasDisplayName()) {
            TileEntity tile = worldIn.getTileEntity(pos);
            if (tile instanceof TileEntityChest) {
                ((TileEntityChest) tile).setCustomName(stack.getDisplayName());
            }
        }
    }

    public static void onNeighborChanged(World worldIn, BlockPos pos) {
        resetChestCache(worldIn, pos);
    }

    public static void invalidateNeighbors(World worldIn, BlockPos pos) {
        for (EnumFacing facing : HORIZONTALS) {
            BlockPos neighborPos = pos.offset(facing);
            if (worldIn.getBlockState(neighborPos).getBlock() instanceof BlockHungryChest) {
                resetChestCache(worldIn, neighborPos);
            }
        }
    }

    private static void resetChestCache(World worldIn, BlockPos pos) {
        TileEntity tile = worldIn.getTileEntity(pos);
        if (tile instanceof TileEntityChest) {
            tile.updateContainingBlockInfo();
        }
    }

    public static AxisAlignedBB getBoundingBox(IBlockAccess worldIn, BlockPos pos) {
        return getBoundingBox(worldIn, pos, block -> block instanceof BlockHungryChest);
    }

    public static AxisAlignedBB getBoundingBox(IBlockAccess worldIn, BlockPos pos, Predicate<Block> matches) {
        if (matches.test(worldIn.getBlockState(pos.north()).getBlock())) {
            return NORTH_CHEST_AABB;
        }
        if (matches.test(worldIn.getBlockState(pos.south()).getBlock())) {
            return SOUTH_CHEST_AABB;
        }
        if (matches.test(worldIn.getBlockState(pos.west()).getBlock())) {
            return WEST_CHEST_AABB;
        }
        if (matches.test(worldIn.getBlockState(pos.east()).getBlock())) {
            return EAST_CHEST_AABB;
        }
        return NOT_CONNECTED_AABB;
    }

    @Nullable
    public static ILockableContainer getContainer(World worldIn, BlockPos pos) {
        TileEntity tile = worldIn.getTileEntity(pos);
        if (!(tile instanceof TileHungryChest)) {
            return null;
        }
        ILockableContainer container = (TileHungryChest) tile;
        for (EnumFacing facing : PAIR_SEARCH_ORDER) {
            BlockPos neighborPos = pos.offset(facing);
            if (!(worldIn.getBlockState(neighborPos).getBlock() instanceof BlockHungryChest)) {
                continue;
            }
            TileEntity neighborTile = worldIn.getTileEntity(neighborPos);
            if (!(neighborTile instanceof TileHungryChest neighbor)) {
                continue;
            }
            if (facing == EnumFacing.WEST || facing == EnumFacing.NORTH) {
                return new InventoryLargeChest(LARGE_CHEST_TITLE_KEY, neighbor, container);
            }
            return new InventoryLargeChest(LARGE_CHEST_TITLE_KEY, container, neighbor);
        }
        return container;
    }

    public static boolean openContainer(World worldIn, BlockPos pos, EntityPlayer player) {
        ILockableContainer container = getContainer(worldIn, pos);
        if (container == null) {
            return false;
        }
        player.displayGUIChest(container);
        return true;
    }

    public static int getComparatorLevel(World worldIn, BlockPos pos) {
        ILockableContainer container = getContainer(worldIn, pos);
        return container == null ? 0 : Container.calcRedstoneFromInventory(container);
    }

    public static void checkForAdjacentChests(TileHungryChest chest) {
        if (chest.adjacentChestChecked) {
            return;
        }
        World world = chest.getWorld();
        if (world == null || !world.isAreaLoaded(chest.getPos(), 1)) {
            return;
        }

        chest.adjacentChestChecked = true;
        TileEntityChest west = findAdjacentChest(chest, EnumFacing.WEST);
        TileEntityChest east = findAdjacentChest(chest, EnumFacing.EAST);
        if (west != null || east != null) {
            chest.adjacentChestXNeg = west;
            chest.adjacentChestXPos = east;
            chest.adjacentChestZNeg = null;
            chest.adjacentChestZPos = null;
        } else {
            chest.adjacentChestXNeg = null;
            chest.adjacentChestXPos = null;
            chest.adjacentChestZNeg = findAdjacentChest(chest, EnumFacing.NORTH);
            chest.adjacentChestZPos = findAdjacentChest(chest, EnumFacing.SOUTH);
        }
    }

    @Nullable
    private static TileEntityChest findAdjacentChest(TileHungryChest chest, EnumFacing side) {
        World world = chest.getWorld();
        if (world == null) {
            return null;
        }
        BlockPos neighborPos = chest.getPos().offset(side);
        Block block = world.getBlockState(neighborPos).getBlock();
        if (!(block instanceof BlockHungryChest)) {
            return null;
        }
        TileEntity tile = world.getTileEntity(neighborPos);
        if (!(tile instanceof TileHungryChest neighbor)) {
            return null;
        }
        notifyNeighbor(neighbor, side.getOpposite(), chest);
        return neighbor;
    }

    private static void notifyNeighbor(
            TileEntityChest neighbor,
            EnumFacing sideFromNeighbor,
            TileEntityChest current) {
        if (current.isInvalid()) {
            neighbor.updateContainingBlockInfo();
            return;
        }
        if (!neighbor.adjacentChestChecked) {
            return;
        }
        TileEntityChest cached;
        switch (sideFromNeighbor) {
            case NORTH:
                cached = neighbor.adjacentChestZNeg;
                break;
            case SOUTH:
                cached = neighbor.adjacentChestZPos;
                break;
            case WEST:
                cached = neighbor.adjacentChestXNeg;
                break;
            case EAST:
                cached = neighbor.adjacentChestXPos;
                break;
            default:
                return;
        }
        if (cached != current) {
            neighbor.updateContainingBlockInfo();
        }
    }
}
