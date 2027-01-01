package net.sfy.projectcollection.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import moze_intel.projecte.gameObjs.PETags;
import net.sfy.projectcollection.ProjectCollection;
import net.sfy.projectcollection.block.ModBlocks;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ProjectCollection.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.ORANGE_MATTER_BLOCK.get())
                .add(ModBlocks.YELLOW_MATTER_BLOCK.get())
                .add(ModBlocks.LIME_MATTER_BLOCK.get())
                .add(ModBlocks.GREEN_MATTER_BLOCK.get())
                .add(ModBlocks.CYAN_MATTER_BLOCK.get())
                .add(ModBlocks.LIGHT_BLUE_MATTER_BLOCK.get())
                .add(ModBlocks.BLUE_MATTER_BLOCK.get())
                .add(ModBlocks.PURPLE_MATTER_BLOCK.get())
                .add(ModBlocks.MAGENTA_MATTER_BLOCK.get())
                .add(ModBlocks.PINK_MATTER_BLOCK.get())
                .add(ModBlocks.WHITE_MATTER_BLOCK.get())
                .add(ModBlocks.GRAY_MATTER_BLOCK.get())
                .add(ModBlocks.CELESTIAL_MATTER_BLOCK.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK1.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK2.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK3.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK4.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK5.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK6.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK7.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK8.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK9.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK10.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK11.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK12.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK13.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK14.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK15.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK16.get());
        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.ENERGY_COLLECTOR_MK1.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK2.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK3.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK4.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK5.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK6.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK7.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK8.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK9.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK10.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK11.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK12.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK13.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK14.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK15.get())
                .add(ModBlocks.ENERGY_COLLECTOR_MK16.get());
        tag(PETags.Blocks.NEEDS_RED_MATTER_TOOL)
                .add(ModBlocks.ORANGE_MATTER_BLOCK.get())
                .add(ModBlocks.YELLOW_MATTER_BLOCK.get())
                .add(ModBlocks.LIME_MATTER_BLOCK.get())
                .add(ModBlocks.GREEN_MATTER_BLOCK.get())
                .add(ModBlocks.CYAN_MATTER_BLOCK.get())
                .add(ModBlocks.LIGHT_BLUE_MATTER_BLOCK.get())
                .add(ModBlocks.BLUE_MATTER_BLOCK.get())
                .add(ModBlocks.PURPLE_MATTER_BLOCK.get())
                .add(ModBlocks.MAGENTA_MATTER_BLOCK.get())
                .add(ModBlocks.PINK_MATTER_BLOCK.get())
                .add(ModBlocks.WHITE_MATTER_BLOCK.get())
                .add(ModBlocks.GRAY_MATTER_BLOCK.get())
                .add(ModBlocks.CELESTIAL_MATTER_BLOCK.get());
    }
}
