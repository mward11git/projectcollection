package net.sfy.projectcollection.datagen;

import moze_intel.projecte.gameObjs.registries.PEBlocks;
import moze_intel.projecte.gameObjs.registries.PEItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;
import net.neoforged.neoforge.common.data.internal.NeoForgeBlockTagsProvider;
import net.sfy.projectcollection.block.ModBlocks;
import net.sfy.projectcollection.item.ModItems;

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

        // Energy Collectors tiers 1 - 3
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

        // Energy Collector upgrades tier 4+
        for (int i = 3; i < ModBlocks.ENERGY_COLLECTORS.size(); i++) {
            var collector = ModBlocks.ENERGY_COLLECTORS.get(i);
            var previousCollector = ModBlocks.ENERGY_COLLECTORS.get(i - 1);
            var matter = ModItems.MATTER_ITEMS.get(i - 3);
            String matterName = matter.getId().getPath();

            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, collector.get())
                    .requires(previousCollector.get())
                    .requires(matter.get())
                    .unlockedBy("has_" + matterName, has(matter.get()))
                    .save(recipeOutput);
        }

        // Antimatter Relays tier 1-3
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ANTIMATTER_RELAY_MK1.get())
                .requires(PEBlocks.RELAY)
                .unlockedBy("has_pe_relay_mk1", has(PEBlocks.RELAY))
                .save(recipeOutput, "projectcollection:animatter_relay_mk1_from_pe");
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.ANTIMATTER_RELAY_MK1.get())
                .define('O', Blocks.OBSIDIAN)
                .define('S', Blocks.GLASS)
                .define('A', PEBlocks.AETERNALIS_FUEL)
                .pattern("OSO")
                .pattern("OAO")
                .pattern("OOO")
                .unlockedBy("has_aeternalis_fuel", has(PEItems.AETERNALIS_FUEL))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ANTIMATTER_RELAY_MK2.get())
                .requires(PEBlocks.RELAY_MK2)
                .unlockedBy("has_pe_relay_mk2", has(PEBlocks.RELAY_MK2))
                .save(recipeOutput, "projectcollection:antimatter_relay_mk2_from_pe");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ANTIMATTER_RELAY_MK2.get())
                .requires(ModBlocks.ANTIMATTER_RELAY_MK1)
                .requires(PEItems.DARK_MATTER)
                .unlockedBy("has_dark_matter", has(PEItems.DARK_MATTER))
                .save(recipeOutput);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ANTIMATTER_RELAY_MK3.get())
                .requires(PEBlocks.RELAY_MK3)
                .unlockedBy("has_pe_relay_mk3", has(PEBlocks.RELAY_MK3))
                .save(recipeOutput, "projectcollection:antimatter_relay_mk3_from_pe");
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModBlocks.ANTIMATTER_RELAY_MK3.get())
                .requires(ModBlocks.ANTIMATTER_RELAY_MK2)
                .requires(PEItems.RED_MATTER)
                .unlockedBy("has_red_matter", has(PEItems.RED_MATTER))
                .save(recipeOutput);

        // Antimatter relay upgrades tier 4+
        for (int i = 3; i < ModBlocks.ANTIMATTER_RELAYS.size(); i++) {
            var relay = ModBlocks.ANTIMATTER_RELAYS.get(i);
            var previousRelay = ModBlocks.ANTIMATTER_RELAYS.get(i - 1);
            var matter = ModItems.MATTER_ITEMS.get(i - 3);
            String matterName = matter.getId().getPath();

            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, relay.get())
                    .requires(previousRelay.get())
                    .requires(matter.get())
                    .unlockedBy("has_" + matterName, has(matter.get()))
                    .save(recipeOutput);
        }

        // EMC Links
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.ENERGY_EMC_LINK.get())
                .define('1', PEItems.LOW_COVALENCE_DUST)
                .define('2', PEItems.MEDIUM_COVALENCE_DUST)
                .define('3', PEItems.HIGH_COVALENCE_DUST)
                .define('M', PEItems.RED_MATTER)
                .define('S', Ingredient.of(Tags.Items.STONES))
                .pattern("123")
                .pattern("SMS")
                .pattern("123")
                .unlockedBy("has_red_matter", has(PEItems.RED_MATTER))
                .save(recipeOutput);
    }
}
