package com.example.examplemod.registries;

import com.example.examplemod.item.part.PartMaterial;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.neoforged.neoforge.registries.RegistryBuilder;

public final class ExampleBuiltInRegistries {
    public static final Registry<DataComponentType<Holder<PartMaterial>>> PART_TYPE_COMPONENT_TYPE = new RegistryBuilder<>(ExampleRegistries.PART_TYPE_COMPONENT_TYPE).create();

    private ExampleBuiltInRegistries() {
    }
}
