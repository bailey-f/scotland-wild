package net.baileywsf.scotlandwild.item;

import net.baileywsf.scotlandwild.ScotlandWild;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {
    public static final Item PEAT = registerItem("peat", Item::new);
    public static final Item DRIED_PEAT = registerItem("dried_peat", properties ->
            new Item(properties.stacksTo(16)));

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(ScotlandWild.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ScotlandWild.MOD_ID, name)))));
    }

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
