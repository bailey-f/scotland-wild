package net.baileywsf.scotlandwild.item;

import net.baileywsf.scotlandwild.ScotlandWild;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {
    // List of scotland-wild item IDs.
    // These should correlate with ModItems

    public static final ResourceKey<Item> PEAT = ModItemIds.create("peat");
    public static final ResourceKey<Item> DRIED_PEAT = ModItemIds.create("dried_peat");

    public static ResourceKey<Item> create(String name) {
        // Create the item key.
        return ResourceKey.create(Registries.ITEM, ScotlandWild.id(name));
    }
}
