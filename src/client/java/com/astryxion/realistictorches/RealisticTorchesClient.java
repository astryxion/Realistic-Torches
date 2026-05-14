package com.astryxion.realistictorches;

import com.astryxion.realistictorches.registry.RealisticTorchesRegistry;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;

public class RealisticTorchesClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.INSTANCE.putBlock(RealisticTorchesRegistry.TORCH_BLOCK.get(), RenderType.cutout());
		BlockRenderLayerMap.INSTANCE.putBlock(RealisticTorchesRegistry.TORCH_WALL_BLOCK.get(), RenderType.cutout());
	}

}
