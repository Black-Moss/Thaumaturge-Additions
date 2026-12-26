package com.blackmoss.thaumaturgeadditions.data.lang;

import com.blackmoss.lazycat.lang.LazyCatLanguageProvider;
import com.blackmoss.thaumaturgeadditions.ThaumaturgeAdditions;
import com.blackmoss.thaumaturgeadditions.registry.TABlocks;
import com.blackmoss.thaumaturgeadditions.registry.TACreativeModeTabs;
import com.blackmoss.thaumaturgeadditions.registry.TAItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.DyeColor;

public class ZhCnProvider extends LazyCatLanguageProvider {
    public ZhCnProvider(PackOutput output) {
        super(output, ThaumaturgeAdditions.MODID, "zh_cn");
    }

    @Override
    protected void addTranslations() {
        addCreativeModeTab(TACreativeModeTabs.THAUMATURGE_ADDITIONS.get(), "神秘附加");
        research();
        configuration();

        addItem(TAItems.VOID_TRAVELLER_BOOTS, "虚空旅行者之靴");
        addItem(TAItems.RAINBOW_SCRIBING_TOOLS, "彩虹笔与墨");
        addItem(TAItems.SOPHISTICATED_BACKPACKS_ARCANE_WORKBENCH_UPGRADE, "精妙背包 奥术工作台升级");
        addItem(TAItems.TRAVELERS_BACKPACK_ARCANE_WORKBENCH_UPGRADE, "旅行者背包 奥术工作台升级");
        addItem(TAItems.SOPHISTICATED_BACKPACKS_ARCANE_CHARGER_UPGRADE, "精妙背包 奥术充能板升级");
        addItem(TAItems.TRAVELERS_BACKPACK_ARCANE_CHARGER_UPGRADE, "旅行者背包 奥术充能板升级");
        addItem(TAItems.ASPECT_BANNER_PATTERN, "%s 要素旗帜图案");
        aspectBannerPatterns();

        addBlock(TABlocks.VOID_BRAIN_JAR, "虚空缸中之脑");
        addBlock(TABlocks.EVERBURNING_URN, "永燃之瓮");
        addBlock(TABlocks.HUNGRY_TRAPPED_CHEST, "饕餮陷阱箱");
        add("gui.thaumaturgeadditions.large_hungry_chest.title", "大型饕餮箱子");
        add("gui.thaumaturgeadditions.large_hungry_trapped_chest.title", "大型饕餮陷阱箱");

        add("focus.thaumaturgeadditions.salis_mundus.name", "世界盐");
        add("focus.thaumaturgeadditions.salis_mundus.text", "魔法尘埃的核心版，施加于特定方块时可触发转化，且不消耗世界盐。");
        add("spell.thaumaturgeadditions.salis_mundus.name", "世界盐");
        add("spell.thaumaturgeadditions.salis_mundus.desc", "对着方块施放，按该方块的转化配方替换它，且不额外消耗世界盐。");

        add("screen.thaumaturgeadditions.arcane_workbench_upgrade", "奥术工作台");
        add("item.thaumaturgeadditions.sophisticatedbackpacks_arcane_workbench_upgrade.tooltip", "消耗所在区块的灵气随时随地合成奥术配方，就像奥术工作台一样！");
        add("item.travelersbackpack.arcane_workbench_upgrade_tooltip", "消耗所在区块的灵气随时随地合成奥术配方，就像奥术工作台一样！");
        add("item.thaumaturgeadditions.sophisticatedbackpacks_arcane_charger_upgrade.tooltip", "让奥术工作台升级从周围 3x3 区块吸取灵气。");
        add("item.travelersbackpack.arcane_charger_upgrade_tooltip", "让奥术工作台升级从周围 3x3 区块吸取灵气。");
    }

    private void aspectBannerPatterns() {
        String[] colors = {
                "白色",
                "橙色",
                "品红色",
                "浅蓝色",
                "黄色",
                "黄绿色",
                "粉红色",
                "灰色",
                "浅灰色",
                "青色",
                "紫色",
                "蓝色",
                "棕色",
                "绿色",
                "红色",
                "黑色"
        };
        DyeColor[] dyes = DyeColor.values();
        for (int i = 0; i < dyes.length; i++) {
            add("block.minecraft.banner.aspect." + dyes[i].getName(), colors[i] + "%s要素符号");
        }
        add("item.thaumaturgeadditions.aspect_banner_pattern.desc", "要素符号");
    }

    private void research() {
        addResearchCategory(ThaumaturgeAdditions.MODID, "神秘附加");

        addResearch("void_traveller_boots", "虚空旅行者之靴",
                "我脚上的这双旅行者之靴已经换了一遍又一遍，我实在是受够每次坏掉都要重新合成了！既然虚空金属可以自我修复，何不将二者合二为一？",
                "这双富含虚空力量的靴子能让旅途变得更上一层楼，物理上的。" +
                        "<BR>属性较普通的旅行者之靴直接翻了一倍！而且还会自我修复，可储存的灵气也更多了，不过扭曲还是不可避免的…" +
                        "<BR>顺带一提，这款靴子支持染色！");
        addResearchMeme("void_traveller_boots", "如履薄冰");

        addResearch("salis_mundus_focus", "核心效果：世界盐",
                "虽然世界盐本身足够便宜，但是这玩意用量还是挺大的，每次要搭建一些结构需要世界盐的时候，总会缺少一点点。" +
                        "<BR>本来也就是走个形式往上面撒点魔法，何必专门去研磨几粒盐呢？",
                "世界盐的核心版，施加于特定方块时可触发转化，且不消耗世界盐。" +
                        "<BR>仅此而已，也没什么别的了。");
        addResearchMeme("salis_mundus_focus", "咸了");

        addResearch("everburning_urn", "永燃之瓮",
                "虽然无尽之瓮极其便利，但我确信还能更进一步。制造一种类似的、但适用于其他类型流体的装置。比如说……熔岩？",
                "通过向无尽之瓮中注入一组通往下界的微型传送门，我能够汲取到所需的全部熔岩。然而，这个过程并非完美无缺。" +
                        "<BR>首先，它受制于灵气场。它水版本的兄弟顷刻间就能填满，而这个被我称为“永燃之瓮”的装置，只能随着从局部灵气场汲取灵气的速度缓缓凝出熔岩，一次不过涓滴。" +
                        "<BR>不过消耗倒不大：维持传送门网络，每产出一桶熔岩大约只耗去灵气场中1点灵气。" +
                        "<BR>我没料到的是它全无节制。放任不管时，它会主动把熔岩灌进附近任何一个炼药锅或带流体能力的容器里。后来我总算学会约束这股冲动——不过，想让它撒欢也不是不行。");
        addResearchMeme("everburning_urn", "它似乎与一个岩浆池相连");

        addResearch("rainbow_scribing_tools", "彩虹笔与墨",
                "老实说，我真的受够下水打鱿鱼了，那些乌漆麻黑的染料都快把我的研究台染黑了……凭什么写东西必须要黑色染料？不能是五彩斑斓的黑吗？",
                "这个小瓶子里面无论装什么染料，写出来都是黑色的，名副其实“五彩斑斓的黑”。");
        addResearchMeme("rainbow_scribing_tools", "五彩斑斓的黑");

        addResearch("sophisticatedbackpacks_arcane_workbench_upgrade",
                "精妙背包 奥术工作台升级",
                "既然可以在背包里面合成，谁会不想在背包里面用灵气合成呢？",
                "这个背包升级可以消耗所在区块的灵气随时随地合成奥术配方，就像奥术工作台一样！");
        addResearchMeme("sophisticatedbackpacks_arcane_workbench_upgrade", "精巧手艺人");

        addResearch("travelersbackpack_arcane_workbench_upgrade",
                "旅行者背包 奥术工作台升级",
                "既然可以在背包里面合成，谁会不想在背包里面用灵气合成呢？",
                "这个背包升级可以消耗所在区块的灵气随时随地合成奥术配方，就像奥术工作台一样！");
        addResearchMeme("travelersbackpack_arcane_workbench_upgrade", "旅行手艺人");

        addResearch("sophisticatedbackpacks_arcane_charger_upgrade",
                "精妙背包 奥术充能板升级",
                "路上很多地方的灵气根本不够用，我应该把充能器装到背包里面。",
                "这个背包升级可以让奥术工作台升级从周围 3x3 区块吸取灵气。");
        addResearchMeme("sophisticatedbackpacks_arcane_charger_upgrade", "精巧手艺人Pro");

        addResearch("travelersbackpack_arcane_charger_upgrade",
                "旅行者背包 奥术充能板升级",
                "路上很多地方的灵气根本不够用，我应该把充能器装到背包里面。",
                "这个背包升级可以让奥术工作台升级从周围 3x3 区块吸取灵气。");
        addResearchMeme("travelersbackpack_arcane_charger_upgrade", "旅行手艺人Pro");

        addResearch("hungry_trapped_chest", "饕餮陷阱箱",
                "不得不说通过比较器来检测漏斗容量的方式实在是很占地方，并且漏斗也不能像饕餮箱子一样可以全方面拾取，我认为有必要把他们合二为一。",
                "饕餮陷阱箱可以像普通的饕餮箱子一样抓取掉落物，也能陷阱箱一样打开时会产生红石信号；最重要的是：它会根据抓取到的物品占其堆叠上限的比例输出信号。比如：" +
                        "<BR>64个草方块->15级；" +
                        "<BR>32个铁锭->7级；" +
                        "<BR>16个末影珍珠->15级。" +
                        "<BR>以此类推……" +
                        "<LINE>当两个饕餮陷阱箱并排在一起时，可以同步传递其信号。");
        addResearchMeme("hungry_trapped_chest", "吃吃饱");

        addResearch("compression_purification",
                "压缩提纯",
                "普通的方式炼矿还是太慢了，试试压缩一下吧",
                "我研发出一种可以一次性把一堆粗矿炼成矿簇的方式。");
        addResearchMeme("compression_purification", "太太太！");

        addResearch("aspect_banner_pattern", "要素旗帜图案",
                "我罐子上的哪些标签看起来真是赏心悦目，不过有点太小了，我看印到旗子上就很不错。",
                "我现在可以在奥术工作台上将纸与源质水晶碎片制作成要素旗帜图案，这可以将要素的形状拓印到旗帜上（注意不包括颜色）。");
        addResearchMeme("aspect_banner_pattern", "形形色色");
    }

    private void configuration() {
        addConfiguration("everburning_urn_auto_fill", "永燃之瓮自动填充");

        addConfiguration("void_traveller_boots_modifier", "虚空旅行者之靴属性");
        addConfiguration("safe_fall_distance_bonus", "安全坠落距离");
        addConfiguration("safe_fall_distance_bonus.tooltip",
                "额外的安全坠落距离，原版为 3");

        addConfiguration("step_height_bonus", "自动上坡高度");
        addConfiguration("step_height_bonus.tooltip",
                "额外的自动上坡高度，0.4 就足够上一个完整方块");

        addConfiguration("jump_strength_bonus", "跳跃强度");
        addConfiguration("jump_strength_bonus.tooltip",
                "额外的跳跃强度，原版为 0.42");

        addConfiguration("ground_acceleration", "地面加速度");
        addConfiguration("ground_acceleration.tooltip",
                "额外的地面前进加速度，0.05 大约是原版地面速度的两倍");

        addConfiguration("water_acceleration", "游泳加速度");
        addConfiguration("water_acceleration.tooltip",
                "额外的游泳前进加速度");

        addConfiguration("air_control_bonus", "空中操控");
        addConfiguration("air_control_bonus.tooltip",
                "额外的空中操控");
    }
}
