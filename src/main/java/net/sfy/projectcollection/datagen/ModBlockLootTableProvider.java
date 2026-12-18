package net.sfy.projectcollection.datagen;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.sfy.projectcollection.block.ModBlocks;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.ORANGE_MATTER_BLOCK.get());
        dropSelf(ModBlocks.YELLOW_MATTER_BLOCK.get());
        dropSelf(ModBlocks.LIME_MATTER_BLOCK.get());
        dropSelf(ModBlocks.GREEN_MATTER_BLOCK.get());
        dropSelf(ModBlocks.CYAN_MATTER_BLOCK.get());
        dropSelf(ModBlocks.LIGHT_BLUE_MATTER_BLOCK.get());
        dropSelf(ModBlocks.BLUE_MATTER_BLOCK.get());
        dropSelf(ModBlocks.PURPLE_MATTER_BLOCK.get());
        dropSelf(ModBlocks.MAGENTA_MATTER_BLOCK.get());
        dropSelf(ModBlocks.PINK_MATTER_BLOCK.get());
        dropSelf(ModBlocks.WHITE_MATTER_BLOCK.get());
        dropSelf(ModBlocks.GRAY_MATTER_BLOCK.get());
        dropSelf(ModBlocks.CELESTIAL_MATTER_BLOCK.get());

        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK1.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK2.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK3.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK4.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK5.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK6.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK7.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK8.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK9.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK10.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK11.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK12.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK13.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK14.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK15.get());
        dropSelf(ModBlocks.ENERGY_COLLECTOR_MK16.get());
    }

    @Override
    protected  Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}