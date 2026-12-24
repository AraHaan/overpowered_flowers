package com.vexamoonlight.overpowered_flowers.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;

import net.minecraft.world.item.Item;
import net.minecraft.resources.Identifier;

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

	private static DeferredItem<Item> register(String name, Function<Item.Properties, ? extends Item> supplier) {
		DeferredItem<Item> item = REGISTRY.registerItem(name, supplier, Item.Properties::new);
		REGISTRY.addAlias(
				// Old resource name.
				Identifier.fromNamespaceAndPath("god_tier_equipment", name),
				// new resource name.
				Identifier.fromNamespaceAndPath(OverpoweredFlowersMod.MODID, name));
		return item;
	}
}