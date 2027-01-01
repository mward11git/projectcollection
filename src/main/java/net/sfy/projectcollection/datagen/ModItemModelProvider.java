package net.sfy.projectcollection.datagen;

import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.sfy.projectcollection.ProjectCollection;
import net.sfy.projectcollection.item.ModItems;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ProjectCollection.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        for (var item : ModItems.MATTER_ITEMS) {
            basicItem(item.get());
        }
    }
}
