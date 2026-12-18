//package com.blackmoss.thaumaturgeadditions.config;
//
//import net.neoforged.neoforge.common.ModConfigSpec;
//
//public final class ThaumaturgeAdditionsServerConfig {
//    public static final double DEFAULT_SAFE_FALL_DISTANCE_BONUS = 6.0;
//    public static final double DEFAULT_STEP_HEIGHT_BONUS = 0.8;
//    public static final double DEFAULT_JUMP_STRENGTH_BONUS = 0.55;
//    public static final double DEFAULT_GROUND_ACCELERATION = 0.10;
//    public static final double DEFAULT_WATER_ACCELERATION = 0.05;
//    public static final double DEFAULT_AIR_CONTROL_BONUS = 0.06;
//
//    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
//
//    public static final ModConfigSpec.BooleanValue EVERBURNING_URN_AUTO_FILL;
//    public static final ModConfigSpec.DoubleValue VOID_TRAVELLER_BOOTS_SAFE_FALL_DISTANCE_BONUS;
//    public static final ModConfigSpec.DoubleValue VOID_TRAVELLER_BOOTS_STEP_HEIGHT_BONUS;
//    public static final ModConfigSpec.DoubleValue VOID_TRAVELLER_BOOTS_JUMP_STRENGTH_BONUS;
//    public static final ModConfigSpec.DoubleValue VOID_TRAVELLER_BOOTS_GROUND_ACCELERATION;
//    public static final ModConfigSpec.DoubleValue VOID_TRAVELLER_BOOTS_WATER_ACCELERATION;
//    public static final ModConfigSpec.DoubleValue VOID_TRAVELLER_BOOTS_AIR_CONTROL_BONUS;
//    public static final ModConfigSpec SPEC;
//
//    static {
//        EVERBURNING_URN_AUTO_FILL = BUILDER
//                .comment("Everburning Urn Auto Fill")
//                .define("everburning_urn_auto_fill", false);
//
//        VOID_TRAVELLER_BOOTS_SAFE_FALL_DISTANCE_BONUS = BUILDER
//                .comment("Extra safe fall distance, vanilla is 3")
//                .defineInRange("void_traveller_boots_modifier.safe_fall_distance_bonus", DEFAULT_SAFE_FALL_DISTANCE_BONUS, 0.0, 100.0);
//        VOID_TRAVELLER_BOOTS_STEP_HEIGHT_BONUS = BUILDER
//                .comment("Extra step height, 0.4 is enough to walk up a full block")
//                .defineInRange("void_traveller_boots_modifier.step_height_bonus", DEFAULT_STEP_HEIGHT_BONUS, 0.0, 5.0);
//        VOID_TRAVELLER_BOOTS_JUMP_STRENGTH_BONUS = BUILDER
//                .comment("Extra jump strength, vanilla is 0.42")
//                .defineInRange("void_traveller_boots_modifier.jump_strength_bonus", DEFAULT_JUMP_STRENGTH_BONUS, 0.0, 2.0);
//        VOID_TRAVELLER_BOOTS_GROUND_ACCELERATION = BUILDER
//                .comment("Extra forward acceleration on ground, 0.05 roughly doubles vanilla ground speed")
//                .defineInRange("void_traveller_boots_modifier.ground_acceleration", DEFAULT_GROUND_ACCELERATION, 0.0, 1.0);
//        VOID_TRAVELLER_BOOTS_WATER_ACCELERATION = BUILDER
//                .comment("Extra forward acceleration while swimming")
//                .defineInRange("void_traveller_boots_modifier.water_acceleration", DEFAULT_WATER_ACCELERATION, 0.0, 1.0);
//        VOID_TRAVELLER_BOOTS_AIR_CONTROL_BONUS = BUILDER
//                .comment("Extra air control while airborne")
//                .defineInRange("void_traveller_boots_modifier.air_control_bonus", DEFAULT_AIR_CONTROL_BONUS, 0.0, 1.0);
//
//        SPEC = BUILDER.build();
//    }
//
//    public static double getOrDefault(ModConfigSpec.DoubleValue value, double fallback) {
//        try {
//            return value.get();
//        } catch (IllegalStateException exception) {
//            return fallback;
//        }
//    }
//}
//