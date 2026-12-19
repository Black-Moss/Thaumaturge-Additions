package com.blackmoss.thaumaturgeadditions.event;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.config.ThaumaturgeAdditionsServerConfig;
import com.blackmoss.thaumaturgeadditions.item.VoidTravellerBootsItem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import thaumcraft.api.items.RechargeHelper;

@Mod.EventBusSubscriber(modid = ThaumaturgeAdditions.MODID)
public final class VoidTravellerBootsEvents {
    @SubscribeEvent
    public static void onLivingJump(LivingEvent.LivingJumpEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (!(entity instanceof EntityPlayer player)) {
            return;
        }
        ItemStack boots = player.getItemStackFromSlot(EntityEquipmentSlot.FEET);
        if (boots.getItem() instanceof VoidTravellerBootsItem && RechargeHelper.getCharge(boots) > 0) {
            entity.motionY += ThaumaturgeAdditionsServerConfig.getJumpStrengthBonus();
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onLivingHurt(LivingHurtEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (!(entity instanceof EntityPlayer player) || event.getSource() != DamageSource.FALL) {
            return;
        }
        ItemStack boots = player.getItemStackFromSlot(EntityEquipmentSlot.FEET);
        if (!(boots.getItem() instanceof VoidTravellerBootsItem)) {
            return;
        }
        float amount = event.getAmount();
        float reduced = Math.max(0.0F, amount - (float) ThaumaturgeAdditionsServerConfig.getSafeFallDistanceBonus());
        if (reduced < 1.0F) {
            event.setCanceled(true);
        } else {
            event.setAmount(reduced);
        }
    }

    @SubscribeEvent
    public static void onEquipmentChange(LivingEquipmentChangeEvent event) {
        if (event.getSlot() != EntityEquipmentSlot.FEET || !(event.getEntity() instanceof EntityPlayer player)) {
            return;
        }
        ItemStack to = event.getTo();
        if (!(to.getItem() instanceof VoidTravellerBootsItem)) {
            VoidTravellerBootsItem.clearStepHeight(player);
        }
    }
}
