package com.vexamoonlight.overpowered_flowers.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.resources.Identifier;

import java.util.function.Function;

import com.vexamoonlight.overpowered_flowers.block.GoldenApplePlantBlock;
import com.vexamoonlight.overpowered_flowers.block.GlassBottlePlantBlock;
import com.vexamoonlight.overpowered_flowers.block.ApplePlantBlock;
import com.vexamoonlight.overpowered_flowers.OverpoweredFlowersMod;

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

	private static DeferredBlock<Block> register(String name, Function<BlockBehaviour.Properties, ? extends Block> supplier) {
		DeferredBlock<Block> block = REGISTRY.registerBlock(name, supplier);
		REGISTRY.addAlias(
				// Old resource name.
				Identifier.fromNamespaceAndPath("god_tier_equipment", name),
				// new resource name.
				Identifier.fromNamespaceAndPath(OverpoweredFlowersMod.MODID, name));
		return block;
	}
}