package com.example.examplemod.event;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.Event;

import java.util.Set;

public class RegisterExcludedDataComponentTypeEvent extends Event {
    private final Set<ResourceKey<DataComponentType<?>>> keys;

    public RegisterExcludedDataComponentTypeEvent(Set<ResourceKey<DataComponentType<?>>> keys) {
        this.keys = keys;
    }

    public void register(ResourceKey<DataComponentType<?>> key) {
        this.keys.add(key);
    }

}
