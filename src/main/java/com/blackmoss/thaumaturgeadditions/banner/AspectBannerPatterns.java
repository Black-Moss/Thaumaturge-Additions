package com.blackmoss.thaumaturgeadditions.banner;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BannerPatternLayers;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public final class AspectBannerPatterns {
    public static final String ASPECT_PREFIX = "aspect/";
    private static final String SPRITE_PREFIX = "entity/banner/aspect/";
    private static final String SHIELD_SPRITE_PREFIX = "entity/shield/aspect/";
    private static final String TRANSLATION_KEY = "block.minecraft.banner.aspect";

    public static Holder<BannerPattern> patternForAspect(String tag) {
        if (tag == null || tag.isEmpty()) {
            throw new IllegalArgumentException("aspect tag must not be empty");
        }
        return Holder.direct(new BannerPattern(ThaumaturgeAdditions.id(ASPECT_PREFIX + tag), TRANSLATION_KEY));
    }

    public static ResourceLocation spriteId(String tag) {
        if (tag == null || tag.isEmpty()) {
            throw new IllegalArgumentException("aspect tag must not be empty");
        }
        return ThaumaturgeAdditions.id(SPRITE_PREFIX + tag);
    }

    public static ResourceLocation shieldSpriteId(String tag) {
        if (tag == null || tag.isEmpty()) {
            throw new IllegalArgumentException("aspect tag must not be empty");
        }
        return ThaumaturgeAdditions.id(SHIELD_SPRITE_PREFIX + tag);
    }

    @Nullable
    public static String aspectTag(ResourceLocation assetId) {
        if (assetId == null || !ThaumaturgeAdditions.MODID.equals(assetId.getNamespace())) {
            return null;
        }
        String path = assetId.getPath();
        if (!path.startsWith(ASPECT_PREFIX)) {
            return null;
        }
        String tag = path.substring(ASPECT_PREFIX.length());
        return tag.isEmpty() ? null : tag;
    }

    @Nullable
    public static String aspectTag(Holder<BannerPattern> pattern) {
        if (pattern == null || !pattern.isBound()) {
            return null;
        }
        return aspectTag(pattern.value().assetId());
    }

    @Nullable
    public static Holder<IAspect> resolveAspect(HolderLookup.Provider registries, String tag) {
        if (registries == null || tag == null || tag.isEmpty()) {
            return null;
        }
        return registries.lookup(IAspect.REGISTRY_KEY)
                .flatMap(lookup -> lookup.listElements()
                        .filter(holder -> holder.isBound() && tag.equals(holder.value().tag()))
                        .findFirst()).orElse(null);
    }

    @Nullable
    public static Holder<IAspect> aspectOf(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return null;
        }
        AspectInstance instance = stack.get(TTDataComponents.CRYSTAL_ASPECT.get());
        return instance != null ? instance.aspect() : null;
    }

    public static void applyAspect(ItemStack banner, @Nullable Holder<IAspect> aspect, @Nullable DyeColor color) {
        if (banner == null || banner.isEmpty() || aspect == null || !aspect.isBound()) {
            return;
        }
        String tag = aspect.value().tag();
        if (tag == null || tag.isEmpty()) {
            return;
        }
        Holder<BannerPattern> pattern = patternForAspect(tag);
        DyeColor dye = color != null ? color : DyeColor.WHITE;
        banner.update(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY,
                layers -> new BannerPatternLayers(appendLayer(layers, pattern, dye)));
        banner.set(TTDataComponents.CRYSTAL_ASPECT.get(), new AspectInstance(aspect, 1));
    }

    private static List<BannerPatternLayers.Layer> appendLayer(
            BannerPatternLayers layers,
            Holder<BannerPattern> pattern,
            DyeColor color) {
        List<BannerPatternLayers.Layer> result = new ArrayList<>(layers.layers());
        if (!result.isEmpty() && aspectTag(result.getLast().pattern()) != null) {
            result.set(result.size() - 1, new BannerPatternLayers.Layer(pattern, color));
        } else {
            result.add(new BannerPatternLayers.Layer(pattern, color));
        }
        return result;
    }
}
