package com.negodya1.vintageimprovements;

import com.mojang.logging.LogUtils;
import com.negodya1.vintageimprovements.foundation.advancement.VintageAdvancements;
import com.negodya1.vintageimprovements.foundation.data.VintageRegistrate;
import com.negodya1.vintageimprovements.infrastructure.config.VintageConfig;
import com.negodya1.vintageimprovements.infrastructure.ponder.VintagePonderPlugin;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;
import net.createmod.catnip.lang.FontHelper;
import net.createmod.ponder.foundation.PonderIndex;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.slf4j.Logger;

@Mod(VintageImprovements.MODID)
public class VintageImprovements {

	public static final String MODID = "vintageimprovements";
	private static final Logger LOGGER = LogUtils.getLogger();

	public static final CreateRegistrate MY_REGISTRATE = VintageRegistrate.create(MODID);

	static {
		MY_REGISTRATE.setTooltipModifierFactory(item -> new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
				.andThen(TooltipModifier.mapNull(KineticStats.create(item))));
		MY_REGISTRATE.defaultCreativeTab((ResourceKey<CreativeModeTab>) null);
	}

	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, MODID);
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, MODID);
	public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

	public static boolean useEnergy = false;

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> VINTAGE_IMPROVEMENT_TAB =
			CREATIVE_MODE_TABS.register("vintage_improvement_tab", () -> CreativeModeTab.builder()
					.withTabsBefore(CreativeModeTabs.COMBAT)
					.title(Component.translatable("itemGroup." + MODID))
					.icon(() -> VintageBlocks.BELT_GRINDER.get().asItem().getDefaultInstance())
					.displayItems(VintageCreativeTab::populate)
					.build());

	public VintageImprovements() {
		onCtor();
		NeoForge.EVENT_BUS.register(this);
		useEnergy = ModList.get().isLoaded("createaddition")
				|| ModList.get().isLoaded("mekanism")
				|| ModList.get().isLoaded("thermal")
				|| ModList.get().isLoaded("botarium")
				|| ModList.get().isLoaded("immersiveengineering");
	}

	public static void logThis(String message) {
		LOGGER.info(message);
	}

	public static void onCtor() {
		ModLoadingContext modLoadingContext = ModLoadingContext.get();
		IEventBus modEventBus = ModLoadingContext.get().getActiveContainer().getEventBus();

		MY_REGISTRATE.registerEventListeners(modEventBus);
		BLOCKS.register(modEventBus);
		ITEMS.register(modEventBus);
		CREATIVE_MODE_TABS.register(modEventBus);

		VintageBlocks.register();
		VintageItems.register();
		VintageFluids.register();
		VintageMenuTypes.register();
		VintageBlockEntity.register();
		modEventBus.addListener(VintageBlockEntity::registerCapabilities);
		VintageRecipes.register(modEventBus);
		VintageAdvancements.register(modEventBus);
		VintagePartialModels.init();

		modEventBus.addListener(VintageImprovements::commonSetup);
		modEventBus.addListener(VintageDataGen::gatherData);
		VintageConfig.register(modLoadingContext);
	}

	private static void commonSetup(FMLCommonSetupEvent event) {
		VintageFluids.registerFluidInteractions();
	}

	@SubscribeEvent
	public void onServerStarting(ServerStartingEvent event) {
		VintageRecipesList.init(event.getServer());
		logThis("Recipe registry keys present: serializer[polishing]="
				+ BuiltInRegistries.RECIPE_SERIALIZER.containsKey(asResource("polishing"))
				+ ", serializer[pressurizing]="
				+ BuiltInRegistries.RECIPE_SERIALIZER.containsKey(asResource("pressurizing"))
				+ ", serializer[centrifugation]="
				+ BuiltInRegistries.RECIPE_SERIALIZER.containsKey(asResource("centrifugation"))
				+ ", type[polishing]="
				+ BuiltInRegistries.RECIPE_TYPE.containsKey(asResource("polishing"))
				+ ", type[pressurizing]="
				+ BuiltInRegistries.RECIPE_TYPE.containsKey(asResource("pressurizing"))
				+ ", type[centrifugation]="
				+ BuiltInRegistries.RECIPE_TYPE.containsKey(asResource("centrifugation")));
		logThis("Server recipe counts: polishing="
				+ event.getServer().getRecipeManager().getAllRecipesFor(VintageRecipes.POLISHING.getType()).size()
				+ ", vacuumizing="
				+ event.getServer().getRecipeManager().getAllRecipesFor(VintageRecipes.VACUUMIZING.getType()).size()
				+ ", pressurizing="
				+ event.getServer().getRecipeManager().getAllRecipesFor(VintageRecipes.PRESSURIZING.getType()).size()
				+ ", vibrating="
				+ event.getServer().getRecipeManager().getAllRecipesFor(VintageRecipes.VIBRATING.getType()).size()
				+ ", leaves_vibrating="
				+ event.getServer().getRecipeManager().getAllRecipesFor(VintageRecipes.LEAVES_VIBRATING.getType()).size()
				+ ", centrifugation="
				+ event.getServer().getRecipeManager().getAllRecipesFor(VintageRecipes.CENTRIFUGATION.getType()).size());
	}

	public static ResourceLocation asResource(String path) {
		return ResourceLocation.fromNamespaceAndPath(MODID, path);
	}

	@EventBusSubscriber(modid = MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
	public static class ClientModEvents {
		@SubscribeEvent
		public static void onClientSetup(FMLClientSetupEvent event) {
			PonderIndex.addPlugin(new VintagePonderPlugin());
		}
	}
}
