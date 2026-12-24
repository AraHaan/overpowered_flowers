package com.vexamoonlight.overpowered_flowers.init;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import com.vexamoonlight.overpowered_flowers.block.*;
import com.vexamoonlight.overpowered_flowers.OverpoweredFlowersMod;

import java.util.function.Supplier;

public class OverpoweredFlowersModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(OverpoweredFlowersMod.MODID);
	public static final DeferredBlock<Block> APPLE_PLANT;
	public static final DeferredBlock<Block> GLASS_BOTTLE_PLANT;
	public static final DeferredBlock<Block> GOLDEN_APPLE_PLANT;
	static {
		APPLE_PLANT = register("apple_plant", ApplePlantBlock::new);
		GLASS_BOTTLE_PLANT = register("glass_bottle_plant", GlassBottlePlantBlock::new);
		GOLDEN_APPLE_PLANT = register("golden_apple_plant", GoldenApplePlantBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	public static DeferredBlock<Block> register(String name, Supplier<? extends Block> sup) {
		DeferredBlock<Block> block = REGISTRY.register(name, sup);
		REGISTRY.addAlias(
				// Old resource name.
				ResourceLocation.fromNamespaceAndPath("god_tier_equipment", name),
				// new resource name.
				ResourceLocation.fromNamespaceAndPath(OverpoweredFlowersMod.MODID, name));
		return block;
	}
}