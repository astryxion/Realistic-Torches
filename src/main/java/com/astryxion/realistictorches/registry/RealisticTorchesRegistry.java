package com.astryxion.realistictorches.registry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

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
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

public class RealisticTorchesRegistry {

	// Features
	public static final DeferredRegister<Feature<?>> FEATURE_REGISTRY = DeferredRegister.create(BuiltInRegistries.FEATURE, RealisticTorches.MODID);
	public static final RegistryObject<TorchFeature> TORCH_FEATURE = FEATURE_REGISTRY.register(TorchFeature.NAME, () -> new TorchFeature(NoneFeatureConfiguration.CODEC));

	// Configured features
	@SuppressWarnings("unchecked")
	public static final DeferredRegister<ConfiguredFeature<?, ?>> CONFIGURED_FEATURE_REGISTRY = DeferredRegister.create((Registry<ConfiguredFeature<?, ?>>) BuiltInRegistries.REGISTRY.getValue((ResourceKey) Registries.CONFIGURED_FEATURE), RealisticTorches.MODID);
	public static final RegistryObject<ConfiguredFeature<NoneFeatureConfiguration, TorchFeature>> TORCH_CONFIGURED_FEATURE = CONFIGURED_FEATURE_REGISTRY.register(TorchFeature.NAME, () -> new ConfiguredFeature<>(TORCH_FEATURE.get(), NoneFeatureConfiguration.INSTANCE));

	// Placed features
	@SuppressWarnings("unchecked")
	public static final DeferredRegister<PlacedFeature> PLACED_FEATURE_REGISTRY = DeferredRegister.create((Registry<PlacedFeature>) BuiltInRegistries.REGISTRY.getValue((ResourceKey) Registries.PLACED_FEATURE), RealisticTorches.MODID);
	public static final RegistryObject<PlacedFeature> TORCH_PLACED_FEATURE = PLACED_FEATURE_REGISTRY.register(TorchFeature.NAME, () -> new PlacedFeature(Holder.direct(TORCH_CONFIGURED_FEATURE.get()), new ArrayList<>()));

	// Biome modifiers
	public static final DeferredRegister<MapCodec<?>> BIOME_MODIFIER_SERIALIZERS = DeferredRegister.createBiomeModifierSerializers(RealisticTorches.MODID);
	public static final RegistryObject<MapCodec<TorchBiomeModifier>> TORCH_BIOME_MODIFIER = BIOME_MODIFIER_SERIALIZERS.register(TorchFeature.NAME, () -> RecordCodecBuilder.mapCodec(builder -> builder.group(PlacedFeature.CODEC.fieldOf("feature").forGetter(TorchBiomeModifier::feature)).apply(builder, TorchBiomeModifier::new)));

	// Blocks
	public static final DeferredRegister<Block> BLOCK_REGISTRY = DeferredRegister.create(BuiltInRegistries.BLOCK, RealisticTorches.MODID);
	public static final RegistryObject<Block> TORCH_BLOCK = BLOCK_REGISTRY.register(RealisticTorchBlock.NAME, () -> new RealisticTorchBlock(Block.Properties.ofFullCopy(Blocks.TORCH).lightLevel(RealisticTorchBlock.getLightValueFromState()).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(RealisticTorches.MODID, RealisticTorchBlock.NAME)))));
	public static final RegistryObject<Block> TORCH_WALL_BLOCK = BLOCK_REGISTRY.register(RealisticWallTorchBlock.NAME, () -> new RealisticWallTorchBlock(Block.Properties.ofFullCopy(Blocks.TORCH).lightLevel(RealisticTorchBlock.getLightValueFromState()).setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(RealisticTorches.MODID, RealisticWallTorchBlock.NAME)))));

	// Items
	public static final DeferredRegister<Item> ITEM_REGISTRY = DeferredRegister.create(BuiltInRegistries.ITEM, RealisticTorches.MODID);
	public static final RegistryObject<Item> UNLIT_TORCH_ITEM = ITEM_REGISTRY.register(UnlitTorchItem.NAME, () -> new UnlitTorchItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(RealisticTorches.MODID, UnlitTorchItem.NAME))), Direction.DOWN));
	public static final RegistryObject<Item> LIT_TORCH_ITEM = ITEM_REGISTRY.register(LitTorchItem.NAME, () -> new LitTorchItem(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(RealisticTorches.MODID, LitTorchItem.NAME))), Direction.DOWN));
	public static final RegistryObject<Item> MATCHBOX_ITEM = ITEM_REGISTRY.register(MatchboxItem.NAME, () -> {
		int maxDamage = ConfigHandler.matchboxDurability.get();
		return new MatchboxItem(new Item.Properties().durability(maxDamage > 0 ? maxDamage : 0).durability(maxDamage).setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(RealisticTorches.MODID, MatchboxItem.NAME))));
	});
	public static final RegistryObject<Item> GLOWSTONE_PASTE_ITEM = ITEM_REGISTRY.register("glowstone_paste", () -> new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(RealisticTorches.MODID, "glowstone_paste")))));
	public static final RegistryObject<Item> GLOWSTONE_CRYSTAL_ITEM = ITEM_REGISTRY.register("glowstone_crystal", () -> new Item(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(RealisticTorches.MODID, "glowstone_crystal")))));

	// Loot conditions
	public static final DeferredRegister<MapCodec<? extends LootItemCondition>> LOOT_CONDITION_REGISTRY = DeferredRegister.create(BuiltInRegistries.LOOT_CONDITION_TYPE, RealisticTorches.MODID);
	public static final RegistryObject<MapCodec<? extends LootItemCondition>> DROP_UNLIT_CONDITION = LOOT_CONDITION_REGISTRY.register(DropUnlitCondition.NAME, () -> DropUnlitCondition.CODEC);

	public static void register() {
		RealisticTorchesRegistry.FEATURE_REGISTRY.register();
		RealisticTorchesRegistry.CONFIGURED_FEATURE_REGISTRY.register();
		RealisticTorchesRegistry.PLACED_FEATURE_REGISTRY.register();
		RealisticTorchesRegistry.BIOME_MODIFIER_SERIALIZERS.register();
		RealisticTorchesRegistry.BLOCK_REGISTRY.register();
		RealisticTorchesRegistry.ITEM_REGISTRY.register();
		RealisticTorchesRegistry.LOOT_CONDITION_REGISTRY.register();
	}

	public static class RegistryObject<T> implements Supplier<T> {

		private final Identifier id;
		private final Supplier<T> supplier;
		private T value;

		private RegistryObject(Identifier id, Supplier<T> supplier) {
			this.id = id;
			this.supplier = supplier;
		}

		@Override
		public T get() {
			if (value == null) {
				value = supplier.get();
			}
			return value;
		}

	}

	public static class DeferredRegister<T> {

		private final Registry<T> registry;
		private final String modId;
		private final boolean biomeModifierSerializers;
		private final List<PendingEntry<?>> entries = new ArrayList<>();

		private DeferredRegister(Registry<T> registry, String modId) {
			this.registry = registry;
			this.modId = modId;
			this.biomeModifierSerializers = false;
		}

		private DeferredRegister(String modId, boolean biomeModifierSerializers) {
			this.registry = null;
			this.modId = modId;
			this.biomeModifierSerializers = biomeModifierSerializers;
		}

		public static <T> DeferredRegister<T> create(Registry<T> registry, String modId) {
			return new DeferredRegister<>(registry, modId);
		}

		public static DeferredRegister<MapCodec<?>> createBiomeModifierSerializers(String modId) {
			return new DeferredRegister<>(modId, true);
		}

		public <I extends T> RegistryObject<I> register(String name, Supplier<I> supplier) {
			Identifier id = Identifier.fromNamespaceAndPath(modId, name);
			RegistryObject<I> registryObject = new RegistryObject<>(id, supplier);
			entries.add(new PendingEntry<>(id, registryObject));
			return registryObject;
		}

		public void register() {
			if (biomeModifierSerializers) {
				for (PendingEntry<?> entry : entries) {
					@SuppressWarnings("unchecked")
					MapCodec<?> codec = (MapCodec<?>) entry.registryObject().get();
					BIOME_MODIFIER_CODECS.put(entry.id(), codec);
				}
				return;
			}
			if (registry == null) {
				return;
			}
			for (PendingEntry<?> entry : entries) {
				@SuppressWarnings("unchecked")
				T value = (T) entry.registryObject().get();
				Registry.register(registry, entry.id(), value);
			}
		}

		private record PendingEntry<T>(Identifier id, RegistryObject<T> registryObject) {
		}

	}

	public static final Map<Identifier, MapCodec<?>> BIOME_MODIFIER_CODECS = new HashMap<>();

}
