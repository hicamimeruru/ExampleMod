package com.example.examplemod.client.data;

import com.example.examplemod.ExampleMod;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;
import org.jspecify.annotations.NonNull;

public class ExampleModelProvider extends ModelProvider {
    public ExampleModelProvider(PackOutput output) {
        super(output, ExampleMod.MOD_ID);
    }

    @Override
    protected void registerModels(@NonNull BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        new ExampleItemModelProvider(itemModels).bootstrap();
        new ExampleBlockModelProvider(blockModels).bootstrap();
    }

}
