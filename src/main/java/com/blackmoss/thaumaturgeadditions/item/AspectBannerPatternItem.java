package com.blackmoss.thaumaturgeadditions.item;

import com.blackmoss.thaumaturgeadditions.banner.AspectBannerPatterns;
import com.leclowndu93150.thaumaturge.api.aspect.AspectComponents;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

public class AspectBannerPatternItem extends Item {
    public AspectBannerPatternItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull Component getName(@NonNull ItemStack stack) {
        Holder<IAspect> aspect = AspectBannerPatterns.aspectOf(stack);
        return aspect == null
                ? Component.translatable(this.descriptionId, Component.translatable("tooltip.thaumaturge.aspect.unknown"))
                : Component.translatable(this.descriptionId, AspectComponents.name(aspect));
    }
}
