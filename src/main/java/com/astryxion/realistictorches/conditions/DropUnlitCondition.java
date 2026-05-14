package com.astryxion.realistictorches.conditions;

import com.astryxion.realistictorches.config.ConfigHandler;
import com.astryxion.realistictorches.registry.RealisticTorchesRegistry;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.mojang.serialization.MapCodec;

import net.minecraft.world.level.storage.loot.Serializer;

import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;

public class DropUnlitCondition implements LootItemCondition {

	public static final String NAME = "drop_unlit";

	private static final DropUnlitCondition INSTANCE = new DropUnlitCondition();
	
	public static final MapCodec<DropUnlitCondition> CODEC = MapCodec.unit(INSTANCE);

	public static final Serializer<DropUnlitCondition> SERIALIZER = new Serializer<DropUnlitCondition>() {
		@Override
		public void serialize(JsonObject json, DropUnlitCondition value, JsonSerializationContext context) {
		}

		@Override
		public DropUnlitCondition deserialize(JsonObject json, JsonDeserializationContext context) {
			return INSTANCE;
		}
	};

	private DropUnlitCondition() {
	}

	@Override
	public LootItemConditionType getType() {
		return RealisticTorchesRegistry.DROP_UNLIT_CONDITION.get();
	}

	@Override
	public boolean test(LootContext context) {
		return ConfigHandler.vanillaTorchesDropUnlit.get();
	}

}
