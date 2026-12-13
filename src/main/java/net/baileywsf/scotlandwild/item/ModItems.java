package net.baileywsf.scotlandwild.item;

import net.baileywsf.scotlandwild.creativemodemenu.CreativeModeMenus;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import java.util.function.Function;

public class ModItems {
    // List of scotland-wild items.
    // These should correlate with ModItemIds

    public static final Item PEAT = create(
            ModItemIds.PEAT,
            Item::new,
            new Item.Properties()
    );
    public static final Item DRIED_PEAT = create(
            ModItemIds.DRIED_PEAT,
            Item::new,
            new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_DRIED_KELP_BLOCK)
    );

    public static void initialise() {
        // Add items to respective creative mod menu tabs.
        CreativeModeMenus.addItem(PEAT, CreativeModeTabs.INGREDIENTS);
        CreativeModeMenus.addItem(DRIED_PEAT, CreativeModeTabs.INGREDIENTS);
    }

    public static Item create(
            ResourceKey<Item> itemKey,
            Function<Item.Properties, Item> itemFactory,
            Item.Properties settings
    ){
        // Create item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    };

    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }
}
