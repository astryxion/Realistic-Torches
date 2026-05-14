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

import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class RealisticTorchesRegistry {

	// TODO: reimplement features
	
	// Features
	//public static final DeferredRegister<Feature<?>> FEATURE_REGISTRY = DeferredRegister.create(ForgeRegistries.FEATURES, RealisticTorches.MODID);
	//public static final RegistryObject<TorchFeature> TORCH_FEATURE = FEATURE_REGISTRY.register(TorchFeature.NAME, () -> new TorchFeature(NoneFeatureConfiguration.CODEC.stable()));
	
	// Configured features
	//public static final DeferredRegister<ConfiguredFeature<?, ?>> CONFIGURED_FEATURE_REGISTRY = DeferredRegister.create(Registry.CONFIGURED_FEATURE_REGISTRY, RealisticTorches.MODID);
	//public static final RegistryObject<ConfiguredFeature<NoneFeatureConfiguration, TorchFeature>> TORCH_CONFIGURED_FEATURE = CONFIGURED_FEATURE_REGISTRY.register(TorchFeature.NAME, () -> new ConfiguredFeature<>(TORCH_FEATURE.get(), NoneFeatureConfiguration.INSTANCE));

	// Placed features
	//public static final DeferredRegister<PlacedFeature> PLACED_FEATURE_REGISTRY = DeferredRegister.create(Registry.PLACED_FEATURE_REGISTRY, RealisticTorches.MODID);
	//public static final RegistryObject<PlacedFeature> TORCH_PLACED_FEATURE = PLACED_FEATURE_REGISTRY.register(TorchFeature.NAME, () -> new PlacedFeature(Holder.hackyErase(TORCH_CONFIGURED_FEATURE.getHolder().get()), new ArrayList<>()));

	// Biome modifiers
	public static final DeferredRegister<MapCodec<? extends BiomeModifier>> BIOME_MODIFIER_SERIALIZERS = DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, RealisticTorches.MODID);
	public static final DeferredHolder<MapCodec<? extends BiomeModifier>, MapCodec<TorchBiomeModifier>> TORCH_BIOME_MODIFIER = BIOME_MODIFIER_SERIALIZERS.register(TorchFeature.NAME, () -> RecordCodecBuilder.mapCodec(builder -> builder.group(PlacedFeature.CODEC.fieldOf("feature").forGetter(TorchBiomeModifier::feature)).apply(builder, TorchBiomeModifier::new)));

	// Blocks
	public static final DeferredRegister<Block> BLOCK_REGISTRY = DeferredRegister.create(Registries.BLOCK, RealisticTorches.MODID);
	public static final DeferredHolder<Block, Block> TORCH_BLOCK = BLOCK_REGISTRY.register(RealisticTorchBlock.NAME, () -> new RealisticTorchBlock());
	public static final DeferredHolder<Block, Block> TORCH_WALL_BLOCK = BLOCK_REGISTRY.register(RealisticWallTorchBlock.NAME, () -> new RealisticWallTorchBlock());

	// Items
	public static final DeferredRegister<Item> ITEM_REGISTRY = DeferredRegister.create(Registries.ITEM, RealisticTorches.MODID);
	public static final DeferredHolder<Item, Item> UNLIT_TORCH_ITEM = ITEM_REGISTRY.register(UnlitTorchItem.NAME, () -> new UnlitTorchItem(new Item.Properties(), Direction.DOWN));
	public static final DeferredHolder<Item, Item> LIT_TORCH_ITEM = ITEM_REGISTRY.register(LitTorchItem.NAME, () -> new LitTorchItem(new Item.Properties(), Direction.DOWN));
	public static final DeferredHolder<Item, Item> MATCHBOX_ITEM = ITEM_REGISTRY.register(MatchboxItem.NAME, () -> new MatchboxItem(ConfigHandler.matchboxDurability.get()));
	public static final DeferredHolder<Item, Item> GLOWSTONE_PASTE_ITEM = ITEM_REGISTRY.register("glowstone_paste", () -> new Item(new Item.Properties()));
	public static final DeferredHolder<Item, Item> GLOWSTONE_CRYSTAL_ITEM = ITEM_REGISTRY.register("glowstone_crystal", () -> new Item(new Item.Properties()));

	// Loot conditions
	public static final DeferredRegister<LootItemConditionType> LOOT_CONDITION_REGISTRY = DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, RealisticTorches.MODID);
	public static final DeferredHolder<LootItemConditionType, LootItemConditionType> DROP_UNLIT_CONDITION = LOOT_CONDITION_REGISTRY.register(DropUnlitCondition.NAME, () -> new LootItemConditionType(DropUnlitCondition.CODEC));

}
