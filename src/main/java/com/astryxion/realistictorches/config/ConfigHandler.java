package com.astryxion.realistictorches.config;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ConfigHandler {

	public static final String CATEGORY_GENERAL = "general";
	private static final ForgeConfigSpec.Builder COMMON_BUILDER = new ForgeConfigSpec.Builder();
	public static ForgeConfigSpec COMMON_CONFIG;

	public static ForgeConfigSpec.IntValue torchBurnoutTime;
	public static ForgeConfigSpec.IntValue matchboxDurability;
	public static ForgeConfigSpec.BooleanValue generateLitTorches;
	public static ForgeConfigSpec.BooleanValue noRelightEnabled;
	public static ForgeConfigSpec.BooleanValue matchboxCreatesFire;
	public static ForgeConfigSpec.BooleanValue vanillaTorchesDropUnlit;
	public static ForgeConfigSpec.ConfigValue<List<String>> lightTorchItems;

	static {
		COMMON_BUILDER.comment("General Settings").push(CATEGORY_GENERAL);
		String desc;

		desc = "The amount of time until a torch burns out, in minutes. Setting this to a negative value will disable torch burnout.";
		torchBurnoutTime = COMMON_BUILDER.comment(desc).defineInRange("torchBurnoutTime", 60, -1, 2880);

		desc = "The durability of the matchbox. Setting this to a negative value will result in unlimited uses.";
		matchboxDurability = COMMON_BUILDER.comment(desc).defineInRange("matchboxDurability", 64, -1, 512);

		//desc = "Determines whether vanilla torches will be replaced with lit torches during world generation.";
		//generateLitTorches = COMMON_BUILDER.comment(desc).define("generateLitTorches", true);

		desc = "Determines whether lit torches disappear after they are extinguished, rather than turning into unlit torches.";
		noRelightEnabled = COMMON_BUILDER.comment(desc).define("torchNoRelight", false);

		desc = "Determines whether matchboxes can light fires in the world like flint and steel.";
		matchboxCreatesFire = COMMON_BUILDER.comment(desc).define("matchboxCreatesFire", false);

		desc = "Determines whether vanilla torches drop unlit torches when broken.";
		vanillaTorchesDropUnlit = COMMON_BUILDER.comment(desc).define("vanillaTorchesDropUnlit", true);
		
		desc = "The list of items that should be allowed to light torches placed in the world, besides the matchbox and flint and steel. Ex: [\"minecraft:lava_bucket\"]";
		lightTorchItems = COMMON_BUILDER.comment(desc).define("lightTorchItems", new ArrayList<String>());

		COMMON_BUILDER.pop();

		COMMON_CONFIG = COMMON_BUILDER.build();
	}

	public static void loadConfig(ForgeConfigSpec spec, Path path) {
		spec.load(path);
	}

	public static class ForgeConfigSpec {

		private final List<Value<?>> values = new ArrayList<>();

		public void load(Path path) {
			if (Files.exists(path)) {
				try {
					List<String> lines = Files.readAllLines(path);
					String currentCategory = "";
					for (String line : lines) {
						String trimmed = line.trim();
						if (trimmed.startsWith("#") || trimmed.isEmpty()) {
							continue;
						}
						if (trimmed.startsWith("[") && trimmed.endsWith("]")) {
							currentCategory = trimmed.substring(1, trimmed.length() - 1);
							continue;
						}
						int separator = trimmed.indexOf('=');
						if (separator <= 0) {
							continue;
						}
						String key = trimmed.substring(0, separator).trim();
						String rawValue = trimmed.substring(separator + 1).trim();
						for (Value<?> value : values) {
							if (value.matches(currentCategory, key)) {
								value.load(rawValue);
							}
						}
					}
				} catch (IOException exception) {
					throw new RuntimeException(exception);
				}
			}
		}

		public static class Builder {

			private final List<String> comments = new ArrayList<>();
			private final List<Value<?>> values = new ArrayList<>();
			private String category = "";

			public Builder comment(String comment) {
				comments.add(comment);
				return this;
			}

			public Builder push(String category) {
				this.category = category;
				return this;
			}

			public Builder pop() {
				category = "";
				return this;
			}

			public IntValue defineInRange(String key, int defaultValue, int min, int max) {
				IntValue value = new IntValue(category, key, defaultValue, min, max);
				values.add(value);
				return value;
			}

			public BooleanValue define(String key, boolean defaultValue) {
				BooleanValue value = new BooleanValue(category, key, defaultValue);
				values.add(value);
				return value;
			}

			public ConfigValue<List<String>> define(String key, List<String> defaultValue) {
				ConfigValue<List<String>> value = new ConfigValue<>(category, key, new ArrayList<>(defaultValue));
				values.add(value);
				return value;
			}

			public ForgeConfigSpec build() {
				ForgeConfigSpec spec = new ForgeConfigSpec();
				spec.values.addAll(values);
				return spec;
			}

		}

		private abstract static class Value<T> {

			protected final String category;
			protected final String key;

			protected Value(String category, String key) {
				this.category = category;
				this.key = key;
			}

			protected boolean matches(String currentCategory, String currentKey) {
				return category.equals(currentCategory) && key.equals(currentKey);
			}

			protected abstract void load(String rawValue);

		}

		public static class IntValue extends Value<Integer> {

			private final int min;
			private final int max;
			private int value;

			private IntValue(String category, String key, int defaultValue, int min, int max) {
				super(category, key);
				this.min = min;
				this.max = max;
				this.value = defaultValue;
			}

			public int get() {
				return value;
			}

			@Override
			protected void load(String rawValue) {
				int parsed = Integer.parseInt(rawValue);
				if (parsed < min || parsed > max) {
					return;
				}
				value = parsed;
			}

		}

		public static class BooleanValue extends Value<Boolean> {

			private boolean value;

			private BooleanValue(String category, String key, boolean defaultValue) {
				super(category, key);
				this.value = defaultValue;
			}

			public boolean get() {
				return value;
			}

			@Override
			protected void load(String rawValue) {
				value = Boolean.parseBoolean(rawValue);
			}

		}

		public static class ConfigValue<T> extends Value<T> {

			private T value;

			private ConfigValue(String category, String key, T defaultValue) {
				super(category, key);
				this.value = defaultValue;
			}

			public T get() {
				return value;
			}

			@Override
			protected void load(String rawValue) {
				if (value instanceof List<?> list) {
					@SuppressWarnings("unchecked")
					List<String> items = (List<String>) list;
					items.clear();
					String trimmed = rawValue.trim();
					if (trimmed.startsWith("[") && trimmed.endsWith("]")) {
						trimmed = trimmed.substring(1, trimmed.length() - 1).trim();
						if (!trimmed.isEmpty()) {
							for (String item : trimmed.split(",")) {
								items.add(item.trim().replace("\"", ""));
							}
						}
					}
				}
			}

		}

	}

}
