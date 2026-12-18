//package com.blackmoss.thaumaturgeadditions.data;
//
//import com.blackmoss.thaumaturgeadditions.registry.TABlocks;
//import net.minecraft.core.HolderLookup;
//import net.minecraft.data.loot.BlockLootSubProvider;
//import net.minecraft.world.flag.FeatureFlags;
//import net.minecraft.world.level.block.Block;
//import org.jspecify.annotations.NonNull;
//
//import java.util.Set;
//
//public final class ModBlockLootSubProvider extends BlockLootSubProvider {
//    public ModBlockLootSubProvider(HolderLookup.Provider registries) {
//        super(Set.of(), FeatureFlags.DEFAULT_FLAGS, registries);
//    }
//
//    @Override
//    protected @NonNull Iterable<Block> getKnownBlocks() {
//        return TABlocks.BLOCKS.getEntries().stream().map(holder -> (Block) holder.value()).toList();
//    }
//
//    @Override
//    protected void generate() {
//        dropSelf(TABlocks.VOID_BRAIN_JAR.get());
//        dropSelf(TABlocks.EVERBURNING_URN.get());
//        dropSelf(TABlocks.HUNGRY_TRAPPED_CHEST.get());
//    }
//}
//