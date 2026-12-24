package com.vexamoonlight.overpowered_flowers.init;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import com.vexamoonlight.overpowered_flowers.OverpoweredFlowersMod;

import java.util.function.Supplier;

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
		return register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}

	public static DeferredItem<Item> register(String name, Supplier<? extends Item> sup) {
		DeferredItem<Item> item = REGISTRY.register(name, sup);
		REGISTRY.addAlias(
				// Old resource name.
				ResourceLocation.fromNamespaceAndPath("god_tier_equipment", name),
				// new resource name.
				ResourceLocation.fromNamespaceAndPath(OverpoweredFlowersMod.MODID, name));
		return item;
	}
}