package com.astryxion.realistictorches;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.astryxion.realistictorches.config.ConfigHandler;
import com.astryxion.realistictorches.registry.RealisticTorchesRegistry;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(RealisticTorches.MODID)
public class RealisticTorches {

	public static final String MODID = "realistictorches";

	public static final Logger LOGGER = LogManager.getLogger();

	public RealisticTorches(IEventBus modEventBus, ModContainer modContainer) {
		modContainer.registerConfig(ModConfig.Type.COMMON, ConfigHandler.COMMON_CONFIG);
		ConfigHandler.loadConfig(ConfigHandler.COMMON_CONFIG, FMLPaths.CONFIGDIR.get().resolve("realistictorches-common.toml"));

		if (FMLEnvironment.dist.isClient()) {
			modEventBus.addListener(this::clientSetup);
		}
		
		modEventBus.addListener(this::buildCreativeTabContents);

		// TODO: reimplement features
		//RealisticTorchesRegistry.FEATURE_REGISTRY.register(modEventBus);
		//RealisticTorchesRegistry.CONFIGURED_FEATURE_REGISTRY.register(modEventBus);
		//RealisticTorchesRegistry.PLACED_FEATURE_REGISTRY.register(modEventBus);
		RealisticTorchesRegistry.BIOME_MODIFIER_SERIALIZERS.register(modEventBus);
		RealisticTorchesRegistry.ITEM_REGISTRY.register(modEventBus);
		RealisticTorchesRegistry.BLOCK_REGISTRY.register(modEventBus);
		RealisticTorchesRegistry.LOOT_CONDITION_REGISTRY.register(modEventBus);
	}
	
	private void buildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			event.accept(new ItemStack(RealisticTorchesRegistry.MATCHBOX_ITEM.get()));
		} else if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
			event.accept(new ItemStack(RealisticTorchesRegistry.LIT_TORCH_ITEM.get()));
		} else if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
			event.accept(new ItemStack(RealisticTorchesRegistry.GLOWSTONE_CRYSTAL_ITEM.get()));
			event.accept(new ItemStack(RealisticTorchesRegistry.GLOWSTONE_PASTE_ITEM.get()));
		}
	}

	@OnlyIn(Dist.CLIENT)
	private void clientSetup(final FMLClientSetupEvent event) {
		ItemBlockRenderTypes.setRenderLayer(RealisticTorchesRegistry.TORCH_BLOCK.get(), RenderType.cutout());
		ItemBlockRenderTypes.setRenderLayer(RealisticTorchesRegistry.TORCH_WALL_BLOCK.get(), RenderType.cutout());
	}

}
