package net.sfy.projectcollection.datagen;

import moze_intel.projecte.gameObjs.registries.PEBlocks;
import moze_intel.projecte.gameObjs.registries.PEItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import net.sfy.projectcollection.Item.ModItems;
import net.sfy.projectcollection.block.ModBlocks;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ORANGE_MATTER_BLOCK.get())
                .define('M', ModItems.ORANGE_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_orange_matter", has(ModItems.ORANGE_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.YELLOW_MATTER_BLOCK.get())
                .define('M', ModItems.YELLOW_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_yellow_matter", has(ModItems.YELLOW_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIME_MATTER_BLOCK.get())
                .define('M', ModItems.LIME_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_lime_matter", has(ModItems.LIME_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GREEN_MATTER_BLOCK.get())
                .define('M', ModItems.GREEN_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_green_matter", has(ModItems.GREEN_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CYAN_MATTER_BLOCK.get())
                .define('M', ModItems.CYAN_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_cyan_matter", has(ModItems.CYAN_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.LIGHT_BLUE_MATTER_BLOCK.get())
                .define('M', ModItems.LIGHT_BLUE_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_light_blue_matter", has(ModItems.LIGHT_BLUE_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BLUE_MATTER_BLOCK.get())
                .define('M', ModItems.BLUE_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_blue_matter", has(ModItems.BLUE_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PURPLE_MATTER_BLOCK.get())
                .define('M', ModItems.PURPLE_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_purple_matter", has(ModItems.PURPLE_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.MAGENTA_MATTER_BLOCK.get())
                .define('M', ModItems.MAGENTA_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_magenta_matter", has(ModItems.MAGENTA_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PINK_MATTER_BLOCK.get())
                .define('M', ModItems.PINK_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_pink_matter", has(ModItems.PINK_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WHITE_MATTER_BLOCK.get())
                .define('M', ModItems.WHITE_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_white_matter", has(ModItems.WHITE_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRAY_MATTER_BLOCK.get())
                .define('M', ModItems.GRAY_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_gray_matter", has(ModItems.GRAY_MATTER))
                .save(recipeOutput);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CELESTIAL_MATTER_BLOCK.get())
                .define('M', ModItems.CELESTIAL_MATTER.get())
                .pattern("MM")
                .pattern("MM")
                .unlockedBy("has_celestial_matter", has(ModItems.CELESTIAL_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.ORANGE_MATTER.get(), 4)
                .requires(ModBlocks.ORANGE_MATTER_BLOCK)
                .unlockedBy("has_orange_matter_block", has(ModBlocks.ORANGE_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:orange_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ORANGE_MATTER.get())
                .define('M', PEItems.RED_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_red_matter", has(PEItems.RED_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.YELLOW_MATTER.get(), 4)
                .requires(ModBlocks.YELLOW_MATTER_BLOCK)
                .unlockedBy("has_yellow_matter_block", has(ModBlocks.YELLOW_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:yellow_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.YELLOW_MATTER.get())
                .define('M', ModItems.ORANGE_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_orange_matter", has(ModItems.ORANGE_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.LIME_MATTER.get(), 4)
                .requires(ModBlocks.LIME_MATTER_BLOCK)
                .unlockedBy("has_lime_matter_block", has(ModBlocks.LIME_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:lime_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIME_MATTER.get())
                .define('M', ModItems.YELLOW_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_yellow_matter", has(ModItems.YELLOW_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.GREEN_MATTER.get(), 4)
                .requires(ModBlocks.GREEN_MATTER_BLOCK)
                .unlockedBy("has_green_matter_block", has(ModBlocks.GREEN_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:green_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GREEN_MATTER.get())
                .define('M', ModItems.LIME_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_lime_matter", has(ModItems.LIME_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.CYAN_MATTER.get(), 4)
                .requires(ModBlocks.CYAN_MATTER_BLOCK)
                .unlockedBy("has_cyan_matter_block", has(ModBlocks.CYAN_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:cyan_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CYAN_MATTER.get())
                .define('M', ModItems.GREEN_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_green_matter", has(ModItems.GREEN_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.LIGHT_BLUE_MATTER.get(), 4)
                .requires(ModBlocks.LIGHT_BLUE_MATTER_BLOCK)
                .unlockedBy("has_light_blue_matter_block", has(ModBlocks.LIGHT_BLUE_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:light_blue_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIGHT_BLUE_MATTER.get())
                .define('M', ModItems.CYAN_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_cyan_matter", has(ModItems.CYAN_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.BLUE_MATTER.get(), 4)
                .requires(ModBlocks.BLUE_MATTER_BLOCK)
                .unlockedBy("has_orange_matter_block", has(ModBlocks.BLUE_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:blue_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.BLUE_MATTER.get())
                .define('M', ModItems.LIGHT_BLUE_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_light_blue_matter", has(ModItems.LIGHT_BLUE_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.PURPLE_MATTER.get(), 4)
                .requires(ModBlocks.PURPLE_MATTER_BLOCK)
                .unlockedBy("has_purple_matter_block", has(ModBlocks.PURPLE_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:purple_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.PURPLE_MATTER.get())
                .define('M', ModItems.BLUE_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_blue_matter", has(ModItems.BLUE_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.MAGENTA_MATTER.get(), 4)
                .requires(ModBlocks.MAGENTA_MATTER_BLOCK)
                .unlockedBy("has_magenta_matter_block", has(ModBlocks.MAGENTA_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:magenta_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.MAGENTA_MATTER.get())
                .define('M', ModItems.PURPLE_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_purple_matter", has(ModItems.PURPLE_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.PINK_MATTER.get(), 4)
                .requires(ModBlocks.PINK_MATTER_BLOCK)
                .unlockedBy("has_pink_matter_block", has(ModBlocks.PINK_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:pink_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.PINK_MATTER.get())
                .define('M', ModItems.MAGENTA_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_magenta_matter", has(ModItems.MAGENTA_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.WHITE_MATTER.get(), 4)
                .requires(ModBlocks.WHITE_MATTER_BLOCK)
                .unlockedBy("has_white_matter_block", has(ModBlocks.WHITE_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:white_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.WHITE_MATTER.get())
                .define('M', ModItems.PINK_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_pink_matter", has(ModItems.PINK_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.GRAY_MATTER.get(), 4)
                .requires(ModBlocks.GRAY_MATTER_BLOCK)
                .unlockedBy("has_orange_matter_block", has(ModBlocks.GRAY_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:gray_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.GRAY_MATTER.get())
                .define('M', ModItems.WHITE_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_white_matter", has(ModItems.WHITE_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.CELESTIAL_MATTER.get(), 4)
                .requires(ModBlocks.CELESTIAL_MATTER_BLOCK)
                .unlockedBy("has_celestial_matter_block", has(ModBlocks.CELESTIAL_MATTER_BLOCK))
                .save(recipeOutput, "projectcollection:celestial_matter_from_block");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CELESTIAL_MATTER.get())
                .define('M', ModItems.GRAY_MATTER.get())
                .define('F', PEItems.AETERNALIS_FUEL.get())
                .pattern("FFF")
                .pattern("MMM")
                .pattern("FFF")
                .unlockedBy("has_gray_matter", has(ModItems.GRAY_MATTER))
                .save(recipeOutput);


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
