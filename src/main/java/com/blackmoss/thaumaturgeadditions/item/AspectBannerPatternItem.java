package com.blackmoss.thaumaturgeadditions.item;

import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.banner.AspectBannerPatterns;
import com.leclowndu93150.thaumaturge.api.aspect.AspectComponents;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BannerPatternItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

public class AspectBannerPatternItem extends BannerPatternItem {
    public AspectBannerPatternItem(Item.Properties properties) {
        super(TagKey.create(Registries.BANNER_PATTERN,
                        ThaumaturgeAdditions.id(AspectBannerPatterns.ASPECT_PREFIX + "aer")),
                properties);
    }

    @Override
    public @NonNull Component getName(@NonNull ItemStack stack) {
        Holder<IAspect> aspect = AspectBannerPatterns.aspectOf(stack);
        return aspect == null
                ? Component.translatable(this.getDescriptionId(), Component.translatable("tooltip.thaumaturge.aspect.unknown"))
                : Component.translatable(this.getDescriptionId(), AspectComponents.name(aspect));
    }
}
