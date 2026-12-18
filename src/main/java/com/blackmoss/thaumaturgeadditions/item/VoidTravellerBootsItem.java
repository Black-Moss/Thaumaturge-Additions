//package com.blackmoss.thaumaturgeadditions.item;
//
//import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
//import com.blackmoss.thaumaturgeadditions.config.ThaumaturgeAdditionsServerConfig;
//import com.blackmoss.thaumaturgeadditions.registry.TAMaterials;
//import com.leclowndu93150.thaumaturge.api.items.ChargeDisplay;
//import com.leclowndu93150.thaumaturge.api.items.ChargeProfile;
//import com.leclowndu93150.thaumaturge.api.items.IVisDiscountGear;
//import com.leclowndu93150.thaumaturge.api.items.RechargeAccess;
//import com.leclowndu93150.thaumaturge.content.equipment.VoidGearItem;
//import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
//import net.minecraft.core.Holder;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.server.level.ServerPlayer;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.EquipmentSlot;
//import net.minecraft.world.entity.EquipmentSlotGroup;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.entity.ai.attributes.Attribute;
//import net.minecraft.world.entity.ai.attributes.AttributeModifier;
//import net.minecraft.world.entity.ai.attributes.Attributes;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.ArmorItem;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.item.ArmorMaterial;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.component.DyedItemColor;
//import net.minecraft.world.item.component.ItemAttributeModifiers;
//import net.minecraft.world.phys.Vec3;
//import net.neoforged.bus.api.SubscribeEvent;
//import net.neoforged.fml.common.EventBusSubscriber;
//import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
//import net.neoforged.neoforge.common.ModConfigSpec;
//import net.neoforged.neoforge.event.ItemAttributeModifierEvent;
//import org.jspecify.annotations.NonNull;
//
//import java.util.function.Consumer;
//
//@EventBusSubscriber(modid = ThaumaturgeAdditions.MODID)
//@SuppressWarnings("removal")
//public class VoidTravellerBootsItem extends VoidGearItem implements IVisDiscountGear {
//    private static final ResourceLocation SAFE_FALL_ID = ThaumaturgeAdditions.id("void_traveller_safe_fall");
//    private static final ResourceLocation STEP_ID = ThaumaturgeAdditions.id("void_traveller_step");
//    private static final ResourceLocation JUMP_ID = ThaumaturgeAdditions.id("void_traveller_jump");
//    private static final Vec3 FORWARD = new Vec3(0.0, 0.0, 1.0);
//    private static final double WATER_ACCELERATION_DIVISOR = 4.0;
//    private static final int TICKS_PER_SECOND = 20;
//    private static final int SECONDS_PER_CHARGE = 60;
//
//    public static final AttributeModifier SAFE_FALL_MODIFIER = new AttributeModifier(
//            SAFE_FALL_ID, ThaumaturgeAdditionsServerConfig.DEFAULT_SAFE_FALL_DISTANCE_BONUS, AttributeModifier.Operation.ADD_VALUE);
//    private static final AttributeModifier STEP_MODIFIER = new AttributeModifier(
//            STEP_ID, ThaumaturgeAdditionsServerConfig.DEFAULT_STEP_HEIGHT_BONUS, AttributeModifier.Operation.ADD_VALUE);
//    private static final AttributeModifier JUMP_MODIFIER = new AttributeModifier(
//            JUMP_ID, ThaumaturgeAdditionsServerConfig.DEFAULT_JUMP_STRENGTH_BONUS, AttributeModifier.Operation.ADD_VALUE);
//
//    public VoidTravellerBootsItem(Item.Properties properties) {
//        super(TAMaterials.ARMOR_VOID_TRAVELLER_HOLDER, ArmorItem.Type.BOOTS,
//                properties.component(TTDataComponents.RECHARGEABLE.get(), new ChargeProfile(350, ChargeDisplay.ON_CHANGE)));
//    }
//
//    @SubscribeEvent
//    public static void onItemAttributeModifiers(ItemAttributeModifierEvent event) {
//        if (!(event.getItemStack().getItem() instanceof VoidTravellerBootsItem)) {
//            return;
//        }
//        if (RechargeAccess.getCharge(event.getItemStack()) <= 0) {
//            event.removeModifier(Attributes.SAFE_FALL_DISTANCE, SAFE_FALL_ID);
//            event.removeModifier(Attributes.STEP_HEIGHT, STEP_ID);
//            event.removeModifier(Attributes.JUMP_STRENGTH, JUMP_ID);
//            return;
//        }
//        replaceModifier(event, Attributes.SAFE_FALL_DISTANCE, SAFE_FALL_ID,
//                ThaumaturgeAdditionsServerConfig.DEFAULT_SAFE_FALL_DISTANCE_BONUS,
//                ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_SAFE_FALL_DISTANCE_BONUS);
//        replaceModifier(event, Attributes.STEP_HEIGHT, STEP_ID,
//                ThaumaturgeAdditionsServerConfig.DEFAULT_STEP_HEIGHT_BONUS,
//                ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_STEP_HEIGHT_BONUS);
//        replaceModifier(event, Attributes.JUMP_STRENGTH, JUMP_ID,
//                ThaumaturgeAdditionsServerConfig.DEFAULT_JUMP_STRENGTH_BONUS,
//                ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_JUMP_STRENGTH_BONUS);
//    }
//
//    private static void replaceModifier(
//            ItemAttributeModifierEvent event,
//            Holder<Attribute> attribute,
//            ResourceLocation id,
//            double defaultValue,
//            ModConfigSpec.DoubleValue configured) {
//        double amount = ThaumaturgeAdditionsServerConfig.getOrDefault(configured, defaultValue);
//        if (amount == defaultValue) {
//            return;
//        }
//        if (amount <= 0.0) {
//            event.removeModifier(attribute, id);
//            return;
//        }
//        event.replaceModifier(attribute, new AttributeModifier(id, amount, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.FEET);
//    }
//
//    public static void clientMovementTick(Player player, ItemStack boots) {
//        if (player.getAbilities().flying || player.isPassenger() || RechargeAccess.getCharge(boots) <= 0) {
//            return;
//        }
//        if (player.onGround()) {
//            if (player.zza > 0.0F) {
//                double ground = ThaumaturgeAdditionsServerConfig.getOrDefault(
//                        ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_GROUND_ACCELERATION,
//                        ThaumaturgeAdditionsServerConfig.DEFAULT_GROUND_ACCELERATION);
//                player.moveRelative((float) (player.isInWater() ? ground / WATER_ACCELERATION_DIVISOR : ground), FORWARD);
//            }
//        } else if (player.isInWater()) {
//            if (player.zza > 0.0F) {
//                player.moveRelative((float) ThaumaturgeAdditionsServerConfig.getOrDefault(
//                        ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_WATER_ACCELERATION,
//                        ThaumaturgeAdditionsServerConfig.DEFAULT_WATER_ACCELERATION), FORWARD);
//            }
//        } else if (player.xxa != 0.0F || player.zza != 0.0F) {
//            player.moveRelative((float) ThaumaturgeAdditionsServerConfig.getOrDefault(
//                            ThaumaturgeAdditionsServerConfig.VOID_TRAVELLER_BOOTS_AIR_CONTROL_BONUS,
//                            ThaumaturgeAdditionsServerConfig.DEFAULT_AIR_CONTROL_BONUS),
//                    new Vec3(player.xxa, 0.0, player.zza));
//        }
//    }
//
//    @Override
//    public void inventoryTick(
//            @NonNull ItemStack stack,
//            @NonNull Level level,
//            @NonNull Entity entity,
//            int slotId,
//            boolean isSelected) {
//        super.inventoryTick(stack, level, entity, slotId, isSelected);
//        if (!(entity instanceof ServerPlayer player) || player.getItemBySlot(EquipmentSlot.FEET) != stack) {
//            return;
//        }
//        if (player.tickCount % TICKS_PER_SECOND == 0) {
//            upkeepEnergy(stack, player);
//        }
//    }
//
//    private static void upkeepEnergy(ItemStack stack, ServerPlayer player) {
//        int energy = stack.getOrDefault(TTDataComponents.ENERGY.get(), 0);
//        if (energy > 0) {
//            stack.set(TTDataComponents.ENERGY.get(), energy - 1);
//        } else if (RechargeAccess.consumeCharge(stack, player, 1)) {
//            stack.set(TTDataComponents.ENERGY.get(), SECONDS_PER_CHARGE);
//        }
//    }
//
//    @Override
//    public @NonNull ItemAttributeModifiers getDefaultAttributeModifiers() {
//        return super.getDefaultAttributeModifiers()
//                .withModifierAdded(Attributes.SAFE_FALL_DISTANCE, SAFE_FALL_MODIFIER, EquipmentSlotGroup.FEET)
//                .withModifierAdded(Attributes.STEP_HEIGHT, STEP_MODIFIER, EquipmentSlotGroup.FEET)
//                .withModifierAdded(Attributes.JUMP_STRENGTH, JUMP_MODIFIER, EquipmentSlotGroup.FEET);
//    }
//
//    @Override
//    public int getVisDiscount(ItemStack stack) {
//        return 5;
//    }
//
//    @Override
//    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
//        consumer.accept(new IClientItemExtensions() {
//            @Override
//            public int getArmorLayerTintColor(
//                    @NonNull ItemStack stack,
//                    @NonNull LivingEntity entity,
//                    ArmorMaterial.@NonNull Layer layer,
//                    int layerIdx,
//                    int fallbackColor) {
//                return layer.dyeable() ? DyedItemColor.getOrDefault(stack, 0xFF6A3880) : -1;
//            }
//        });
//    }
//}
//