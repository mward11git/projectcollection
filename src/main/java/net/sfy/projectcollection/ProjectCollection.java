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
