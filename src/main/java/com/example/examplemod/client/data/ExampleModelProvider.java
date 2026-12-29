package com.example.examplemod.client.data;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.client.renderer.item.PartAssetSource;
import com.example.examplemod.client.renderer.item.PartItemModel;
import com.example.examplemod.client.renderer.item.PickaxeItemModel;
import com.example.examplemod.item.ExampleItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import org.jspecify.annotations.NonNull;

import java.util.function.Supplier;

public class ExampleModelProvider extends ModelProvider {
    public ExampleModelProvider(PackOutput output) {
        super(output, ExampleMod.MOD_ID);
    }

    @Override
    protected void registerModels(@NonNull BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        ItemModelOutput output = itemModels.itemModelOutput;
        this.generateItemModel(
                output,
                ExampleItems.PICKAXE_HEAD,
                PartItemModel.flatItem(
                        PartAssetSource.direct(ExampleMod.id("pickaxe_head"))
                )
        );
        this.generateItemModel(
                output,
                ExampleItems.HANDLE,
                PartItemModel.flatHandheldItem(
                        PartAssetSource.direct(ExampleMod.id("handle"))
                )
        );
        this.generateItemModel(
                output,
                ExampleItems.PICKAXE,
                PickaxeItemModel.of(
                        PartAssetSource.direct(ExampleMod.id("pickaxe_head")),
                        PartAssetSource.direct(ExampleMod.id("handle"))
                )
        );
    }

    public void generateItemModel(ItemModelOutput output, Supplier<Item> item, ItemModel.Unbaked itemModel) {
        output.accept(item.get(), itemModel);
    }
}
