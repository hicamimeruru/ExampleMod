package com.example.examplemod.item;

import com.example.examplemod.block.ExampleBlocks;
import net.minecraft.world.item.BlockItem;

public class AssemblyTableBlockItem extends BlockItem {
    public AssemblyTableBlockItem(Properties properties) {
        super(ExampleBlocks.ASSEMBLY_TABLE.get(), properties);
    }

}
