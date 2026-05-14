package com.astryxion.realistictorches.items;

import com.astryxion.realistictorches.registry.RealisticTorchesRegistry;

import net.minecraft.core.Direction;
import net.minecraft.world.item.StandingAndWallBlockItem;

public class UnlitTorchItem extends StandingAndWallBlockItem {

	public static final String NAME = "unlit_torch";

	public UnlitTorchItem(Properties properties, Direction direction) {
		super(RealisticTorchesRegistry.TORCH_BLOCK.get(), RealisticTorchesRegistry.TORCH_WALL_BLOCK.get(), direction, properties);
	}

}
