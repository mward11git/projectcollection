package net.sfy.projectcollection;

import moze_intel.projecte.api.capabilities.PECapabilities;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.sfy.projectcollection.block.ModBlocks;
import net.sfy.projectcollection.blockentity.ModBlockEntities;
import net.sfy.projectcollection.emc.EmcSyncEvents;
import net.sfy.projectcollection.emc.EmcSyncManager;
import net.sfy.projectcollection.item.ModCreativeModeTabs;
import net.sfy.projectcollection.item.ModItems;

@Mod(ProjectCollection.MODID)
public class ProjectCollection {
    public static final String MODID = "projectcollection";

    public ProjectCollection(IEventBus modEventBus, ModContainer modContainer) {
        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        modEventBus.addListener(this::addCreative);
        modEventBus.addListener(ProjectCollection::registerCapabilities);
        NeoForge.EVENT_BUS.addListener(EmcSyncEvents::onServerTick);
        NeoForge.EVENT_BUS.addListener(EmcSyncManager::onServerStopped);
    }

    private static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                PECapabilities.EMC_STORAGE_CAPABILITY,
                ModBlockEntities.ENERGY_COLLECTOR.get(),
                (blockEntity, side) -> blockEntity
        );
        event.registerBlockEntity(
                PECapabilities.EMC_STORAGE_CAPABILITY,
                ModBlockEntities.EMC_LINK.get(),
                (blockEntity, side) -> blockEntity
        );
        event.registerBlockEntity(
                PECapabilities.EMC_STORAGE_CAPABILITY,
                ModBlockEntities.ANTIMATTER_RELAY.get(),
                (blockEntity, side) -> blockEntity
        );
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            for (var item : ModItems.MATTER_ITEMS) {
                event.accept(item.get());
            }
        }
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            for (var block : ModBlocks.MATTER_BLOCKS) {
                event.accept(block.get());
            }
        }
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            for (var collector : ModBlocks.ENERGY_COLLECTORS) {
                event.accept(collector.get());
            }
        }
    }
}
