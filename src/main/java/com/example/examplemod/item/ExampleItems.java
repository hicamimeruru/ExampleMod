package com.example.examplemod.item;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.components.ExampleDataComponents;
import com.example.examplemod.item.part.*;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

public final class ExampleItems {
    private static final DeferredRegister<Item> DEFERRED_REGISTER = DeferredRegister.create(Registries.ITEM, ExampleMod.MOD_ID);
    public static final Supplier<Item> HANDLE = register("handle", properties -> {
        properties.delayedComponent(ExampleDataComponents.PART.get(), lookup -> {
            Holder.Reference<PartType> type = lookup.getOrThrow(PartTypes.HANDLE);
            Holder.Reference<PartMaterial> material = lookup.getOrThrow(PartMaterials.AMETHYST);
            return new PartInstance(type, material);
        });
        return new Item(properties);
    });
    public static final Supplier<Item> PICKAXE_HEAD = register("pickaxe_head", properties -> {
        properties.delayedComponent(ExampleDataComponents.PART.get(), lookup -> {
            Holder.Reference<PartType> type = lookup.getOrThrow(PartTypes.PICKAXE_HEAD);
            Holder.Reference<PartMaterial> material = lookup.getOrThrow(PartMaterials.AMETHYST);
            return new PartInstance(type, material);
        });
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
