package net.sfy.projectcollection.datagen;

import moze_intel.projecte.gameObjs.PETags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.sfy.projectcollection.ProjectCollection;
import net.sfy.projectcollection.block.EmcLinkBlock;
import net.sfy.projectcollection.block.EnergyCollectorBlock;
import net.sfy.projectcollection.block.MatterBlock;
import net.sfy.projectcollection.block.ModBlocks;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ProjectCollection.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        var pickaxe = tag(BlockTags.MINEABLE_WITH_PICKAXE);
        var ironTool = tag(BlockTags.NEEDS_IRON_TOOL);
        var redMatterTool = tag(PETags.Blocks.NEEDS_RED_MATTER_TOOL);

        for (var holder : ModBlocks.BLOCKS.getEntries()) {
            Block block = holder.value();

            if (block instanceof EnergyCollectorBlock) {
                pickaxe.add(block);
                ironTool.add(block);
            } else if (block instanceof MatterBlock) {
                pickaxe.add(block);
                redMatterTool.add(block);
            } else if (block instanceof EmcLinkBlock) {
                pickaxe.add(block);
                ironTool.add(block);
            }
        }
    }
}
