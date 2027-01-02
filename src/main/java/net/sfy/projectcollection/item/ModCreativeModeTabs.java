package net.sfy.projectcollection.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.sfy.projectcollection.ProjectCollection;
import net.sfy.projectcollection.block.ModBlocks;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ProjectCollection.MODID);

    public static final Supplier<CreativeModeTab> PROJECTCOLLECTION_TAB = CREATIVE_MODE_TAB.register("projectcollection_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.ORANGE_MATTER.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath("projecte", "projecte"))
                    .title(Component.translatable("creativetab.projectcollection.projectcollection"))
                    .displayItems((itemDisplayParameters, output) -> {
                        for (int i = 0; i < ModItems.MATTER_ITEMS.size(); i++) {
                            output.accept(ModItems.MATTER_ITEMS.get(i).get());
                            output.accept(ModBlocks.MATTER_BLOCKS.get(i).get());
                        }
                        for (var collector : ModBlocks.ENERGY_COLLECTORS) {
                            output.accept(collector.get());
                        }
                        for (var amRelay : ModBlocks.ANTIMATTER_RELAYS) {
                            output.accept(amRelay.get());
                        }
                        for (var emcLink : ModBlocks.EMC_LINKS) {
                            output.accept(emcLink.get());
                        }
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
