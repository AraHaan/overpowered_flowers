package com.vexamoonlight.overpowered_flowers.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import com.vexamoonlight.overpowered_flowers.OverpoweredFlowersMod;

@EventBusSubscriber
public class OverpoweredFlowersModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, OverpoweredFlowersMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
			tabData.accept(OverpoweredFlowersModBlocks.APPLE_PLANT.get().asItem());
			tabData.accept(OverpoweredFlowersModBlocks.GLASS_BOTTLE_PLANT.get().asItem());
			tabData.accept(OverpoweredFlowersModBlocks.GOLDEN_APPLE_PLANT.get().asItem());
		}
	}
}