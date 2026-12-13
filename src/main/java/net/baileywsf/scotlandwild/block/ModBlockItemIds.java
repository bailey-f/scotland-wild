package net.baileywsf.scotlandwild.block;

import net.baileywsf.scotlandwild.ScotlandWild;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

public class ModBlockItemIds {

    // List of blocks to create.
    public static final BlockItemId PEATLAND = create("peatland");

    private static BlockItemId create(String name) {
        Identifier id = ScotlandWild.id(name);
        return BlockItemId.create(id, id);
    }
}