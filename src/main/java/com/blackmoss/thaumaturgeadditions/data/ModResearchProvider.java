package com.blackmoss.thaumaturgeadditions.data;

import com.blackmoss.lazycat.thaumaturge.research.LazyCatResearchProvider;
import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.registry.TAItems;
import com.blackmoss.thaumaturgeadditions.registry.TAResearchCategories;
import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.api.aspect.TTAspects;
import com.leclowndu93150.thaumaturge.api.capability.KnowledgeType;
import com.leclowndu93150.thaumaturge.api.research.ResearchIcon;
import com.leclowndu93150.thaumaturge.api.research.TTResearchCategories;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.Tags;

public final class ModResearchProvider extends LazyCatResearchProvider {
    public ModResearchProvider(PackOutput output) {
        super(output, ThaumaturgeAdditions.MODID);
    }

    @Override
    protected void addResearch() {
        backpackUpgrades();

        context.category(ThaumaturgeAdditions.MODID)
                .background("thaumaturge:textures/block/alchemical_construct.png")
                .index(8)
                .formula(TTAspects.AER)
                .formula(TTAspects.TERRA)
                .formula(TTAspects.IGNIS)
                .formula(TTAspects.AQUA)
                .formula(TTAspects.ORDO)
                .formula(TTAspects.PERDITIO)
                .requiredResearch(TTIds.rl("first_steps"))
                .save();

        // 永燃之瓮
        context.entry(TTResearchCategories.ALCHEMY, "everburning_urn")
                .parent(TTIds.rl("everfull_urn"))
                .position(-2, 4)
                .icon(TAItems.EVERBURNING_URN)

                .stage()
                .requiredKnowledge(KnowledgeType.THEORY, TTResearchCategories.ALCHEMY)
                .obtain(TTItems.EVERFULL_URN)
                .end()

                .stage()
                .recipes("thaumaturgeadditions:infusion/everburning_urn")
                .end()

                .noteAspect(TTAspects.IGNIS, 5)
                .noteAspect(TTAspects.TERRA, 3)
                .noteAspect(TTAspects.VACUOS, 2)
                .complexity(2)
                .save();

        // 虚空旅行者之靴
        context.entry(TTResearchCategories.ELDRITCH, "void_traveller_boots")
                .parent(TTIds.rl("void_robe_armor"))
                .parent(TTIds.rl("boots_traveller"))
                .position(-1, 4)
                .icon(TAItems.VOID_TRAVELLER_BOOTS)

                .stage()
                .requiredKnowledge(KnowledgeType.THEORY, TTResearchCategories.INFUSION)
                .requiredKnowledge(KnowledgeType.OBSERVATION, TTResearchCategories.ELDRITCH)
                .warp(1)
                .end()

                .stage()
                .recipes("thaumaturgeadditions:infusion/void_traveller_boots",
                        "thaumaturgeadditions:void_traveller_boots_dyed")
                .end()

                .noteAspect(TTAspects.MOTUS, 3)
                .noteAspect(TTAspects.VOLATUS, 3)
                .noteAspect(TTAspects.AQUA, 3)
                .noteAspect(TTAspects.VACUOS, 6)
                .noteAspect(TTAspects.FABRICO, 4)
                .complexity(3)
                .save();

        // 核心效果：世界盐
        context.entry(TAResearchCategories.THAUMATURGE_ADDITIONS, "salis_mundus_focus")
                .parent(TTIds.rl("focus_elemental"))
                .position(-2, 2)
                .icon(ResearchIcon.ofFocus(ThaumaturgeAdditions.id("salis_mundus")))

                .stage()
                .requiredKnowledge(KnowledgeType.THEORY, TTResearchCategories.AUROMANCY)
                .obtain(TTItems.SALIS_MUNDUS)
                .end()

                .stage()
                .end()
                .noteAspect(TTAspects.IGNIS, 4)
                .noteAspect(TTAspects.GELUM, 4)
                .noteAspect(TTAspects.TERRA, 4)
                .complexity(2)
                .save();

        // 饕餮陷阱箱
        context.entry(TTResearchCategories.ARTIFICE, "hungry_trapped_chest")
                .parent(TTIds.rl("hungry_chest"))
                .position(3, 3)
                .icon(TAItems.HUNGRY_TRAPPED_CHEST)

                .stage()
                .obtain(Tags.Items.CHESTS_TRAPPED)
                .obtain(Items.TRIPWIRE_HOOK)
                .requiredKnowledge(KnowledgeType.OBSERVATION, TTResearchCategories.GOLEMANCY)
                .end()

                .stage()
                .recipes("thaumaturgeadditions:arcane_workbench/hungry_trapped_chest")
                .end()

                .noteAspect(TTAspects.DESIDERIUM, 3)
                .noteAspect(TTAspects.VACUOS, 3)
                .complexity(1)
                .save();

        // 彩虹笔与墨
        context.entry(TAResearchCategories.THAUMATURGE_ADDITIONS, "rainbow_scribing_tools")
                .parent(TTIds.rl("research"))
                .parent(TTIds.rl("base_infusion"))
                .position(2, 0)
                .icon(TAItems.RAINBOW_SCRIBING_TOOLS)

                .stage()
                .requiredKnowledge(KnowledgeType.THEORY, TTResearchCategories.INFUSION)
                .obtain(TTItems.SCRIBING_TOOLS)
                .obtain(Tags.Items.DYES_BLACK)
                .obtain(Tags.Items.DYES_RED)
                .obtain(Tags.Items.DYES_GREEN)
                .obtain(Tags.Items.DYES_BROWN)
                .obtain(Tags.Items.DYES_BLUE)
                .obtain(Tags.Items.DYES_PURPLE)
                .obtain(Tags.Items.DYES_CYAN)
                .obtain(Tags.Items.DYES_LIGHT_GRAY)
                .obtain(Tags.Items.DYES_GRAY)
                .obtain(Tags.Items.DYES_PINK)
                .obtain(Tags.Items.DYES_LIME)
                .obtain(Tags.Items.DYES_YELLOW)
                .obtain(Tags.Items.DYES_LIGHT_BLUE)
                .obtain(Tags.Items.DYES_MAGENTA)
                .obtain(Tags.Items.DYES_ORANGE)
                .obtain(Tags.Items.DYES_WHITE)
                .end()

                .stage()
                .recipes(
                        "thaumaturgeadditions:infusion/rainbow_scribing_tools",
                        "thaumaturgeadditions:rainbow_scribing_tools_alt")
                .end()

                .noteAspect(TTAspects.ORDO, 3)
                .noteAspect(TTAspects.FABRICO, 4)
                .complexity(3)
                .save();

        // 压缩炼金
        context.entry(TTResearchCategories.ALCHEMY, "compression_purification")
                .parent(TTIds.rl("metal_purification"))
                .position(2, 6)
                .icon(Items.IRON_BLOCK)

                .stage()
                .requiredKnowledge(KnowledgeType.THEORY, TTResearchCategories.ALCHEMY)
                .requiredKnowledge(KnowledgeType.THEORY, TAResearchCategories.THAUMATURGE_ADDITIONS)
                .end()
                .stage()
                .recipes("thaumaturgeadditions:crucible/raw_iron_block_to_cluster",
                        "thaumaturgeadditions:crucible/raw_gold_block_to_cluster",
                        "thaumaturgeadditions:crucible/raw_copper_block_to_cluster",
                        "thaumaturgeadditions:crucible/raw_tin_block_to_cluster",
                        "thaumaturgeadditions:crucible/raw_silver_block_to_cluster",
                        "thaumaturgeadditions:crucible/raw_lead_block_to_cluster",
                        "thaumaturgeadditions:crucible/raw_cinnabar_block_to_cluster")
                .end()
                .noteAspect(TTAspects.METALLUM, 18)
                .noteAspect(TTAspects.PERDITIO, 12)
                .noteAspect(TTAspects.ALKIMIA, 9)
                .complexity(3)
                .save();


        // 要素旗帜图案
        context.entry(TAResearchCategories.THAUMATURGE_ADDITIONS, "aspect_banner_pattern")
                .position(2, 2)
                .icon(TAItems.ASPECT_BANNER_PATTERN)
                .parent(TTIds.rl("warded_jars"))

                .stage()
                .requiredKnowledge(KnowledgeType.THEORY, TAResearchCategories.THAUMATURGE_ADDITIONS)
                .obtain(ItemTags.LOOM_PATTERNS)
                .end()

                .stage()
                .recipe("thaumaturgeadditions:arcane_workbench/aspect_banner_pattern/aer")
                .end()
                .noteAspect(TTAspects.AER)
                .noteAspect(TTAspects.TERRA)
                .complexity(1)
                .save();
    }

    // 背包升级
    private void backpackUpgrades() {
        String sb = "sophisticatedbackpacks";
        String tb = "travelersbackpack";

        // SB 工作台
        context.entry(TAResearchCategories.THAUMATURGE_ADDITIONS, sb + "_arcane_workbench_upgrade")
                .position(3, -3)
                .ifModLoaded(sb)
                .icon(TAItems.SOPHISTICATED_BACKPACKS_ARCANE_WORKBENCH_UPGRADE)
                .stage()
                .requiredKnowledge(KnowledgeType.THEORY, TTResearchCategories.BASICS)
                .requiredKnowledge(KnowledgeType.THEORY, TAResearchCategories.THAUMATURGE_ADDITIONS)
                .obtain(sb + ":crafting_upgrade")
                .end()
                .stage()
                .recipes("thaumaturgeadditions:arcane_workbench/%s_arcane_workbench_upgrade".formatted(sb))
                .end()
                .save();

        // SB 充能版
        context.entry(TAResearchCategories.THAUMATURGE_ADDITIONS, sb + "_arcane_charger_upgrade")
                .parent("thaumaturgeadditions:%s_arcane_workbench_upgrade".formatted(sb))
                .parent(TTIds.rl("workbench_charger"))
                .position(5, -3)
                .ifModLoaded(sb)
                .icon(TAItems.SOPHISTICATED_BACKPACKS_ARCANE_CHARGER_UPGRADE)
                .stage()
                .requiredKnowledge(KnowledgeType.THEORY, TTResearchCategories.BASICS)
                .requiredKnowledge(KnowledgeType.THEORY, TAResearchCategories.THAUMATURGE_ADDITIONS)
                .obtain(TTItems.ARCANE_WORKBENCH_CHARGER)
                .end()
                .stage()
                .recipes("thaumaturgeadditions:arcane_workbench/%s_arcane_charger_upgrade".formatted(sb))
                .end()
                .save();

        // TB 工作台
        context.entry(TAResearchCategories.THAUMATURGE_ADDITIONS, tb + "_arcane_workbench_upgrade")
                .position(3, -1)
                .ifModLoaded(tb)
                .icon(TAItems.TRAVELERS_BACKPACK_ARCANE_WORKBENCH_UPGRADE)
                .stage()
                .requiredKnowledge(KnowledgeType.THEORY, TTResearchCategories.BASICS)
                .requiredKnowledge(KnowledgeType.THEORY, TAResearchCategories.THAUMATURGE_ADDITIONS)
                .obtain(tb + ":crafting_upgrade")
                .end()
                .stage()
                .recipes("thaumaturgeadditions:arcane_workbench/%s_arcane_workbench_upgrade".formatted(tb))
                .end()
                .save();

        // TB 充能版
        context.entry(TAResearchCategories.THAUMATURGE_ADDITIONS, tb + "_arcane_charger_upgrade")
                .parent("thaumaturgeadditions:%s_arcane_workbench_upgrade".formatted(tb))
                .parent(TTIds.rl("workbench_charger"))
                .position(5, -1)
                .ifModLoaded(tb)
                .icon(TAItems.SOPHISTICATED_BACKPACKS_ARCANE_CHARGER_UPGRADE)
                .stage()
                .requiredKnowledge(KnowledgeType.THEORY, TTResearchCategories.BASICS)
                .requiredKnowledge(KnowledgeType.THEORY, TAResearchCategories.THAUMATURGE_ADDITIONS)
                .obtain(TTItems.ARCANE_WORKBENCH_CHARGER)
                .end()
                .stage()
                .recipes("thaumaturgeadditions:arcane_workbench/%s_arcane_charger_upgrade".formatted(tb))
                .end()
                .save();
    }
}
