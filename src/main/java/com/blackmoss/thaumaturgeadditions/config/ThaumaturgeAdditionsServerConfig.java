package com.blackmoss.thaumaturgeadditions.config;

import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.Property;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public final class ThaumaturgeAdditionsServerConfig {
    public static final double DEFAULT_SAFE_FALL_DISTANCE_BONUS = 6.0;
    public static final double DEFAULT_STEP_HEIGHT_BONUS = 0.8;
    public static final double DEFAULT_JUMP_STRENGTH_BONUS = 0.55;
    public static final double DEFAULT_GROUND_ACCELERATION = 0.10;
    public static final double DEFAULT_WATER_ACCELERATION = 0.05;
    public static final double DEFAULT_AIR_CONTROL_BONUS = 0.06;

    private static final String CATEGORY = "void_traveller_boots_modifier";
    private static final String LANGUAGE_PREFIX = "thaumaturgeadditions.configuration." + CATEGORY;

    private static Configuration config;
    private static ConfigCategory category;

    private static double safeFallDistanceBonus = DEFAULT_SAFE_FALL_DISTANCE_BONUS;
    private static double stepHeightBonus = DEFAULT_STEP_HEIGHT_BONUS;
    private static double jumpStrengthBonus = DEFAULT_JUMP_STRENGTH_BONUS;
    private static double groundAcceleration = DEFAULT_GROUND_ACCELERATION;
    private static double waterAcceleration = DEFAULT_WATER_ACCELERATION;
    private static double airControlBonus = DEFAULT_AIR_CONTROL_BONUS;

    public static void load(FMLPreInitializationEvent event) {
        config = new Configuration(event.getSuggestedConfigurationFile());
        config.load();
        category = config.getCategory(CATEGORY);
        category.setLanguageKey(LANGUAGE_PREFIX);
        loadValues();
        if (config.hasChanged()) {
            config.save();
        }
    }

    public static void reload() {
        if (config == null) {
            return;
        }
        loadValues();
        if (config.hasChanged()) {
            config.save();
        }
    }

    public static ConfigCategory getConfigCategory() {
        return category;
    }

    private static void loadValues() {
        safeFallDistanceBonus = getDouble(config, "safe_fall_distance_bonus",
                DEFAULT_SAFE_FALL_DISTANCE_BONUS, 0.0, 100.0,
                "Extra safe fall distance, vanilla is 3");
        stepHeightBonus = getDouble(config, "step_height_bonus",
                DEFAULT_STEP_HEIGHT_BONUS, 0.0, 5.0,
                "Extra step height, 0.4 is enough to walk up a full block");
        jumpStrengthBonus = getDouble(config, "jump_strength_bonus",
                DEFAULT_JUMP_STRENGTH_BONUS, 0.0, 2.0,
                "Extra jump strength, vanilla is 0.42");
        groundAcceleration = getDouble(config, "ground_acceleration",
                DEFAULT_GROUND_ACCELERATION, 0.0, 1.0,
                "Extra forward acceleration on ground, 0.05 roughly doubles vanilla ground speed");
        waterAcceleration = getDouble(config, "water_acceleration",
                DEFAULT_WATER_ACCELERATION, 0.0, 1.0,
                "Extra forward acceleration while swimming");
        airControlBonus = getDouble(config, "air_control_bonus",
                DEFAULT_AIR_CONTROL_BONUS, 0.0, 1.0,
                "Extra air control while airborne");
    }

    private static double getDouble(
            Configuration config,
            String key,
            double defaultValue,
            double min,
            double max, String comment) {
        Property property = config.get(CATEGORY, key, defaultValue, comment, min, max);
        property.setLanguageKey(LANGUAGE_PREFIX + "." + key);
        return property.getDouble(defaultValue);
    }

    public static double getSafeFallDistanceBonus() {
        return safeFallDistanceBonus;
    }

    public static double getStepHeightBonus() {
        return stepHeightBonus;
    }

    public static double getJumpStrengthBonus() {
        return jumpStrengthBonus;
    }

    public static double getGroundAcceleration() {
        return groundAcceleration;
    }

    public static double getWaterAcceleration() {
        return waterAcceleration;
    }

    public static double getAirControlBonus() {
        return airControlBonus;
    }
}
