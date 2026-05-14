package com.astryxion.realistictorches;

import com.astryxion.realistictorches.registry.RealisticTorchesRegistry;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;

public class RealisticTorchesClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		BlockRenderLayerMap.putBlock(RealisticTorchesRegistry.TORCH_BLOCK.get(), ChunkSectionLayer.CUTOUT);
		BlockRenderLayerMap.putBlock(RealisticTorchesRegistry.TORCH_WALL_BLOCK.get(), ChunkSectionLayer.CUTOUT);
	}

}
