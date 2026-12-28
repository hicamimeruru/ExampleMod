package com.example.examplemod.client.data;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.client.renderer.item.MultipartItemModel;
import com.example.examplemod.client.renderer.item.PartItemModel;
import com.example.examplemod.item.ExampleItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;

public class ExampleItemModelProvider extends ModelProvider {
    public ExampleItemModelProvider(PackOutput output) {
        super(output, ExampleMod.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        ItemModelOutput output = itemModels.itemModelOutput;
        this.generatePartItemModel(output, ExampleItems.PICKAXE_HEAD.get());
        this.generatePartItemModel(output, ExampleItems.HANDLE.get());
    }

    public void generatePartItemModel(ItemModelOutput output, Item item) {
        output.accept(item, PartItemModel.Unbaked.INSTANCE);
    }

    public void generateMultiPartItemModel(ItemModelOutput output, Item item) {
        output.accept(item, MultipartItemModel.Unbaked.INSTANCE);
    }
}
