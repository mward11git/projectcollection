package net.sfy.projectcollection.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.sfy.projectcollection.ProjectCollection;

import java.util.List;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ProjectCollection.MODID);

    public static final DeferredItem<Item> ORANGE_MATTER = ITEMS.register("orange_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> YELLOW_MATTER = ITEMS.register("yellow_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LIME_MATTER = ITEMS.register("lime_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GREEN_MATTER = ITEMS.register("green_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CYAN_MATTER = ITEMS.register("cyan_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> LIGHT_BLUE_MATTER = ITEMS.register("light_blue_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> BLUE_MATTER = ITEMS.register("blue_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PURPLE_MATTER = ITEMS.register("purple_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> MAGENTA_MATTER = ITEMS.register("magenta_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PINK_MATTER = ITEMS.register("pink_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> WHITE_MATTER = ITEMS.register("white_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GRAY_MATTER = ITEMS.register("gray_matter",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CELESTIAL_MATTER = ITEMS.register("celestial_matter",
            () -> new Item(new Item.Properties()));

    public static final List<DeferredItem<Item>> MATTER_ITEMS = List.of(
            ORANGE_MATTER,
            YELLOW_MATTER,
            LIME_MATTER,
            GREEN_MATTER,
            CYAN_MATTER,
            LIGHT_BLUE_MATTER,
            BLUE_MATTER,
            PURPLE_MATTER,
            MAGENTA_MATTER,
            PINK_MATTER,
            WHITE_MATTER,
            GRAY_MATTER,
            CELESTIAL_MATTER
    );

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
