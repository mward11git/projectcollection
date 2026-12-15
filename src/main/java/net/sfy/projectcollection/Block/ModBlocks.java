package net.sfy.projectcollection.block;

import moze_intel.projecte.gameObjs.EnumMatterType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.sfy.projectcollection.Item.ModItems;
import net.sfy.projectcollection.ProjectCollection;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(ProjectCollection.MODID);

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
