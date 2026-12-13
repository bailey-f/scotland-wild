package net.baileywsf.scotlandwild.item;

import net.baileywsf.scotlandwild.ScotlandWild;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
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

    public static final Item PEAT = register(
            ModItemIds.PEAT,
            Item::new,
            new Item.Properties()
    );
    public static final Item DRIED_PEAT = register(
            ModItemIds.DRIED_PEAT,
            Item::new,
            new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_DRIED_KELP_BLOCK)
    );


    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings){
        // Create item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    };

    public static void registerModItems() {
        ScotlandWild.LOGGER.info("Registering mod items for " + ScotlandWild.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(PEAT);
        });
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(DRIED_PEAT);
        });
    }
}
