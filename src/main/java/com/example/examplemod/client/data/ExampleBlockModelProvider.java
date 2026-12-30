package com.example.examplemod.client.data;

import com.example.examplemod.block.ExampleBlocks;
import net.minecraft.client.data.models.BlockModelGenerators;

public class ExampleBlockModelProvider {
    private final BlockModelGenerators generators;

    public ExampleBlockModelProvider(BlockModelGenerators generators) {
        this.generators = generators;
    }

    public void bootstrap() {
        this.generators.createTrivialCube(ExampleBlocks.ASSEMBLY_TABLE.get());
    }
}
