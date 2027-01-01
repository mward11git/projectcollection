package net.sfy.projectcollection.block;

import moze_intel.projecte.gameObjs.EnumMatterType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.sfy.projectcollection.item.ModItems;
import net.sfy.projectcollection.ProjectCollection;

import java.util.List;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ProjectCollection.MODID);

    // Matter Blocks

    public static final DeferredBlock<MatterBlock> ORANGE_MATTER_BLOCK = registerBlock("orange_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> YELLOW_MATTER_BLOCK = registerBlock("yellow_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> LIME_MATTER_BLOCK = registerBlock("lime_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> GREEN_MATTER_BLOCK = registerBlock("green_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> CYAN_MATTER_BLOCK = registerBlock("cyan_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> LIGHT_BLUE_MATTER_BLOCK = registerBlock("light_blue_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> BLUE_MATTER_BLOCK = registerBlock("blue_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> PURPLE_MATTER_BLOCK = registerBlock("purple_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> MAGENTA_MATTER_BLOCK = registerBlock("magenta_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> PINK_MATTER_BLOCK = registerBlock("pink_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> WHITE_MATTER_BLOCK = registerBlock("white_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> GRAY_MATTER_BLOCK = registerBlock("gray_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));
    public static final DeferredBlock<MatterBlock> CELESTIAL_MATTER_BLOCK = registerBlock("celestial_matter_block",
            () -> new MatterBlock(
                    BlockBehaviour.Properties.of()
                            .strength(2000000f, 6000000f)
                            .requiresCorrectToolForDrops(),
                    EnumMatterType.RED_MATTER
            ));

    // Energy Collectors

    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK1 = registerBlock("energy_collector_mk1",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    1
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK2 = registerBlock("energy_collector_mk2",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    4
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK3 = registerBlock("energy_collector_mk3",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    16
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK4 = registerBlock("energy_collector_mk4",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    64
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK5 = registerBlock("energy_collector_mk5",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    256
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK6 = registerBlock("energy_collector_mk6",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    1024
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK7 = registerBlock("energy_collector_mk7",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    4096
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK8 = registerBlock("energy_collector_mk8",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    16384
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK9 = registerBlock("energy_collector_mk9",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    65536
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK10 = registerBlock("energy_collector_mk10",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    262144
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK11 = registerBlock("energy_collector_mk11",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    1048576
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK12 = registerBlock("energy_collector_mk12",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    4194304
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK13 = registerBlock("energy_collector_mk13",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    16777216
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK14 = registerBlock("energy_collector_mk14",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    67108864
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK15 = registerBlock("energy_collector_mk15",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    268435456
            ));
    public static final DeferredBlock<EnergyCollectorBlock> ENERGY_COLLECTOR_MK16 = registerBlock("energy_collector_mk16",
            () -> new EnergyCollectorBlock(
                    BlockBehaviour.Properties.of()
                            .strength(5f, 5f)
                            .requiresCorrectToolForDrops(),
                    1073741824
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
