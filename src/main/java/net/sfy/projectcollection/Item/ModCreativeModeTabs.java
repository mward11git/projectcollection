package net.sfy.projectcollection.Item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.sfy.projectcollection.block.ModBlocks;
import net.sfy.projectcollection.ProjectCollection;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ProjectCollection.MODID);

    public static final Supplier<CreativeModeTab> PROJECTCOLLECTION_TAB = CREATIVE_MODE_TAB.register("projectcollection_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ORANGE_MATTER.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath("projecte", "projecte"))
                    .title(Component.translatable("creativetab.projectcollection.projectcollection"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.ORANGE_MATTER);
                        output.accept(ModBlocks.ORANGE_MATTER_BLOCK);
                        output.accept(ModItems.YELLOW_MATTER);
                        output.accept(ModBlocks.YELLOW_MATTER_BLOCK);
                        output.accept(ModItems.LIME_MATTER);
                        output.accept(ModBlocks.LIME_MATTER_BLOCK);
                        output.accept(ModItems.GREEN_MATTER);
                        output.accept(ModBlocks.GREEN_MATTER_BLOCK);
                        output.accept(ModItems.CYAN_MATTER);
                        output.accept(ModBlocks.CYAN_MATTER_BLOCK);
                        output.accept(ModItems.LIGHT_BLUE_MATTER);
                        output.accept(ModBlocks.LIGHT_BLUE_MATTER_BLOCK);
                        output.accept(ModItems.BLUE_MATTER);
                        output.accept(ModBlocks.BLUE_MATTER_BLOCK);
                        output.accept(ModItems.PURPLE_MATTER);
                        output.accept(ModBlocks.PURPLE_MATTER_BLOCK);
                        output.accept(ModItems.MAGENTA_MATTER);
                        output.accept(ModBlocks.MAGENTA_MATTER_BLOCK);
                        output.accept(ModItems.PINK_MATTER);
                        output.accept(ModBlocks.PINK_MATTER_BLOCK);
                        output.accept(ModItems.WHITE_MATTER);
                        output.accept(ModBlocks.WHITE_MATTER_BLOCK);
                        output.accept(ModItems.GRAY_MATTER);
                        output.accept(ModBlocks.GRAY_MATTER_BLOCK);
                        output.accept(ModItems.CELESTIAL_MATTER);
                        output.accept(ModBlocks.CELESTIAL_MATTER_BLOCK);

                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK1);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK2);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK3);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK4);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK5);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK6);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK7);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK8);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK9);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK10);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK11);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK12);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK13);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK14);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK15);
                        output.accept(ModBlocks.ENERGY_COLLECTOR_MK16);
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
