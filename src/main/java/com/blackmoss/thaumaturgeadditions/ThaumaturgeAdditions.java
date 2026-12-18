package com.blackmoss.thaumaturgeadditions;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;

@Mod(
        modid = ThaumaturgeAdditions.MODID,
        name = ThaumaturgeAdditions.NAME,
        version = ThaumaturgeAdditions.VERSION)
public class ThaumaturgeAdditions {
    public static final String MODID = "thaumaturgeadditions";
    public static final String NAME = "Thaumaturge Additions";
    public static final String VERSION = "1.2.5";

//    public static Logger LOGGER;

//    @Mod.EventHandler
//    public void preInit(FMLPreInitializationEvent event) {
//        LOGGER = event.getModLog();
//    }
//    public ThaumaturgeAdditions(IEventBus modEventBus, ModContainer modContainer) {
//        TACreativeModeTabs.CREATIVE_MODE_TABS.register(modEventBus);
//        TABlocks.BLOCKS.register(modEventBus);
//        TABlockEntities.BLOCK_ENTITIES.register(modEventBus);
//        TADataComponents.DATA_COMPONENT_TYPES.register(modEventBus);
//        TAItems.ITEMS.register(modEventBus);
//        TASpellBehaviors.SPELL_BEHAVIORS.register(modEventBus);
//        modEventBus.addListener(SophisticatedBackpacksCompat::onRegisterUpgradeContainers);
//
//        modContainer.registerConfig(ModConfig.Type.SERVER, ThaumaturgeAdditionsServerConfig.SPEC);
//    }
}
