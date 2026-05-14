package com.astryxion.realistictorches.registry;

import com.astryxion.realistictorches.RealisticTorches;
import com.astryxion.realistictorches.blocks.RealisticTorchBlock;
import com.astryxion.realistictorches.blocks.RealisticWallTorchBlock;
import com.astryxion.realistictorches.conditions.DropUnlitCondition;
import com.astryxion.realistictorches.config.ConfigHandler;
import com.astryxion.realistictorches.items.LitTorchItem;
import com.astryxion.realistictorches.items.MatchboxItem;
import com.astryxion.realistictorches.items.UnlitTorchItem;
import com.astryxion.realistictorches.worldgen.TorchBiomeModifier;
import com.astryxion.realistictorches.worldgen.TorchFeature;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class RealisticTorchesRegistry {

	// Features
	public static final DeferredRegister<Feature<?>> FEATURE_REGISTRY = DeferredRegister.create(Registries.FEATURE, RealisticTorches.MODID);
	public static final DeferredHolder<Feature<?>, TorchFeature> TORCH_FEATURE = FEATURE_REGISTRY.register(TorchFeature.NAME, () -> new TorchFeature(NoneFeatureConfiguration.CODEC));

	// Configured features
	public static final DeferredRegister<ConfiguredFeature<?, ?>> CONFIGURED_FEATURE_REGISTRY = DeferredRegister.create(Registries.CONFIGURED_FEATURE, RealisticTorches.MODID);
	public static final DeferredHolder<ConfiguredFeature<?, ?>, ConfiguredFeature<NoneFeatureConfiguration, TorchFeature>> TORCH_CONFIGURED_FEATURE = CONFIGURED_FEATURE_REGISTRY.register(TorchFeature.NAME, () -> new ConfiguredFeature<>(TORCH_FEATURE.get(), NoneFeatureConfiguration.INSTANCE));

	// Placed features
	public static final DeferredRegister<PlacedFeature> PLACED_FEATURE_REGISTRY = DeferredRegister.create(Registries.PLACED_FEATURE, RealisticTorches.MODID);
	public static final DeferredHolder<PlacedFeature, PlacedFeature> TORCH_PLACED_FEATURE = PLACED_FEATURE_REGISTRY.register(TorchFeature.NAME, () -> new PlacedFeature(TORCH_CONFIGURED_FEATURE, List.of()));

	// Biome modifiers
	public static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS = DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, RealisticTorches.MODID);
	public static final DeferredHolder<MapCodec<? extends BiomeModifier>, MapCodec<TorchBiomeModifier>> TORCH_BIOME_MODIFIER = BIOME_MODIFIER_SERIALIZERS.register(TorchFeature.NAME, () -> RecordCodecBuilder.mapCodec(builder -> builder.group(PlacedFeature.CODEC.fieldOf("feature").forGetter(TorchBiomeModifier::feature)).apply(builder, TorchBiomeModifier::new)));

	// Blocks
	public static final DeferredRegister.Blocks BLOCK_REGISTRY = DeferredRegister.createBlocks(RealisticTorches.MODID);
	public static final DeferredHolder<Block, Block> TORCH_BLOCK = BLOCK_REGISTRY.registerBlock(RealisticTorchBlock.NAME, RealisticTorchBlock::new, () -> Block.Properties.ofFullCopy(Blocks.TORCH).lightLevel(RealisticTorchBlock.getLightValueFromState()));
	public static final DeferredHolder<Block, Block> TORCH_WALL_BLOCK = BLOCK_REGISTRY.registerBlock(RealisticWallTorchBlock.NAME, RealisticWallTorchBlock::new, () -> Block.Properties.ofFullCopy(Blocks.TORCH).lightLevel(RealisticTorchBlock.getLightValueFromState()));

	// Items
	public static final DeferredRegister.Items ITEM_REGISTRY = DeferredRegister.createItems(RealisticTorches.MODID);
	public static final DeferredHolder<Item, Item> UNLIT_TORCH_ITEM = ITEM_REGISTRY.registerItem(UnlitTorchItem.NAME, properties -> new UnlitTorchItem(properties, Direction.DOWN));
	public static final DeferredHolder<Item, Item> LIT_TORCH_ITEM = ITEM_REGISTRY.registerItem(LitTorchItem.NAME, properties -> new LitTorchItem(properties, Direction.DOWN));
	public static final DeferredHolder<Item, Item> MATCHBOX_ITEM = ITEM_REGISTRY.registerItem(MatchboxItem.NAME, properties -> new MatchboxItem(properties, ConfigHandler.matchboxDurability.get()));
	public static final DeferredHolder<Item, Item> GLOWSTONE_PASTE_ITEM = ITEM_REGISTRY.registerItem("glowstone_paste", Item::new);
	public static final DeferredHolder<Item, Item> GLOWSTONE_CRYSTAL_ITEM = ITEM_REGISTRY.registerItem("glowstone_crystal", Item::new);

	// Loot conditions
	public static final DeferredRegister<MapCodec<? extends LootItemCondition>> LOOT_CONDITION_REGISTRY = DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, RealisticTorches.MODID);
	public static final DeferredHolder<MapCodec<? extends LootItemCondition>, MapCodec<DropUnlitCondition>> DROP_UNLIT_CONDITION = LOOT_CONDITION_REGISTRY.register(DropUnlitCondition.NAME, () -> DropUnlitCondition.MAP_CODEC);

}
