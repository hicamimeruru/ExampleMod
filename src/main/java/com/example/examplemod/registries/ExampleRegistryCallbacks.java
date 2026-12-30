package com.example.examplemod.registries;

import com.example.examplemod.item.part.PartMaterial;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.callback.AddCallback;
import net.neoforged.neoforge.registries.callback.ClearCallback;
import org.jspecify.annotations.NonNull;

import java.util.HashMap;
import java.util.Map;

public final class ExampleRegistryCallbacks {
    private static final Map<Item, DataComponentType<Holder<PartMaterial>>> ITEM_TO_COMPONENT_MAP = new HashMap<>();

    private ExampleRegistryCallbacks() {
    }

    public enum DataComponentCallBacks implements AddCallback<DataComponentType<?>>, ClearCallback<DataComponentType<?>> {
        INSTANCE;

        @Override
        public void onAdd(
                @NonNull Registry<DataComponentType<?>> registry,
                int id,
                @NonNull ResourceKey<DataComponentType<?>> key,
                @NonNull DataComponentType<?> value
        ) {

        }

        @Override
        public void onClear(
                @NonNull Registry<DataComponentType<?>> registry,
                boolean full
        ) {

        }
    }
}
