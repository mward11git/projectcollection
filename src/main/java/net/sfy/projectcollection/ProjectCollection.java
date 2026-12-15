package net.sfy.projectcollection;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.sfy.projectcollection.block.ModBlocks;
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
    }
}
