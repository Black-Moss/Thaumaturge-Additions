//package com.blackmoss.thaumaturgeadditions.compat.sophisticatedbackpacks.upgrades;
//
//import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
//import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
//import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
//import com.leclowndu93150.thaumaturge.api.recipe.IArcaneCraftingStore;
//import com.leclowndu93150.thaumaturge.api.transaction.RootCommitJournal;
//import com.leclowndu93150.thaumaturge.api.transaction.TransactionContext;
//import com.leclowndu93150.thaumaturge.content.taint.item.ItemEssentiaCrystal;
//import net.minecraft.core.Holder;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.ItemStack;
//import net.p3pp3rf1y.sophisticatedcore.inventory.StatefulComponentItemHandler;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Objects;
//
//@SuppressWarnings("unused")
//public final class SBArcaneWorkbenchCraftingStore implements IArcaneCraftingStore {
//    private final StatefulComponentItemHandler items;
//    private final Player player;
//    private final int left;
//    private final int top;
//    private final int width;
//    private final int height;
//
//    public SBArcaneWorkbenchCraftingStore(
//            StatefulComponentItemHandler items,
//            Player player,
//            int left, int top, int width, int height) {
//        this.items = Objects.requireNonNull(items, "items");
//        this.player = Objects.requireNonNull(player, "player");
//        this.left = left;
//        this.top = top;
//        this.width = width;
//        this.height = height;
//    }
//
//    private static String idOf(ItemStack stack) {
//        return stack.isEmpty() ? "empty" : BuiltInRegistries.ITEM.getKey(stack.getItem()) + "x" + stack.getCount();
//    }
//
//    @Override
//    public boolean consume(Consumption consumption, TransactionContext transaction) {
//        Objects.requireNonNull(consumption, "consumption");
//        Objects.requireNonNull(transaction, "transaction");
//        if (!gridMatches(consumption.grid())) {
//            return false;
//        }
//        List<ItemStack> overflow = new ArrayList<>();
//        for (int y = 0; y < this.height; y++) {
//            for (int x = 0; x < this.width; x++) {
//                consumeGridSlot(x, y, consumption, overflow);
//            }
//        }
//        if (!consumeCrystals(consumption.crystals())) {
//            return false;
//        }
//        replaceWand(consumption.wand());
//        if (!overflow.isEmpty()) {
//            new RootCommitJournal(() -> overflow.forEach(stack -> this.player.getInventory().placeItemBackInInventory(stack))).updateSnapshots(transaction);
//        }
//        return true;
//    }
//
//    private boolean gridMatches(List<ItemStack> grid) {
//        if (grid.size() != this.width * this.height) {
//            return false;
//        }
//        for (int slot = 0; slot < SBArcaneWorkbenchUpgradeWrapper.GRID_SLOTS; slot++) {
//            int x = slot % SBArcaneWorkbenchUpgradeWrapper.GRID_WIDTH - this.left;
//            int y = slot / SBArcaneWorkbenchUpgradeWrapper.GRID_WIDTH - this.top;
//            boolean inside = x >= 0 && x < this.width && y >= 0 && y < this.height;
//            ItemStack expected = inside ? grid.get(x + y * this.width) : ItemStack.EMPTY;
//            ItemStack actual = getStack(slot);
//            if (!ItemStack.matches(actual, expected)) {
//                return false;
//            }
//        }
//        return true;
//    }
//
//    private void consumeGridSlot(int x, int y, Consumption consumption, List<ItemStack> overflow) {
//        int compact = x + y * this.width;
//        int slot = x + this.left + (y + this.top) * SBArcaneWorkbenchUpgradeWrapper.GRID_WIDTH;
//        ItemStack current = getStack(slot);
//        if (current.isEmpty()) {
//            return;
//        }
//        if (this.items.extractItem(slot, 1, false).isEmpty()) {
//            return;
//        }
//        ItemStack remainder = compact < consumption.remainders().size() ? consumption.remainders().get(compact) : ItemStack.EMPTY;
//        if (remainder.isEmpty()) {
//            return;
//        }
//        ItemStack leftOver = getStack(slot);
//        if (leftOver.isEmpty() || ItemStack.isSameItemSameComponents(leftOver, remainder)) {
//            this.items.insertItem(slot, remainder, false);
//        } else {
//            overflow.add(remainder.copy());
//        }
//    }
//
//    private boolean consumeCrystals(AspectList crystals) {
//        for (AspectInstance entry : crystals.entries()) {
//            int needed = entry.amount();
//            for (int index = 0; index < SBArcaneWorkbenchUpgradeWrapper.CRYSTAL_SLOTS && needed > 0; index++) {
//                int slot = SBArcaneWorkbenchUpgradeWrapper.CRYSTAL_START + index;
//                ItemStack crystal = getStack(slot);
//                if (crystal.isEmpty() || !(crystal.getItem() instanceof ItemEssentiaCrystal)) {
//                    continue;
//                }
//                Holder<IAspect> aspect = ItemEssentiaCrystal.aspectOf(crystal);
//                if (aspect == null || !aspect.value().tag().equals(entry.aspect().value().tag())) {
//                    continue;
//                }
//                int removed = Math.min(needed, crystal.getCount());
//                needed -= this.items.extractItem(slot, removed, false).getCount();
//            }
//            if (needed > 0) {
//                return false;
//            }
//        }
//        return true;
//    }
//
//    private void replaceWand(ItemStack wand) {
//        int slot = SBArcaneWorkbenchUpgradeWrapper.WAND_SLOT;
//        ItemStack current = getStack(slot);
//        if (ItemStack.matches(current, wand)) {
//            return;
//        }
//        if (!current.isEmpty()) {
//            this.items.extractItem(slot, current.getCount(), false);
//        }
//        if (!wand.isEmpty()) {
//            this.items.insertItem(slot, wand, false);
//        }
//    }
//
//    private ItemStack getStack(int slot) {
//        return this.items.getStackInSlot(slot);
//    }
//}
//