package com.astryxion.realistictorches;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.astryxion.realistictorches.config.ConfigHandler;
import com.astryxion.realistictorches.registry.RealisticTorchesRegistry;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;

public class RealisticTorches implements ModInitializer {

	public static final String MODID = "realistictorches";

	public static final Logger LOGGER = LogManager.getLogger();

	@Override
	public void onInitialize() {
		ConfigHandler.loadConfig(ConfigHandler.COMMON_CONFIG, FabricLoader.getInstance().getConfigDir().resolve("realistictorches-common.toml"));

		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(event -> {
			event.accept(new ItemStack(RealisticTorchesRegistry.MATCHBOX_ITEM.get()));
		});
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(event -> {
			event.accept(new ItemStack(RealisticTorchesRegistry.LIT_TORCH_ITEM.get()));
		});
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(event -> {
			event.accept(new ItemStack(RealisticTorchesRegistry.GLOWSTONE_CRYSTAL_ITEM.get()));
			event.accept(new ItemStack(RealisticTorchesRegistry.GLOWSTONE_PASTE_ITEM.get()));
		});

		// TODO: reimplement features
		//RealisticTorchesRegistry.FEATURE_REGISTRY.register(eventBus);
		//RealisticTorchesRegistry.CONFIGURED_FEATURE_REGISTRY.register(eventBus);
		//RealisticTorchesRegistry.PLACED_FEATURE_REGISTRY.register(eventBus);
		RealisticTorchesRegistry.register();
	}

}
