package com.vexamoonlight.overpowered_flowers.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import com.vexamoonlight.overpowered_flowers.OverpoweredFlowersMod;

public class OverpoweredFlowersModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(OverpoweredFlowersMod.MODID);
	public static final DeferredItem<Item> APPLE_PLANT;
	public static final DeferredItem<Item> GLASS_BOTTLE_PLANT;
	public static final DeferredItem<Item> GOLDEN_APPLE_PLANT;
	static {
		APPLE_PLANT = block(OverpoweredFlowersModBlocks.APPLE_PLANT);
		GLASS_BOTTLE_PLANT = block(OverpoweredFlowersModBlocks.GLASS_BOTTLE_PLANT);
		GOLDEN_APPLE_PLANT = block(OverpoweredFlowersModBlocks.GOLDEN_APPLE_PLANT);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}