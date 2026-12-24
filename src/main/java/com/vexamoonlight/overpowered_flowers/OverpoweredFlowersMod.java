package com.vexamoonlight.overpowered_flowers;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.MissingMappingsEvent;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.util.thread.SidedThreadGroups;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.server.TickTask;
import net.minecraft.network.FriendlyByteBuf;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Queue;
import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;

import it.unimi.dsi.fastutil.ints.IntObjectPair;
import it.unimi.dsi.fastutil.ints.IntObjectImmutablePair;

import com.vexamoonlight.overpowered_flowers.init.OverpoweredFlowersModTabs;
import com.vexamoonlight.overpowered_flowers.init.OverpoweredFlowersModItems;
import com.vexamoonlight.overpowered_flowers.init.OverpoweredFlowersModBlocks;

@Mod("overpowered_flowers")
public class OverpoweredFlowersMod {
	public static final Logger LOGGER = LogManager.getLogger(OverpoweredFlowersMod.class);
	public static final String MODID = "overpowered_flowers";

	public OverpoweredFlowersMod(FMLJavaModLoadingContext context) {
		// Start of user code block mod constructor
		// End of user code block mod constructor
		MinecraftForge.EVENT_BUS.register(this);
		IEventBus bus = context.getModEventBus();
		OverpoweredFlowersModBlocks.REGISTRY.register(bus);
		OverpoweredFlowersModItems.REGISTRY.register(bus);
		OverpoweredFlowersModTabs.REGISTRY.register(bus);
		// Start of user code block mod init
		// End of user code block mod init
	}

	// Start of user code block mod methods
	// End of user code block mod methods
	private static final String PROTOCOL_VERSION = "1";
	public static final SimpleChannel PACKET_HANDLER = NetworkRegistry.newSimpleChannel(ResourceLocation.fromNamespaceAndPath(MODID, MODID), () -> PROTOCOL_VERSION, PROTOCOL_VERSION::equals, PROTOCOL_VERSION::equals);
	private static int messageID = 0;

	public static <T> void addNetworkMessage(Class<T> messageType, BiConsumer<T, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, T> decoder, BiConsumer<T, Supplier<NetworkEvent.Context>> messageConsumer) {
		PACKET_HANDLER.registerMessage(messageID, messageType, encoder, decoder, messageConsumer);
		messageID++;
	}

	private static final Queue<IntObjectPair<Runnable>> workToBeScheduled = new ConcurrentLinkedQueue<>();
	private static final PriorityQueue<TickTask> workQueue = new PriorityQueue<>(Comparator.comparingInt(TickTask::getTick));

	public static void queueServerWork(int delay, Runnable action) {
		if (Thread.currentThread().getThreadGroup() == SidedThreadGroups.SERVER)
			workToBeScheduled.add(new IntObjectImmutablePair<>(delay, action));
	}

	@SubscribeEvent
	public void tick(TickEvent.ServerTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			int currentTick = event.getServer().getTickCount();
			IntObjectPair<Runnable> work;
			while ((work = workToBeScheduled.poll()) != null) {
				workQueue.add(new TickTask(currentTick + work.leftInt(), work.right()));
			}
			while (!workQueue.isEmpty() && currentTick >= workQueue.peek().getTick()) {
				workQueue.poll().run();
			}
		}
	}

	@SubscribeEvent
	public void onMissingMappings(MissingMappingsEvent event) {
        for (MissingMappingsEvent.Mapping<Block> mapping : event.getMappings(ForgeRegistries.Keys.BLOCKS, "god_tier_equipment")) {
            switch (mapping.getKey().toString()) {
                case "god_tier_equipment:apple_plant":
                    mapping.remap(OverpoweredFlowersModBlocks.APPLE_PLANT.get());
                    break;
                case "god_tier_equipment:glass_bottle_plant":
                    mapping.remap(OverpoweredFlowersModBlocks.GLASS_BOTTLE_PLANT.get());
                    break;
                case "god_tier_equipment:golden_apple_plant":
                    mapping.remap(OverpoweredFlowersModBlocks.GOLDEN_APPLE_PLANT.get());
                    break;
                default:
                    break;
            }
        }

		for (MissingMappingsEvent.Mapping<Item> mapping : event.getMappings(ForgeRegistries.Keys.ITEMS, "god_tier_equipment"))
		{
			switch (mapping.getKey().toString()) {
				case "god_tier_equipment:apple_plant":
					mapping.remap(OverpoweredFlowersModItems.APPLE_PLANT.get());
					break;
				case "god_tier_equipment:glass_bottle_plant":
					mapping.remap(OverpoweredFlowersModItems.GLASS_BOTTLE_PLANT.get());
					break;
				case "god_tier_equipment:golden_apple_plant":
					mapping.remap(OverpoweredFlowersModItems.GOLDEN_APPLE_PLANT.get());
					break;
				default:
					break;
			}
		}
    }
}