package com.vexamoonlight.overpowered_flowers.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import com.vexamoonlight.overpowered_flowers.OverpoweredFlowersMod;

import java.util.function.Supplier;

public class OverpoweredFlowersModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, OverpoweredFlowersMod.MODID);
	public static final RegistryObject<Item> APPLE_PLANT;
	public static final RegistryObject<Item> GLASS_BOTTLE_PLANT;
	public static final RegistryObject<Item> GOLDEN_APPLE_PLANT;
	static {
		APPLE_PLANT = block(OverpoweredFlowersModBlocks.APPLE_PLANT);
		GLASS_BOTTLE_PLANT = block(OverpoweredFlowersModBlocks.GLASS_BOTTLE_PLANT);
		GOLDEN_APPLE_PLANT = block(OverpoweredFlowersModBlocks.GOLDEN_APPLE_PLANT);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return block(block, new Item.Properties());
	}

	private static RegistryObject<Item> block(RegistryObject<Block> block, Item.Properties properties) {
		return register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}

	public static RegistryObject<Item> register(final String name, final Supplier<? extends Item> sup) {
		return REGISTRY.register(name, sup);
	}
}