package com.example.examplemod.item;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.components.ExampleDataComponents;
import com.example.examplemod.item.part.PartMaterials;
import com.example.examplemod.item.part.PartTypeComponentTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

public final class ExampleItems {
    private static final DeferredRegister<Item> DEFERRED_REGISTER = DeferredRegister.create(Registries.ITEM, ExampleMod.MOD_ID);
    public static final Supplier<Item> ASSEMBLY_TABLE = register("assembly_table", AssemblyTableBlockItem::new);
    public static final Supplier<Item> PICKAXE_HEAD = register("pickaxe_head", properties -> {
        properties.component(ExampleDataComponents.PROVIDERS_PART_TYPE.get(), PartTypeComponentTypes.PICKAXE_HEAD.get());
        properties.delayedHolderComponent(ExampleDataComponents.PROVIDERS_PART_MATERIAL.get(), PartMaterials.EMPTY);
        return new Item(properties);
    });
    public static final Supplier<Item> HANDLE = register("handle", properties -> {
        properties.component(ExampleDataComponents.PROVIDERS_PART_TYPE.get(), PartTypeComponentTypes.HANDLE.get());
        properties.delayedHolderComponent(ExampleDataComponents.PROVIDERS_PART_MATERIAL.get(), PartMaterials.EMPTY);
        return new Item(properties);
    });
    public static final Supplier<Item> PICKAXE = register("pickaxe", properties -> {
        properties.delayedHolderComponent(ExampleDataComponents.PICKAXE_HEAD.get(), PartMaterials.EMPTY);
        properties.delayedHolderComponent(ExampleDataComponents.HANDLE.get(), PartMaterials.EMPTY);
        return new Item(properties);
    });

    private ExampleItems() {
    }

    public static void register(IEventBus bus) {
        DEFERRED_REGISTER.register(bus);
    }

    private static Supplier<Item> register(String name, Function<Item.Properties, Item> function) {
        return DEFERRED_REGISTER.register(name, id -> function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))));
    }

}
