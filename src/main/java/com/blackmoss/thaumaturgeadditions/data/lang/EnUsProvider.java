package com.blackmoss.thaumaturgeadditions.data.lang;

import com.blackmoss.lazycat.lang.LazyCatLanguageProvider;
import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.registry.TABlocks;
import com.blackmoss.thaumaturgeadditions.registry.TACreativeModeTabs;
import com.blackmoss.thaumaturgeadditions.registry.TAItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;

public class EnUsProvider extends LazyCatLanguageProvider {
    public EnUsProvider(PackOutput output) {
        super(output, ThaumaturgeAdditions.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addCreativeModeTab(TACreativeModeTabs.THAUMATURGE_ADDITIONS.get(), "Thaumaturge Additions");
        research();
        configuration();

        addItem(TAItems.VOID_TRAVELLER_BOOTS, "Void Traveller's Boots");
        addItem(TAItems.RAINBOW_SCRIBING_TOOLS, "Rainbow Scribing Tools");
        addItem(TAItems.SOPHISTICATED_BACKPACKS_ARCANE_WORKBENCH_UPGRADE, "Sophisticated Backpack Arcane Workbench Upgrade");
        addItem(TAItems.TRAVELERS_BACKPACK_ARCANE_WORKBENCH_UPGRADE, "Traveler's Backpack Arcane Workbench Upgrade");
        addItem(TAItems.SOPHISTICATED_BACKPACKS_ARCANE_CHARGER_UPGRADE, "Sophisticated Backpack Arcane Charger Upgrade");
        addItem(TAItems.TRAVELERS_BACKPACK_ARCANE_CHARGER_UPGRADE, "Traveler's Backpack Arcane Charger Upgrade");
        addItem(TAItems.ASPECT_BANNER_PATTERN, "%s Aspect Banner Pattern");
        aspectBannerPatterns();

        addBlock(TABlocks.VOID_BRAIN_JAR, "Void Brain in a Jar");
        addBlock(TABlocks.EVERBURNING_URN, "Everburning Urn");
        addBlock(TABlocks.HUNGRY_TRAPPED_CHEST, "Trapped Hungry Chest");
        add("gui.thaumaturgeadditions.large_hungry_chest.title", "Large Hungry Chest");
        add("gui.thaumaturgeadditions.large_hungry_trapped_chest.title", "Large Hungry Trapped Chest");

        add("focus.thaumaturgeadditions.salis_mundus.name", "Salis Mundus");
        add("focus.thaumaturgeadditions.salis_mundus.text", "A focus-form of magical dust: triggers transmutations on certain blocks without consuming Salis Mundus.");
        add("spell.thaumaturgeadditions.salis_mundus.name", "Salis Mundus");
        add("spell.thaumaturgeadditions.salis_mundus.desc", "Cast on a block to transmute it according to that block's transmutation recipe, without spending Salis Mundus.");

        add("screen.thaumaturgeadditions.arcane_workbench_upgrade", "Arcane Workbench");
        add("item.thaumaturgeadditions.sophisticatedbackpacks_arcane_workbench_upgrade.tooltip", "Consume the aura of the chunk to craft the arcane recipes anytime, anywhere, just like an Arcane Workbench!");
        add("item.travelersbackpack.arcane_workbench_upgrade_tooltip", "Consume the aura of the chunk to craft the arcane recipes anytime, anywhere, just like an Arcane Workbench!");
        add("item.thaumaturgeadditions.sophisticatedbackpacks_arcane_charger_upgrade.tooltip", "Let Arcane Workbench Upgrade draw vis from the surrounding 3x3 chunks.");
        add("item.travelersbackpack.arcane_charger_upgrade_tooltip", "Let Arcane Workbench Upgrade draw vis from the surrounding 3x3 chunks.");
    }

    private void aspectBannerPatterns() {
        String[] colors = {
                "White",
                "Orange",
                "Magenta",
                "Light Blue",
                "Yellow",
                "Lime",
                "Pink",
                "Gray",
                "Light Gray",
                "Cyan",
                "Purple",
                "Blue",
                "Brown",
                "Green",
                "Red",
                "Black"
        };
        DyeColor[] dyes = DyeColor.values();
        for (int i = 0; i < dyes.length; i++) {
            add("block.minecraft.banner.aspect." + dyes[i].getName(), colors[i] + " %s Aspect Sigil");
        }
        add("item.thaumaturgeadditions.aspect_banner_pattern.desc", "Aspect Sigil");
    }

    private void research() {
        addResearchCategory(ThaumaturgeAdditions.MODID, "Thaumaturge Additions");

        addResearch("void_traveller_boots", "Void Traveller's Boots",
                "I've worn these boots for a while now, and I'm really tired of having to re-craft them every time they break. Since the Void Metal can repair itself, why not combine the two?",
                "These boots are powered by the Void, and will make your travels even more efficient." +
                        "<BR>They grant the same boons as a normal pair of Traveller's Boots, but twice as potent! They also repair themselves and hold far more Vis - yet they leave the wearer even more vulnerable to Warp..." +
                        "<BR>By the way, these boots can be dyed!");
        addResearchMeme("void_traveller_boots", "Walking on thin void");

        addResearch("salis_mundus_focus", "Focus Effect: Salis Mundus",
                "Although Salis Mundus is cheap, it's also a lot of salt. Every time I need to build something, I'll always be short on it." +
                        "<BR>It's just a formality to apply some magic to it, why not just smelt it?",
                "A focus version of the magical dust. Triggers transmutations on certain blocks without consuming Salis Mundus." +
                        "<BR>Nothing more to it than that.");
        addResearchMeme("salis_mundus_focus", "Too salty");

        addResearch("everburning_urn", "Everburning Urn",
                "The Everfull Urn is an incredibly useful device, but I'm convinced that I can do better. Something similar, but for other types of fluids. Fluids like, say... lava?",
                "By infusing the Everfull Urn with a lattice of microscopic portals to the Nether, I'm able to siphon all the lava that I could ever need. The process is not perfect, however." +
                        "<BR>For one thing, it is bound to the aura. Whereas its watery brethren fill up in moments, this device, which I've dubbed the Everburning Urn, can only conjure lava as fast as it draws vis from the local aura, a trickle at a time." +
                        "<BR>The cost is modest, though: keeping the portal mesh alive spends barely a point of vis for every bucket it yields." +
                        "<BR>What I did not expect was its lack of restraint. Left to itself, the urn reaches out and pours into any nearby cauldron or fluid container it can find. I've since learned to keep that impulse in check, though the option to let it run wild remains.");
        addResearchMeme("everburning_urn", "It Seems Connected to a Lava Pool");

        addResearch("rainbow_scribing_tools", "Rainbow Scribing Tools",
                "Honestly, I'm sick of diving for squid. That ink is practically staining my research table black... Why does writing have to use black dye? Can't it be a \"Gorgeous Black\"?",
                "No matter what dye you put in this little bottle, it always writes in black — truly a \"Gorgeous Black\".");
        addResearchMeme("rainbow_scribing_tools", "Gorgeous Black");

        addResearch("sophisticatedbackpacks_arcane_workbench_upgrade",
                "Sophisticated Backpack Arcane Workbench Upgrade",
                "Since you can already craft inside a backpack, who wouldn't want to craft with vis inside a backpack too?",
                "This backpack upgrade consumes the aura of the chunk to craft arcane recipes anytime, anywhere, just like an Arcane Workbench!");
        addResearchMeme("sophisticatedbackpacks_arcane_workbench_upgrade", "Sophisticated Craftsman");

        addResearch("travelersbackpack_arcane_workbench_upgrade",
                "Traveler's Backpack Arcane Workbench Upgrade",
                "Since you can already craft inside a backpack, who wouldn't want to craft with vis inside a backpack too?",
                "This backpack upgrade consumes the aura of the chunk to craft arcane recipes anytime, anywhere, just like an Arcane Workbench!");
        addResearchMeme("travelersbackpack_arcane_workbench_upgrade", "Traveler's Craftsman");

        addResearch("sophisticatedbackpacks_arcane_charger_upgrade",
                "Sophisticated Backpack Arcane Charger Upgrade",
                "The aura in many places on the road is simply not enough, I should pack the charger in my backpack.",
                "This backpack upgrade allows Arcane Workbench Upgrade draw vis from the surrounding 3x3 chunks.");
        addResearchMeme("sophisticatedbackpacks_arcane_charger_upgrade", "Sophisticated Craftsman Pro");

        addResearch("travelersbackpack_arcane_charger_upgrade",
                "Traveler's Backpack Arcane Charger Upgrade",
                "The aura in many places on the road is simply not enough, I should pack the charger in my backpack.",
                "This backpack upgrade allows Arcane Workbench Upgrade draw vis from the surrounding 3x3 chunks.");
        addResearchMeme("travelersbackpack_arcane_charger_upgrade", "Traveler's Craftsman Pro");

        addResearch("hungry_trapped_chest", "Trapped Hungry Chest",
                "I must say, reading a hopper's contents with a comparator takes up a dreadful amount of space, and a hopper cannot gather dropped items from every direction the way a Hungry Chest does. It seems only sensible to combine the two.",
                "The Trapped Hungry Chest snatches up dropped items just like an ordinary Hungry Chest, and like a trapped chest it emits a redstone signal while open. Best of all, the instant it swallows something it emits a signal whose strength reflects what fraction of a full stack of that item it just took in. For example:" +
                        "<BR>64 Grass Blocks -> signal strength 15;" +
                        "<BR>32 Iron Ingots -> signal strength 7;" +
                        "<BR>16 Ender Pearls -> signal strength 15." +
                        "<BR>And so on..." +
                        "<LINE>Place two Trapped Hungry Chests side by side and the signal is shared between both halves.");
        addResearchMeme("hungry_trapped_chest", "Yummy!");

        addResearch("compression_purification",
                "Compression Purification",
                "The ordinary way of refining ore is still too slow. Try compressing it",
                "I have developed a way to refine a pile of coarse ore into clusters at once.");
        addResearchMeme("compression_purification", "Tight, tight, tight! Yeah!");

        addResearch("aspect_banner_pattern", "Aspect Banner Pattern",
                "Those labels on my jars are a right sight to behold, really, but they're a bit on the small side. I reckon they'd look ever so much better printed onto a banner.",
                "I can now combine paper and essentia crystal shards on the Arcane Workbench to craft an Aspect Banner Pattern, which lets me imprint the shape of an aspect onto a banner (mind you, not its colour).");
        addResearchMeme("aspect_banner_pattern", "All Shapes and Sizes!");
    }

    private void configuration() {
        addConfiguration("everburning_urn_auto_fill", "Everburning Urn Auto Fill");

        addConfiguration("void_traveller_boots_modifier", "Void Traveller Boots Modifier");
        addConfiguration("safe_fall_distance_bonus", "Safe Fall Distance");
        addConfiguration("safe_fall_distance_bonus.tooltip",
                "Extra safe fall distance, vanilla is 3");

        addConfiguration("step_height_bonus", "Step Height");
        addConfiguration("step_height_bonus.tooltip",
                "Extra step height, 0.4 is enough to walk up a full block");

        addConfiguration("jump_strength_bonus", "Jump Strength");
        addConfiguration("jump_strength_bonus.tooltip",
                "Extra jump strength, vanilla is 0.42");

        addConfiguration("ground_acceleration", "Ground Acceleration");
        addConfiguration("ground_acceleration.tooltip",
                "Extra forward acceleration on ground, 0.05 roughly doubles vanilla ground speed");

        addConfiguration("water_acceleration", "Water Acceleration");
        addConfiguration("water_acceleration.tooltip",
                "Extra forward acceleration while swimming");

        addConfiguration("air_control_bonus", "Air Control");
        addConfiguration("air_control_bonus.tooltip",
                "Extra air control while airborne");
    }
}
