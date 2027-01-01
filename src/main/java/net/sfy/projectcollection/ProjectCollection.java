package net.sfy.projectcollection;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.sfy.projectcollection.block.ModBlocks;
import net.sfy.projectcollection.item.ModCreativeModeTabs;
import net.sfy.projectcollection.item.ModItems;
import net.sfy.projectcollection.blockentity.ModBlockEntities;
import net.sfy.projectcollection.emc.EmcSyncEvents;
import net.sfy.projectcollection.emc.EmcSyncManager;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(ProjectCollection.MODID)
public class ProjectCollection {
    public static final String MODID = "projectcollection";

    public ProjectCollection(IEventBus modEventBus, ModContainer modContainer) {
        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        modEventBus.addListener(this::addCreative);
        NeoForge.EVENT_BUS.addListener(EmcSyncEvents::onServerTick);
        NeoForge.EVENT_BUS.addListener(EmcSyncManager::onServerStopped);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.ORANGE_MATTER);
            event.accept(ModItems.YELLOW_MATTER);
            event.accept(ModItems.LIME_MATTER);
            event.accept(ModItems.GREEN_MATTER);
            event.accept(ModItems.CYAN_MATTER);
            event.accept(ModItems.LIGHT_BLUE_MATTER);
            event.accept(ModItems.BLUE_MATTER);
            event.accept(ModItems.PURPLE_MATTER);
            event.accept(ModItems.MAGENTA_MATTER);
            event.accept(ModItems.PINK_MATTER);
            event.accept(ModItems.WHITE_MATTER);
            event.accept(ModItems.GRAY_MATTER);
            event.accept(ModItems.CELESTIAL_MATTER);
        }
        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.ORANGE_MATTER_BLOCK);
            event.accept(ModBlocks.YELLOW_MATTER_BLOCK);
            event.accept(ModBlocks.LIME_MATTER_BLOCK);
            event.accept(ModBlocks.GREEN_MATTER_BLOCK);
            event.accept(ModBlocks.CYAN_MATTER_BLOCK);
            event.accept(ModBlocks.LIGHT_BLUE_MATTER_BLOCK);
            event.accept(ModBlocks.BLUE_MATTER_BLOCK);
            event.accept(ModBlocks.PURPLE_MATTER_BLOCK);
            event.accept(ModBlocks.MAGENTA_MATTER_BLOCK);
            event.accept(ModBlocks.PINK_MATTER_BLOCK);
            event.accept(ModBlocks.WHITE_MATTER_BLOCK);
            event.accept(ModBlocks.GRAY_MATTER_BLOCK);
            event.accept(ModBlocks.CELESTIAL_MATTER_BLOCK);
        }
        if(event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK1);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK2);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK3);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK4);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK5);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK6);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK7);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK8);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK9);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK10);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK11);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK12);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK13);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK14);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK15);
            event.accept(ModBlocks.ENERGY_COLLECTOR_MK16);
        }
    }
}
