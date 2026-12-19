package com.blackmoss.thaumaturgeadditions.item;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import thaumcraft.api.ThaumcraftMaterials;
import thaumcraft.api.items.IRechargable;
import thaumcraft.api.items.IVisDiscountGear;
import thaumcraft.api.items.RechargeHelper;

import java.util.HashMap;
import java.util.Map;

public class VoidTravellerBootsItem extends ItemArmor implements IRechargable, IVisDiscountGear {
    public static final int MaxCharge = 350;
    public static final int VisDiscount = 5;
    public static final float DefaultStepHeight = 0.6F;
    public static final float StepHeightBonus = 0.8F;
    public static final double JumpStrengthBonus = 0.42D;
    public static final float SafeFallDistanceBonus = 6.0F;
    public static final int DefaultColor = 0xFF6A3880;
    private static final int TicksPerSecond = 20;
    private static final int SecondsPerCharge = 60;
    private static final float GroundSpeed = 0.05F;
    private static final float WaterSpeed = 0.025F;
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
        player.stepHeight = DefaultStepHeight + StepHeightBonus;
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
                float speed = player.isInWater() ? WaterSpeed : GroundSpeed;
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
        if ("overlay".equals(type)) {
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
        if (stack == null || !stack.hasTagCompound() || stack.getTagCompound() == null) {
            return DefaultColor;
        }
        NBTTagCompound display = stack.getTagCompound().getCompoundTag("display");
        return display.hasKey("color", 3) ? display.getInteger("color") : DefaultColor;
    }
}
