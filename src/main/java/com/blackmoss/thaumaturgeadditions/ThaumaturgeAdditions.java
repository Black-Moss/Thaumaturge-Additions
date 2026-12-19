package com.blackmoss.thaumaturgeadditions;

import com.blackmoss.thaumaturgeadditions.proxy.IProxy;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(
        modid = ThaumaturgeAdditions.MODID,
        name = ThaumaturgeAdditions.MOD_NAME,
        version = ThaumaturgeAdditions.VERSION)
public class ThaumaturgeAdditions {
    public static final String MODID = "thaumaturgeadditions";
    public static final String MOD_NAME = "Thaumaturge Additions";
    public static final String VERSION = "1.2.5";
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    @SidedProxy(modId = ThaumaturgeAdditions.MODID,
            clientSide = "com.blackmoss.thaumaturgeadditions.proxy.ClientProxy",
            serverSide = "com.blackmoss.thaumaturgeadditions.proxy.CommonProxy")
    public static IProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
    }

//    public ThaumaturgeAdditions(IEventBus modEventBus, ModContainer modContainer) {
//        TACreativeModeTabs.CREATIVE_MODE_TABS.register(modEventBus);
//        TABlocks.BLOCKS.register(modEventBus);
//        TABlockEntities.BLOCK_ENTITIES.register(modEventBus);
//        TADataComponents.DATA_COMPONENT_TYPES.register(modEventBus);
//        TAItems.ITEMS.register(modEventBus);
//        TASpellBehaviors.BEHAVIORS.register(modEventBus);
//        TARecipes.RECIPE_SERIALIZERS.register(modEventBus);
//
//        modContainer.registerConfig(ModConfig.Type.SERVER, ThaumaturgeAdditionsServerConfig.SPEC);
//    }

    public static String id(String path) {
        return "%s:%s".formatted(MODID, path);
    }
//
//    @SubscribeEvent
//    public static void onGatherData(GatherDataEvent event) {
//        RegistrySetBuilder registries = new RegistrySetBuilder()
//                .add(IAspect.REGISTRY_KEY, AspectBootstrap::bootstrap)
//                .add(SpellPart.REGISTRY_KEY, TASpellBehaviors::bootstrapParts);
//        event.createDatapackRegistryObjects(registries);
//
//        event.createProvider(EnUsProvider::new);
//        event.createProvider(ZhCnProvider::new);
//
//        event.createProvider(ModModelProvider::new);
//
//        event.createProvider(ModResearchProvider::new);
//
//        event.createProvider(ModRecipeProvider::new);
//        event.createBlockAndItemTags(
//                (output, provider)
//                        -> new ModBlockTagsProvider(output, provider, event.getExistingFileHelper()),
//                (output, provider, blockTags)
//                        -> new ModItemTagsProvider(output, provider, blockTags, event.getExistingFileHelper()));
//
//        event.createProvider((output, provider) -> new LootTableProvider(
//                output,
//                Set.of(),
//                List.of(new LootTableProvider.SubProviderEntry(
//                        ModBlockLootSubProvider::new, LootContextParamSets.BLOCK)),
//                provider));
//    }
}
