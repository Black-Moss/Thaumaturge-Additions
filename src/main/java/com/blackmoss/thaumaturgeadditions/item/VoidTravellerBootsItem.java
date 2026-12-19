package com.blackmoss.thaumaturgeadditions.item;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.api.item.IDyeableItem;
import com.blackmoss.thaumaturgeadditions.config.ThaumaturgeAdditionsServerConfig;
import net.minecraft.block.BlockCauldron;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.common.util.Constants.NBT;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.api.ThaumcraftMaterials;
import thaumcraft.api.items.IRechargable;
import thaumcraft.api.items.IVisDiscountGear;
import thaumcraft.api.items.RechargeHelper;

import java.util.HashMap;
import java.util.Map;

public class VoidTravellerBootsItem extends ItemArmor implements IRechargable, IVisDiscountGear, IDyeableItem {
    public static final int MaxCharge = 350;
    public static final int VisDiscount = 5;
    public static final float DefaultStepHeight = 0.6F;
    public static final int DefaultColor = 0xFF6A3880;
    private static final int TicksPerSecond = 20;
    private static final int SecondsPerCharge = 60;
    private static final String EnergyTag = "energy";
    private static final Map<Integer, Float> OriginalStepHeight = new HashMap<>();

    public VoidTravellerBootsItem(String id) {
        super(ThaumcraftMaterials.ARMORMAT_SPECIAL, 4, EntityEquipmentSlot.FEET);
        this.setMaxDamage(MaxCharge);
        this.setRegistryName(id);
        this.setTranslationKey("%s.%s".formatted(ThaumaturgeAdditions.MODID, id));
        this.setCreativeTab(CreativeTabs.COMBAT);
    }

    public static boolean isActive(EntityPlayer player, ItemStack stack) {
        if (player == null || stack == null || !(stack.getItem() instanceof VoidTravellerBootsItem)) {
            return false;
        }
        return RechargeHelper.getCharge(stack) > 0
                && !player.capabilities.isFlying
                && player.moveForward > 0.0F;
    }

    public static void applyStepHeight(EntityPlayer player) {
        if (player == null) {
            return;
        }
        int entityId = player.getEntityId();
        if (!OriginalStepHeight.containsKey(entityId)) {
            OriginalStepHeight.put(entityId, player.stepHeight);
        }
        player.stepHeight = DefaultStepHeight + (float) ThaumaturgeAdditionsServerConfig.getStepHeightBonus();
    }

    public static void clearStepHeight(EntityPlayer player) {
        if (player == null) {
            return;
        }
        Float original = OriginalStepHeight.remove(player.getEntityId());
        if (original != null) {
            player.stepHeight = original;
        }
    }

    @Override
    public void onArmorTick(World world, EntityPlayer player, ItemStack stack) {
        if (world == null || player == null || stack == null) {
            return;
        }
        if (stack.getTagCompound() != null && (!stack.hasTagCompound() || !stack.getTagCompound().hasKey("tc.charge"))) {
            NBTTagCompound tag = stack.getTagCompound();
            if (tag == null) {
                tag = new NBTTagCompound();
                stack.setTagCompound(tag);
            }
            tag.setInteger("tc.charge", MaxCharge);
        }
        boolean charged = RechargeHelper.getCharge(stack) > 0;
        if (!world.isRemote && player.ticksExisted % TicksPerSecond == 0) {
            if (stack.isItemDamaged()) {
                stack.setItemDamage(stack.getItemDamage() - 1);
            }
            int energy = 0;
            if (stack.getTagCompound() != null) {
                energy = stack.getTagCompound().getInteger(EnergyTag);
            }
            if (energy > 0) {
                stack.getTagCompound().setInteger(EnergyTag, energy - 1);
            } else if (RechargeHelper.consumeCharge(stack, player, 1)) {
                if (stack.getTagCompound() != null) {
                    stack.getTagCompound().setInteger(EnergyTag, SecondsPerCharge);
                }
            }
        }
        boolean active = charged && !player.capabilities.isFlying;
        if (active) {
            applyStepHeight(player);
            if (player.moveForward > 0.0F) {
                float speed;
                if (player.isInWater()) {
                    speed = (float) ThaumaturgeAdditionsServerConfig.getWaterAcceleration();
                } else if (player.onGround) {
                    speed = (float) ThaumaturgeAdditionsServerConfig.getGroundAcceleration();
                } else {
                    speed = (float) ThaumaturgeAdditionsServerConfig.getAirControlBonus();
                }
                player.moveRelative(0.0F, 0.0F, speed, 1.0F);
            }
        } else {
            clearStepHeight(player);
        }
    }

    @Override
    public int getMaxCharge(ItemStack stack, EntityLivingBase entity) {
        return MaxCharge;
    }

    @Override
    public EnumChargeDisplay showInHud(ItemStack stack, EntityLivingBase entity) {
        return EnumChargeDisplay.NORMAL;
    }

    @Override
    public int getVisDiscount(ItemStack stack, EntityPlayer player) {
        return VisDiscount;
    }

    @Override
    public String getArmorTexture(ItemStack stack, Entity entity, EntityEquipmentSlot slot, String type) {
        if (type == null) {
            return ThaumaturgeAdditions.id("textures/models/armor/void_traveller_layer_1_over.png");
        }
        return ThaumaturgeAdditions.id("textures/models/armor/void_traveller_layer_1.png");
    }

    @Override
    public boolean hasColor(ItemStack stack) {
        return true;
    }

    @Override
    public int getColor(ItemStack stack) {
        return getDyedColor(stack);
    }

    @Override
    public void setColor(ItemStack stack, int color) {
        setDyedColor(stack, color);
    }

    @Override
    public void removeColor(ItemStack stack) {
        setDyedColor(stack, getDefaultDyedColorForMeta(stack.getMetadata()));
    }

    @Override
    public int getDyedColor(ItemStack stack) {
        if (stack == null) {
            return DefaultColor;
        }
        if (!stack.hasTagCompound()) {
            stack.setTagCompound(new NBTTagCompound());
        }
        NBTTagCompound tag = stack.getTagCompound();
        if (tag != null && !tag.hasKey("color", NBT.TAG_INT)) {
            tag.setInteger("color", DefaultColor);
        }
        return tag != null ? tag.getInteger("color") : DefaultColor;
    }

    @Override
    public void setDyedColor(ItemStack stack, int color) {
        if (stack == null) {
            return;
        }
        if (!stack.hasTagCompound()) {
            stack.setTagCompound(new NBTTagCompound());
        }
        NBTTagCompound tag = stack.getTagCompound();
        if (tag != null) {
            tag.setInteger("color", color);
        }
    }

    @Override
    public int getDefaultDyedColorForMeta(int meta) {
        return DefaultColor;
    }

    @Override
    public EnumActionResult onItemUseFirst(
            EntityPlayer player,
            World world,
            BlockPos pos,
            EnumFacing side,
            float hitX, float hitY, float hitZ,
            EnumHand hand) {
        if (player == null || world == null || pos == null) {
            return EnumActionResult.PASS;
        }
        ItemStack stack = player.getHeldItem(hand);
        if (stack == null || stack.isEmpty()) {
            return EnumActionResult.PASS;
        }
        IBlockState state = world.getBlockState(pos);
        if (state.getBlock() == Blocks.CAULDRON && state.getValue(BlockCauldron.LEVEL) > 0
                && getDyedColor(stack) != DefaultColor) {
            setDyedColor(stack, DefaultColor);
            world.setBlockState(pos, state.withProperty(BlockCauldron.LEVEL, state.getValue(BlockCauldron.LEVEL) - 1));
            world.playSound(null, pos, SoundEvents.ITEM_BUCKET_EMPTY, SoundCategory.BLOCKS, 0.5F, 1.0F);
            return EnumActionResult.SUCCESS;
        }
        return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, World world, java.util.List<String> tooltip, ITooltipFlag flag) {
        if (stack == null) {
            return;
        }
        int color = getDyedColor(stack);
        if (color != DefaultColor) {
            if (flag.isAdvanced()) {
                tooltip.add(new TextComponentTranslation("thaumaturgeadditions.item.color",
                        TextFormatting.GRAY + String.format("#%06X", color)).getFormattedText());
            } else {
                tooltip.add(TextFormatting.ITALIC
                        + new TextComponentTranslation("thaumaturgeadditions.item.dyed").getFormattedText());
            }
        }
    }
}
