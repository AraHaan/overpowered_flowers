package com.vexamoonlight.overpowered_flowers.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import com.vexamoonlight.overpowered_flowers.block.*;
import com.vexamoonlight.overpowered_flowers.OverpoweredFlowersMod;

import java.util.function.Supplier;

public class OverpoweredFlowersModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, OverpoweredFlowersMod.MODID);
	public static final RegistryObject<Block> APPLE_PLANT;
	public static final RegistryObject<Block> GLASS_BOTTLE_PLANT;
	public static final RegistryObject<Block> GOLDEN_APPLE_PLANT;
	static {
		APPLE_PLANT = register("apple_plant", ApplePlantBlock::new);
		GLASS_BOTTLE_PLANT = register("glass_bottle_plant", GlassBottlePlantBlock::new);
		GOLDEN_APPLE_PLANT = register("golden_apple_plant", GoldenApplePlantBlock::new);
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	public static RegistryObject<Block> register(String name, Supplier<? extends Block> sup) {
		return REGISTRY.register(name, sup);
	}
}