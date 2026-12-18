package net.sfy.projectcollection.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.sfy.projectcollection.ProjectCollection;
import net.sfy.projectcollection.block.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ProjectCollection.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.ORANGE_MATTER_BLOCK);
        blockWithItem(ModBlocks.YELLOW_MATTER_BLOCK);
        blockWithItem(ModBlocks.LIME_MATTER_BLOCK);
        blockWithItem(ModBlocks.GREEN_MATTER_BLOCK);
        blockWithItem(ModBlocks.CYAN_MATTER_BLOCK);
        blockWithItem(ModBlocks.LIGHT_BLUE_MATTER_BLOCK);
        blockWithItem(ModBlocks.BLUE_MATTER_BLOCK);
        blockWithItem(ModBlocks.PURPLE_MATTER_BLOCK);
        blockWithItem(ModBlocks.MAGENTA_MATTER_BLOCK);
        blockWithItem(ModBlocks.PINK_MATTER_BLOCK);
        blockWithItem(ModBlocks.WHITE_MATTER_BLOCK);
        blockWithItem(ModBlocks.GRAY_MATTER_BLOCK);
        blockWithItem(ModBlocks.CELESTIAL_MATTER_BLOCK);

        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK1);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK2);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK3);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK4);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK5);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK6);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK7);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK8);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK9);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK10);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK11);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK12);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK13);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK14);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK15);
        blockWithItem(ModBlocks.ENERGY_COLLECTOR_MK16);
    }
    private void blockWithItem(DeferredBlock<?> deferredBlock) {
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}