package com.blackmoss.thaumaturgeadditions.item;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.registry.TAMaterials;
import com.leclowndu93150.thaumaturge.api.items.ChargeDisplay;
import com.leclowndu93150.thaumaturge.api.items.ChargeProfile;
import com.leclowndu93150.thaumaturge.api.items.IVisDiscountGear;
import com.leclowndu93150.thaumaturge.content.equipment.VoidGearItem;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;

@SuppressWarnings("removal")
public class VoidTravellerBootsItem extends VoidGearItem implements IVisDiscountGear {
    public static final float SAFE_FALL_DISTANCE_BONUS = 6.0F;
    public static final double STEP_HEIGHT_BONUS = 0.8;
    public static final double JUMP_STRENGTH_BONUS = 0.55;
    private static final float GROUND_ACCELERATION = 0.10F;
    private static final float WATER_ACCELERATION_DIVISOR = 4.0F;
    private static final float WATER_ACCELERATION = 0.05F;
    private static final float AIR_CONTROL_BONUS = 0.06F;
    private static final Vec3 FORWARD = new Vec3(0.0, 0.0, 1.0);

    public static final AttributeModifier SAFE_FALL_MODIFIER = new AttributeModifier(
            ThaumaturgeAdditions.identifier("void_traveller_safe_fall"), SAFE_FALL_DISTANCE_BONUS,
            AttributeModifier.Operation.ADD_VALUE);
    private static final AttributeModifier STEP_MODIFIER = new AttributeModifier(
            ThaumaturgeAdditions.identifier("void_traveller_step"), STEP_HEIGHT_BONUS,
            AttributeModifier.Operation.ADD_VALUE);
    private static final AttributeModifier JUMP_MODIFIER = new AttributeModifier(
            ThaumaturgeAdditions.identifier("void_traveller_jump"), JUMP_STRENGTH_BONUS,
            AttributeModifier.Operation.ADD_VALUE);

    public VoidTravellerBootsItem(Item.Properties properties) {
        super(TAMaterials.ARMOR_VOID_TRAVELLER_HOLDER, ArmorItem.Type.BOOTS,
                properties.component(TTDataComponents.RECHARGEABLE.get(), new ChargeProfile(350, ChargeDisplay.ON_CHANGE)));
    }

    public static void clientMovementTick(Player player) {
        if (player.getAbilities().flying || player.isPassenger()) {
            return;
        }
        if (player.onGround()) {
            if (player.zza > 0.0F) {
                player.moveRelative(player.isInWater() ? GROUND_ACCELERATION / WATER_ACCELERATION_DIVISOR : GROUND_ACCELERATION, FORWARD);
            }
        } else if (player.isInWater()) {
            if (player.zza > 0.0F) {
                player.moveRelative(WATER_ACCELERATION, FORWARD);
            }
        } else if (player.xxa != 0.0F || player.zza != 0.0F) {
            player.moveRelative(AIR_CONTROL_BONUS, new Vec3(player.xxa, 0.0, player.zza));
        }
    }

    @Override
    public @NonNull ItemAttributeModifiers getDefaultAttributeModifiers() {
        return super.getDefaultAttributeModifiers()
                .withModifierAdded(Attributes.SAFE_FALL_DISTANCE, SAFE_FALL_MODIFIER, EquipmentSlotGroup.FEET)
                .withModifierAdded(Attributes.STEP_HEIGHT, STEP_MODIFIER, EquipmentSlotGroup.FEET)
                .withModifierAdded(Attributes.JUMP_STRENGTH, JUMP_MODIFIER, EquipmentSlotGroup.FEET);
    }

    @Override
    public int getVisDiscount(ItemStack stack) {
        return 5;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public int getArmorLayerTintColor(
                    @NonNull ItemStack stack,
                    @NonNull LivingEntity entity,
                    ArmorMaterial.@NonNull Layer layer,
                    int layerIdx,
                    int fallbackColor) {
                return layer.dyeable() ? DyedItemColor.getOrDefault(stack, 0xFF6A3880) : -1;
            }
        });
    }
}
