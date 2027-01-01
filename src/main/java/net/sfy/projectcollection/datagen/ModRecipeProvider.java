package net.sfy.projectcollection.datagen;

import moze_intel.projecte.gameObjs.registries.PEBlocks;
import moze_intel.projecte.gameObjs.registries.PEItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import net.sfy.projectcollection.item.ModItems;
import net.sfy.projectcollection.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {

        // Matter items -> blocks
        for (int i = 0; i < ModItems.MATTER_ITEMS.size(); i++) {
            var item = ModItems.MATTER_ITEMS.get(i);
            var block = ModBlocks.MATTER_BLOCKS.get(i);
            String name = item.getId().getPath();

            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, block.get())
                    .define('M', item.get())
                    .pattern("MM")
                    .pattern("MM")
                    .unlockedBy("has_" + name, has(item.get()))
                    .save(recipeOutput);
        }

        // Matter blocks -> items
        for (int i = 0; i < ModItems.MATTER_ITEMS.size(); i++) {
            var item = ModItems.MATTER_ITEMS.get(i);
            var block = ModBlocks.MATTER_BLOCKS.get(i);
            String name = item.getId().getPath();

            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, item.get(), 4)
                    .requires(block.get())
                    .unlockedBy("has_" + name + "_block", has(block.get()))
                    .save(recipeOutput, "projectcollection:" + name + "_from_block");
        }

        // Matter item upgrades
        var previousMatter = PEItems.RED_MATTER.get();
        String previousName = "red_matter";

        for (var item : ModItems.MATTER_ITEMS) {
            String name = item.getId().getPath();

            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, item.get())
                    .define('M', previousMatter)
                    .define('F', PEItems.AETERNALIS_FUEL.get())
                    .pattern("FFF")
                    .pattern("MMM")
                    .pattern("FFF")
                    .unlockedBy("has_" + previousName, has(previousMatter))
                    .save(recipeOutput);

            previousMatter = item.get();
            previousName = name;
        }

        // Energy Collectors
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK1.get())
                .requires(PEBlocks.COLLECTOR)
                .unlockedBy("has_pe_collector_mk1", has(PEBlocks.COLLECTOR))
                .save(recipeOutput, "projectcollection:energy_collector_mk1_from_pe");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK1.get())
                .define('G', Blocks.GLOWSTONE)
                .define('S', Blocks.GLASS)
                .define('A', PEBlocks.AETERNALIS_FUEL)
                .define('F', Blocks.FURNACE)
                .pattern("GSG")
                .pattern("GAG")
                .pattern("GFG")
                .unlockedBy("has_aeternalis_fuel", has(PEItems.AETERNALIS_FUEL))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK2.get())
                .requires(PEBlocks.COLLECTOR_MK2)
                .unlockedBy("has_pe_collector_mk2", has(PEBlocks.COLLECTOR_MK2))
                .save(recipeOutput, "projectcollection:energy_collector_mk2_from_pe");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK2.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK1)
                .requires(PEItems.DARK_MATTER)
                .unlockedBy("has_dark_matter", has(PEItems.DARK_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK3.get())
                .requires(PEBlocks.COLLECTOR_MK3)
                .unlockedBy("has_pe_collector_mk3", has(PEBlocks.COLLECTOR_MK3))
                .save(recipeOutput, "projectcollection:energy_collector_mk3_from_pe");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK3.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK2)
                .requires(PEItems.RED_MATTER)
                .unlockedBy("has_red_matter", has(PEItems.RED_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK4.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK3)
                .requires(ModItems.ORANGE_MATTER)
                .unlockedBy("has_orange_matter", has(ModItems.ORANGE_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK5.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK4)
                .requires(ModItems.YELLOW_MATTER)
                .unlockedBy("has_yellow_matter", has(ModItems.YELLOW_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK6.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK5)
                .requires(ModItems.LIME_MATTER)
                .unlockedBy("has_lime_matter", has(ModItems.LIME_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK7.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK6)
                .requires(ModItems.GREEN_MATTER)
                .unlockedBy("has_green_matter", has(ModItems.GREEN_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK8.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK7)
                .requires(ModItems.CYAN_MATTER)
                .unlockedBy("has_cyan_matter", has(ModItems.CYAN_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK9.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK8)
                .requires(ModItems.LIGHT_BLUE_MATTER)
                .unlockedBy("has_light_blue_matter", has(ModItems.LIGHT_BLUE_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK10.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK9)
                .requires(ModItems.BLUE_MATTER)
                .unlockedBy("has_blue_matter", has(ModItems.BLUE_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK11.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK10)
                .requires(ModItems.PURPLE_MATTER)
                .unlockedBy("has_purple_matter", has(ModItems.BLUE_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK12.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK11)
                .requires(ModItems.MAGENTA_MATTER)
                .unlockedBy("has_magenta_matter", has(ModItems.PURPLE_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK13.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK12)
                .requires(ModItems.PINK_MATTER)
                .unlockedBy("has_pink_matter", has(ModItems.PINK_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK14.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK13)
                .requires(ModItems.WHITE_MATTER)
                .unlockedBy("has_white_matter", has(ModItems.WHITE_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK15.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK14)
                .requires(ModItems.GRAY_MATTER)
                .unlockedBy("has_gray_matter", has(ModItems.GRAY_MATTER))
                .save(recipeOutput);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ENERGY_COLLECTOR_MK16.get())
                .requires(ModBlocks.ENERGY_COLLECTOR_MK15)
                .requires(ModItems.CELESTIAL_MATTER)
                .unlockedBy("has_celestial_matter", has(ModItems.CELESTIAL_MATTER))
                .save(recipeOutput);
    }
}
