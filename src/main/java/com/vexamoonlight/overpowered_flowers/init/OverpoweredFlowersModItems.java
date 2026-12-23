package com.vexamoonlight.overpowered_flowers.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import java.util.function.Function;

import com.vexamoonlight.overpowered_flowers.block.GoldenApplePlantBlock;
import com.vexamoonlight.overpowered_flowers.block.GlassBottlePlantBlock;
import com.vexamoonlight.overpowered_flowers.block.ApplePlantBlock;
import com.vexamoonlight.overpowered_flowers.OverpoweredFlowersMod;

public class OverpoweredFlowersModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(OverpoweredFlowersMod.MODID);
	public static final DeferredItem<Item> APPLE_PLANT;
	public static final DeferredItem<Item> GLASS_BOTTLE_PLANT;
	public static final DeferredItem<Item> GOLDEN_APPLE_PLANT;
	static {
		APPLE_PLANT = register("apple_plant", ApplePlantBlock.Item::new);
		GLASS_BOTTLE_PLANT = register("glass_bottle_plant", GlassBottlePlantBlock.Item::new);
		GOLDEN_APPLE_PLANT = register("golden_apple_plant", GoldenApplePlantBlock.Item::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static <I extends Item> DeferredItem<I> register(String name, Function<Item.Properties, ? extends I> supplier) {
		return REGISTRY.registerItem(name, supplier, Item.Properties::new);
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.registerItem(block.getId().getPath(), prop -> new BlockItem(block.get(), prop), () -> properties);
	}
}