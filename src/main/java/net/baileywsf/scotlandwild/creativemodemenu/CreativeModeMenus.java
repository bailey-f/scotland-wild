package net.baileywsf.scotlandwild.creativemodemenu;

import net.baileywsf.scotlandwild.ScotlandWild;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class CreativeModeMenus {
    public static void addItem(Item item, ResourceKey<CreativeModeTab> category) {
        ScotlandWild.LOGGER.info("Registering mod item " + item.toString() + " to CreativeModeTab " + ScotlandWild.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(category).register(output -> {
            output.accept(item);
        });
    }
    public static void addBlock(Block block, ResourceKey<CreativeModeTab> category) {
        ScotlandWild.LOGGER.info("Registering mod block " + block.toString() + " to CreativeModeTab " + ScotlandWild.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(category).register(output -> {
            output.accept(block.asItem());
        });
    }
}
