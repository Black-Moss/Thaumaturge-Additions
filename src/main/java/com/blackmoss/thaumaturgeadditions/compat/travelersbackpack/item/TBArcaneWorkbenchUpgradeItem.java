//package com.blackmoss.thaumaturgeadditions.compat.travelersbackpack.item;
//
//import com.blackmoss.thaumaturgeadditions.compat.travelersbackpack.upgrades.TBArcaneWorkbenchUpgrade;
//import com.tiviacz.travelersbackpack.init.ModDataComponents;
//import com.tiviacz.travelersbackpack.inventory.UpgradeManager;
//import com.tiviacz.travelersbackpack.inventory.upgrades.UpgradeBase;
//import com.tiviacz.travelersbackpack.item.upgrade.UpgradeItem;
//import com.tiviacz.travelersbackpack.util.ContainerContentsHelper;
//import net.minecraft.ChatFormatting;
//import net.minecraft.core.NonNullList;
//import net.minecraft.network.chat.Component;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.TooltipFlag;
//import net.minecraft.world.item.component.ItemContainerContents;
//import net.minecraft.world.item.component.TooltipDisplay;
//import org.apache.commons.lang3.function.TriFunction;
//
//import java.util.Optional;
//import java.util.function.Consumer;
//
//public class TBArcaneWorkbenchUpgradeItem extends UpgradeItem {
//    public TBArcaneWorkbenchUpgradeItem(Properties properties) {
//        super(properties, null);
//    }
//
//    @Override
//    public boolean isTickingUpgrade() {
//        return true;
//    }
//
//    @Override
//    public boolean requiresEquippedBackpack() {
//        return false;
//    }
//
//    @Override
//    public Class<? extends UpgradeBase<?>> getUpgradeClass() {
//        return TBArcaneWorkbenchUpgrade.class;
//    }
//
//    @Override
//    public TriFunction<UpgradeManager, Integer, ItemStack, Optional<? extends UpgradeBase<?>>> getUpgrade() {
//        return (upgradeManager, dataHolderSlot, provider) -> {
//            ItemContainerContents contents = provider.getOrDefault(ModDataComponents.BACKPACK_CONTAINER, ItemContainerContents.EMPTY);
//            NonNullList<ItemStack> items = ContainerContentsHelper.getItems(contents, TBArcaneWorkbenchUpgrade.SIZE);
//            return Optional.of(new TBArcaneWorkbenchUpgrade(upgradeManager, dataHolderSlot, items));
//        };
//    }
//
//    @Override
//    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltip, TooltipFlag flag) {
//        super.appendHoverText(stack, context, tooltipDisplay, tooltip, flag);
//        tooltip.accept(Component.translatable("item.travelersbackpack.arcane_workbench_upgrade_tooltip")
//                .withStyle(ChatFormatting.BLUE));
//    }
//}
