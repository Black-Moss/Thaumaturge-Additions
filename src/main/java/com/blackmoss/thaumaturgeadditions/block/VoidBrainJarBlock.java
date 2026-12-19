package com.blackmoss.thaumaturgeadditions.block;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.common.config.ConfigItems;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class VoidBrainJarBlock extends BlockContainer {
    private static final AxisAlignedBB SHAPE = new AxisAlignedBB(
            0.1875D, 0.0D,
            0.1875D, 0.8125D,
            0.75D, 0.8125D);

    public VoidBrainJarBlock() {
        super(Material.GLASS);
        setRegistryName(ThaumaturgeAdditions.MODID, "void_brain_jar");
        setTranslationKey(ThaumaturgeAdditions.MODID + ".void_brain_jar");
        setCreativeTab(ConfigItems.TABTC);
        setSoundType(SoundType.GLASS);
        setHardness(0.5F);
        setLightLevel(0.5F);
        setLightOpacity(1);
        useNeighborBrightness = true;
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }

    @Override
    public BlockRenderLayer getRenderLayer() {
        return BlockRenderLayer.TRANSLUCENT;
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }

    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
        return SHAPE;
    }

    @Override
    public AxisAlignedBB getSelectedBoundingBox(IBlockState state, World world, BlockPos pos) {
        return SHAPE;
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new VoidBrainJarBlockEntity();
    }

    @Override
    public List<ItemStack> getDrops(IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        List<ItemStack> drops = new ArrayList<>();
        ItemStack stack = new ItemStack(this);
        TileEntity tileEntity = world.getTileEntity(pos);
        if (tileEntity instanceof VoidBrainJarBlockEntity) {
            int xp = ((VoidBrainJarBlockEntity) tileEntity).getXp();
            if (xp > 0) {
                NBTTagCompound tag = new NBTTagCompound();
                tag.setInteger("xp", xp);
                stack.setTagCompound(tag);
            }
        }
        drops.add(stack);
        return drops;
    }

    @Override
    public void onBlockPlacedBy(
            World world,
            BlockPos pos,
            IBlockState state,
            EntityLivingBase placer,
            ItemStack stack) {
        super.onBlockPlacedBy(world, pos, state, placer, stack);
        if (!world.isRemote && stack.hasTagCompound()) {
            TileEntity tileEntity = world.getTileEntity(pos);
            if (tileEntity instanceof VoidBrainJarBlockEntity) {
                if (stack.getTagCompound() != null) {
                    ((VoidBrainJarBlockEntity) tileEntity).setXp(stack.getTagCompound().getInteger("xp"));
                }
            }
        }
    }

    @Override
    public boolean onBlockActivated(
            World world,
            BlockPos pos,
            IBlockState state,
            EntityPlayer player,
            EnumHand hand,
            EnumFacing facing,
            float hitX, float hitY, float hitZ) {
        if (!world.isRemote) {
            TileEntity tileEntity = world.getTileEntity(pos);
            if (tileEntity instanceof VoidBrainJarBlockEntity) {
                ((VoidBrainJarBlockEntity) tileEntity).requestRelease(player);
                return true;
            }
        }
        return super.onBlockActivated(world, pos, state, player, hand, facing, hitX, hitY, hitZ);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random random) {
        if (random.nextInt(4) == 0) {
            double x = pos.getX() + 0.25D + random.nextDouble() * 0.5D;
            double y = pos.getY() + 0.35D + random.nextDouble() * 0.35D;
            double z = pos.getZ() + 0.25D + random.nextDouble() * 0.5D;
            world.spawnParticle(EnumParticleTypes.PORTAL, x, y, z, 0.0D, 0.0D, 0.0D);
        }
    }
}
