package net.sfy.projectcollection.datagen;

import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.sfy.projectcollection.ProjectCollection;
import net.sfy.projectcollection.block.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ProjectCollection.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        for (var holder : ModBlocks.BLOCKS.getEntries()) {
            Block block = holder.value();
            simpleBlockWithItem(block, cubeAll(block));
        }
    }
}
