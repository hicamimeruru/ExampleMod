package com.example.examplemod.client.data;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.client.renderer.item.AssembledItemModel;
import com.example.examplemod.client.renderer.item.PartAssetProvider;
import com.example.examplemod.client.renderer.item.PartItemModel;
import com.example.examplemod.components.ExampleDataComponentTypes;
import com.example.examplemod.item.ExampleItems;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ItemModelOutput;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.world.item.Item;

import java.util.Map;
import java.util.function.Supplier;

public class ExampleItemModelProvider {
    private final ItemModelGenerators generetors;
    private final ItemModelOutput output;

    public ExampleItemModelProvider(ItemModelGenerators generators) {
        this.generetors = generators;
        this.output = generators.itemModelOutput;
    }

    public void bootstrap() {
        this.generateItemModel(
                ExampleItems.PICKAXE_HEAD,
                PartItemModel.flatItem(
                        PartAssetProvider.direct(ExampleMod.id("pickaxe_head"))
                )
        );
        this.generateItemModel(
                ExampleItems.HANDLE,
                PartItemModel.flatHandheldItem(
                        PartAssetProvider.direct(ExampleMod.id("handle"))
                )
        );
        this.generateItemModel(
                ExampleItems.PICKAXE,
                AssembledItemModel.flatHandheldItem(
                        Map.of(
                                ExampleDataComponentTypes.PICKAXE_HEAD.get(),
                                PartAssetProvider.direct(ExampleMod.id("pickaxe_head")),
                                ExampleDataComponentTypes.HANDLE.get(),
                                PartAssetProvider.direct(ExampleMod.id("handle"))
                        )
                )
        );
    }

    public void generateItemModel(Supplier<Item> item, ItemModel.Unbaked itemModel) {
        this.output.accept(item.get(), itemModel);
    }
}
