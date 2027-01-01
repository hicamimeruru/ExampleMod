package com.example.examplemod.event;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.common.NeoForge;

import java.util.HashSet;
import java.util.Set;

public final class ExampleEventHooks {
    private ExampleEventHooks() {
    }

    public static Set<ResourceKey<DataComponentType<?>>> fireRegisterExcludedDataComponentType() {
        Set<ResourceKey<DataComponentType<?>>> set = new HashSet<>();
        RegisterExcludedDataComponentTypeEvent event = new RegisterExcludedDataComponentTypeEvent(set);
        NeoForge.EVENT_BUS.post(event);
        return set;
    }
}
