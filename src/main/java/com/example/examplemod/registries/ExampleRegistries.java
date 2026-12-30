package com.example.examplemod.registries;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.item.part.PartMaterial;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.ResourceKey;

public final class ExampleRegistries {
    public static final ResourceKey<Registry<DataComponentType<Holder<PartMaterial>>>> PART_TYPE_COMPONENT_TYPE = key("part_type_component_type");
    public static final ResourceKey<Registry<PartMaterial>> PART_MATERIAL = key("part_material");

    private ExampleRegistries() {
    }

    private static <T> ResourceKey<Registry<T>> key(String name) {
        return ResourceKey.createRegistryKey(ExampleMod.id(name));
    }
}
