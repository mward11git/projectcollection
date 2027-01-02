package net.sfy.projectcollection.block;

import moze_intel.projecte.gameObjs.EnumMatterType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.sfy.projectcollection.ProjectCollection;
import net.sfy.projectcollection.item.ModItems;

import java.util.List;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ProjectCollection.MODID);

    // Matter Blocks

    public static final DeferredBlock<MatterBlock> ORANGE_MATTER_BLOCK = registerMatterBlock("orange_matter_block");
    public static final DeferredBlock<MatterBlock> YELLOW_MATTER_BLOCK = registerMatterBlock("yellow_matter_block");
    public static final DeferredBlock<MatterBlock> LIME_MATTER_BLOCK = registerMatterBlock("lime_matter_block");
    public static final DeferredBlock<MatterBlock> GREEN_MATTER_BLOCK = registerMatterBlock("green_matter_block");
    public static final DeferredBlock<MatterBlock> CYAN_MATTER_BLOCK = registerMatterBlock("cyan_matter_block");
    public static final DeferredBlock<MatterBlock> LIGHT_BLUE_MATTER_BLOCK = registerMatterBlock("light_blue_matter_block");
    public static final DeferredBlock<MatterBlock> BLUE_MATTER_BLOCK = registerMatterBlock("blue_matter_block");
    public static final DeferredBlock<MatterBlock> PURPLE_MATTER_BLOCK = registerMatterBlock("purple_matter_block");
    public static final DeferredBlock<MatterBlock> MAGENTA_MATTER_BLOCK = registerMatterBlock("magenta_matter_block");
    public static final DeferredBlock<MatterBlock> PINK_MATTER_BLOCK = registerMatterBlock("pink_matter_block");
    public static final DeferredBlock<MatterBlock> WHITE_MATTER_BLOCK = registerMatterBlock("white_matter_block");
    public static final DeferredBlock<MatterBlock> GRAY_MATTER_BLOCK = registerMatterBlock("gray_matter_block");
    public static final DeferredBlock<MatterBlock> CELESTIAL_MATTER_BLOCK = registerMatterBlock("celestial_matter_block");

    // Energy Collectors

    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK1 = registerEnergyCollectorBlock(1);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK2 = registerEnergyCollectorBlock(2);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK3 = registerEnergyCollectorBlock(3);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK4 = registerEnergyCollectorBlock(4);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK5 = registerEnergyCollectorBlock(5);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK6 = registerEnergyCollectorBlock(6);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK7 = registerEnergyCollectorBlock(7);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK8 = registerEnergyCollectorBlock(8);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK9 = registerEnergyCollectorBlock(9);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK10 = registerEnergyCollectorBlock(10);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK11 = registerEnergyCollectorBlock(11);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK12 = registerEnergyCollectorBlock(12);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK13 = registerEnergyCollectorBlock(13);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK14 = registerEnergyCollectorBlock(14);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK15 = registerEnergyCollectorBlock(15);
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK16 = registerEnergyCollectorBlock(16);

    // Antimatter Relays
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK1 = registerAntimatterRelayBlock(1);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK2= registerAntimatterRelayBlock(2);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK3 = registerAntimatterRelayBlock(3);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK4 = registerAntimatterRelayBlock(4);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK5 = registerAntimatterRelayBlock(5);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK6 = registerAntimatterRelayBlock(6);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK7 = registerAntimatterRelayBlock(7);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK8 = registerAntimatterRelayBlock(8);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK9 = registerAntimatterRelayBlock(9);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK10 = registerAntimatterRelayBlock(10);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK11 = registerAntimatterRelayBlock(11);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK12 = registerAntimatterRelayBlock(12);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK13 = registerAntimatterRelayBlock(13);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK14 = registerAntimatterRelayBlock(14);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK15 = registerAntimatterRelayBlock(15);
    public static final DeferredBlock<AntimatterRelayBlock> ANTIMATTER_RELAY_MK16 = registerAntimatterRelayBlock(16);

    // EMC Links

    public static final DeferredBlock<EmcLinkBlock> ENERGY_EMC_LINK = registerBlock("energy_emc_link",
            () -> new EmcLinkBlock(
                    BlockBehaviour.Properties.of()
                            .strength(20f,60f)
                            .requiresCorrectToolForDrops()
            ));

    public static final List<DeferredBlock<MatterBlock>> MATTER_BLOCKS = List.of(
            ORANGE_MATTER_BLOCK,
            YELLOW_MATTER_BLOCK,
            LIME_MATTER_BLOCK,
            GREEN_MATTER_BLOCK,
            CYAN_MATTER_BLOCK,
            LIGHT_BLUE_MATTER_BLOCK,
            BLUE_MATTER_BLOCK,
            PURPLE_MATTER_BLOCK,
            MAGENTA_MATTER_BLOCK,
            PINK_MATTER_BLOCK,
            WHITE_MATTER_BLOCK,
            GRAY_MATTER_BLOCK,
            CELESTIAL_MATTER_BLOCK
    );

    public static final List<DeferredBlock<EnergyCollectorBlock>> ENERGY_COLLECTORS = List.of(
            ENERGY_COLLECTOR_MK1,
            ENERGY_COLLECTOR_MK2,
            ENERGY_COLLECTOR_MK3,
            ENERGY_COLLECTOR_MK4,
            ENERGY_COLLECTOR_MK5,
            ENERGY_COLLECTOR_MK6,
            ENERGY_COLLECTOR_MK7,
            ENERGY_COLLECTOR_MK8,
            ENERGY_COLLECTOR_MK9,
            ENERGY_COLLECTOR_MK10,
            ENERGY_COLLECTOR_MK11,
            ENERGY_COLLECTOR_MK12,
            ENERGY_COLLECTOR_MK13,
            ENERGY_COLLECTOR_MK14,
            ENERGY_COLLECTOR_MK15,
            ENERGY_COLLECTOR_MK16
    );

    public static final List<DeferredBlock<AntimatterRelayBlock>> ANTIMATTER_RELAYS = List.of(
            ANTIMATTER_RELAY_MK1,
            ANTIMATTER_RELAY_MK2,
            ANTIMATTER_RELAY_MK3,
            ANTIMATTER_RELAY_MK4,
            ANTIMATTER_RELAY_MK5,
            ANTIMATTER_RELAY_MK6,
            ANTIMATTER_RELAY_MK7,
            ANTIMATTER_RELAY_MK8,
            ANTIMATTER_RELAY_MK9,
            ANTIMATTER_RELAY_MK10,
            ANTIMATTER_RELAY_MK11,
            ANTIMATTER_RELAY_MK12,
            ANTIMATTER_RELAY_MK13,
            ANTIMATTER_RELAY_MK14,
            ANTIMATTER_RELAY_MK15,
            ANTIMATTER_RELAY_MK16
    );

    public static final List<DeferredBlock<EmcLinkBlock>> EMC_LINKS = List.of(
            ENERGY_EMC_LINK
    );


    private static DeferredBlock<MatterBlock> registerMatterBlock(String name) {
        return registerBlock(name, () -> new MatterBlock(
                BlockBehaviour.Properties.of()
                        .strength(2000000f, 6000000f)
                        .requiresCorrectToolForDrops(),
                EnumMatterType.RED_MATTER
        ));
    }

    private static DeferredBlock<EnergyCollectorBlock> registerEnergyCollectorBlock(int tier) {
        return registerBlock("energy_collector_mk" + tier, () -> new EnergyCollectorBlock(
                BlockBehaviour.Properties.of()
                        .strength(5f, 5f)
                        .requiresCorrectToolForDrops(),
                1L << (2 * (tier - 1))
        ));
    }

    private static DeferredBlock<AntimatterRelayBlock> registerAntimatterRelayBlock(int tier) {
        return registerBlock("antimatter_relay_mk" + tier, () -> new AntimatterRelayBlock(
                BlockBehaviour.Properties.of()
                        .strength(5f, 5f)
                        .requiresCorrectToolForDrops(),
                1L << (2 * (tier - 1))
        ));
    }

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
