package net.sfy.projectcollection;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.sfy.projectcollection.Block.ModBlocks;
import net.sfy.projectcollection.Item.ModCreativeModeTabs;
import net.sfy.projectcollection.Item.ModItems;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(ProjectCollection.MODID)
public class ProjectCollection {
    public static final String MODID = "projectcollection";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ProjectCollection(IEventBus modEventBus, ModContainer modContainer) {
        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        modEventBus.addListener(this::addCreative);
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.ORANGE_MATTER);
        }
        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModBlocks.ORANGE_MATTER_BLOCK);
        }
    }
}
