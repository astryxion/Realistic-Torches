package com.astryxion.realistictorches.conditions;

import com.astryxion.realistictorches.config.ConfigHandler;
import com.mojang.serialization.MapCodec;

import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

public class DropUnlitCondition implements LootItemCondition {

	public static final String NAME = "drop_unlit";

	private static final DropUnlitCondition INSTANCE = new DropUnlitCondition();
	
	public static final MapCodec<DropUnlitCondition> CODEC = MapCodec.unit(INSTANCE);

	private DropUnlitCondition() {
	}

	@Override
	public MapCodec<? extends LootItemCondition> codec() {
		return CODEC;
	}

	@Override
	public boolean test(LootContext context) {
		return ConfigHandler.vanillaTorchesDropUnlit.get();
	}

}
