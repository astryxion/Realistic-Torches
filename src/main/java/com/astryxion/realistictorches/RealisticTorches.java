package com.astryxion.realistictorches;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.astryxion.realistictorches.config.ConfigHandler;
import com.astryxion.realistictorches.registry.RealisticTorchesRegistry;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;

public class RealisticTorches implements ModInitializer {

	public static final String MODID = "realistictorches";

	public static final Logger LOGGER = LogManager.getLogger();

	@Override
	public void onInitialize() {
		ConfigHandler.loadConfig(ConfigHandler.COMMON_CONFIG, FabricLoader.getInstance().getConfigDir().resolve("realistictorches-common.toml"));

		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
			output.accept(new ItemStack(RealisticTorchesRegistry.MATCHBOX_ITEM.get()));
		});
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
			output.accept(new ItemStack(RealisticTorchesRegistry.LIT_TORCH_ITEM.get()));
		});
		CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
			output.accept(new ItemStack(RealisticTorchesRegistry.GLOWSTONE_CRYSTAL_ITEM.get()));
			output.accept(new ItemStack(RealisticTorchesRegistry.GLOWSTONE_PASTE_ITEM.get()));
		});

		RealisticTorchesRegistry.register();
	}

}
