package com.blackmoss.thaumaturgeadditions.item;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.config.ThaumaturgeAdditionsServerConfig;
import com.leclowndu93150.thaumaturge.api.items.ChargeDisplay;
import com.leclowndu93150.thaumaturge.api.items.ChargeProfile;
import com.leclowndu93150.thaumaturge.api.items.IVisDiscountGear;
import com.leclowndu93150.thaumaturge.content.equipment.VoidGearItem;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.event.ItemAttributeModifierEvent;

@EventBusSubscriber(modid = ThaumaturgeAdditions.MODID)
public class VoidTravellerBootsItem extends VoidGearItem implements IVisDiscountGear {
    private static final Identifier SAFE_FALL_ID = ThaumaturgeAdditions.identifier("void_traveller_safe_fall");
    private static final Identifier STEP_ID = ThaumaturgeAdditions.identifier("void_traveller_step");
    private static final Identifier JUMP_ID = ThaumaturgeAdditions.identifier("void_traveller_jump");
    private static final Vec3 FORWARD = new Vec3(0.0, 0.0, 1.0);
    private static final double WATER_ACCELERATION_DIVISOR = 4.0;

    public static final AttributeModifier SAFE_FALL_MODIFIER = new AttributeModifier(
            SAFE_FALL_ID, ThaumaturgeAdditionsServerConfig.DEFAULT_SAFE_FALL_DISTANCE_BONUS, AttributeModifier.Operation.ADD_VALUE);
    public static final AttributeModifier STEP_MODIFIER = new AttributeModifier(
            STEP_ID, ThaumaturgeAdditionsServerConfig.DEFAULT_STEP_HEIGHT_BONUS, AttributeModifier.Operation.ADD_VALUE);
    public static final AttributeModifier JUMP_MODIFIER = new AttributeModifier(
            JUMP_ID, ThaumaturgeAdditionsServerConfig.DEFAULT_JUMP_STRENGTH_BONUS, AttributeModifier.Operation.ADD_VALUE);

    public VoidTravellerBootsItem(Item.Properties properties) {
        super(properties.component(TTDataComponents.RECHARGEABLE.get(), new ChargeProfile(350, ChargeDisplay.ON_CHANGE)));
    }

    @SubscribeEvent
    public static void onItemAttributeModifiers(ItemAttributeModifierEvent event) {
        if (!(event.getItemStack().getItem() instanceof VoidTravellerBootsItem)) {
            return;
        }
        replaceModifier(event, Attributes.SAFE_FALL_DISTANCE, SAFE_FALL_ID,
                ThaumaturgeAdditionsServerConfig.DEFAULT_SAFE_FALL_DISTANCE_BONUS,
                ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_SAFE_FALL_DISTANCE_BONUS);
        replaceModifier(event, Attributes.STEP_HEIGHT, STEP_ID,
                ThaumaturgeAdditionsServerConfig.DEFAULT_STEP_HEIGHT_BONUS,
                ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_STEP_HEIGHT_BONUS);
        replaceModifier(event, Attributes.JUMP_STRENGTH, JUMP_ID,
                ThaumaturgeAdditionsServerConfig.DEFAULT_JUMP_STRENGTH_BONUS,
                ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_JUMP_STRENGTH_BONUS);
    }

    private static void replaceModifier(
            ItemAttributeModifierEvent event,
            Holder<Attribute> attribute,
            Identifier id,
            double defaultValue,
            ModConfigSpec.DoubleValue configured) {
        double amount = ThaumaturgeAdditionsServerConfig.getOrDefault(configured, defaultValue);
        if (amount == defaultValue) {
            return;
        }
        if (amount <= 0.0) {
            event.removeModifier(attribute, id);
            return;
        }
        event.replaceModifier(attribute, new AttributeModifier(id, amount, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET);
    }

    public static void clientMovementTick(Player player) {
        if (player.getAbilities().flying || player.isPassenger()) {
            return;
        }
        if (player.onGround()) {
            if (player.zza > 0.0F) {
                double ground = ThaumaturgeAdditionsServerConfig.getOrDefault(
                        ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_GROUND_ACCELERATION,
                        ThaumaturgeAdditionsServerConfig.DEFAULT_GROUND_ACCELERATION);
                player.moveRelative((float) (player.isInWater() ? ground / WATER_ACCELERATION_DIVISOR : ground), FORWARD);
            }
        } else if (player.isInWater()) {
            if (player.zza > 0.0F) {
                player.moveRelative((float) ThaumaturgeAdditionsServerConfig.getOrDefault(
                        ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_WATER_ACCELERATION,
                        ThaumaturgeAdditionsServerConfig.DEFAULT_WATER_ACCELERATION), FORWARD);
            }
        } else if (player.xxa != 0.0F || player.zza != 0.0F) {
            player.moveRelative((float) ThaumaturgeAdditionsServerConfig.getOrDefault(
                            ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_AIR_CONTROL_BONUS,
                            ThaumaturgeAdditionsServerConfig.DEFAULT_AIR_CONTROL_BONUS),
                    new Vec3(player.xxa, 0.0, player.zza));
        }
    }

    @Override
    public int getVisDiscount(ItemStack stack) {
        return 5;
    }
}
