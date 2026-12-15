package net.sfy.projectcollection.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.sfy.projectcollection.Item.ModItems;
import net.sfy.projectcollection.ProjectCollection;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ProjectCollection.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(ModItems.ORANGE_MATTER.get());
        basicItem(ModItems.YELLOW_MATTER.get());
        basicItem(ModItems.LIME_MATTER.get());
        basicItem(ModItems.GREEN_MATTER.get());
        basicItem(ModItems.CYAN_MATTER.get());
        basicItem(ModItems.LIGHT_BLUE_MATTER.get());
        basicItem(ModItems.BLUE_MATTER.get());
        basicItem(ModItems.PURPLE_MATTER.get());
        basicItem(ModItems.MAGENTA_MATTER.get());
        basicItem(ModItems.PINK_MATTER.get());
        basicItem(ModItems.WHITE_MATTER.get());
        basicItem(ModItems.GRAY_MATTER.get());
        basicItem(ModItems.CELESTIAL_MATTER.get());
    }
}
