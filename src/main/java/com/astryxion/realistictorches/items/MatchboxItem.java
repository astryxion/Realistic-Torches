package com.astryxion.realistictorches.items;

import com.astryxion.realistictorches.config.ConfigHandler;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.context.UseOnContext;

public class MatchboxItem extends FlintAndSteelItem {

	public static final String NAME = "matchbox";

	public MatchboxItem(Properties properties, int maxDamage) {
		super(properties.durability(maxDamage > 0 ? maxDamage : 0).durability(maxDamage));
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		if (!ConfigHandler.matchboxCreatesFire.get()) {
			return InteractionResult.FAIL;
		}

		return super.useOn(context);
	}

	@Override
	public ItemStackTemplate getCraftingRemainder(ItemInstance instance) {
		ItemStack stack = (ItemStack) instance;
		if (ConfigHandler.matchboxDurability.get() <= 0) {
			return new ItemStackTemplate(this);
		} else if (stack.getDamageValue() + 1 > stack.getMaxDamage()) {
			return null;
		}
		ItemStack newStack = new ItemStack(this);
		newStack.setDamageValue(stack.getDamageValue() + 1);
		return ItemStackTemplate.fromNonEmptyStack(newStack);
	}
}
