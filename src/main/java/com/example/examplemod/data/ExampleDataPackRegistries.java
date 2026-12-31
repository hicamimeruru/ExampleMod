package com.example.examplemod.data;

import com.example.examplemod.item.part.PartMaterials;
import com.example.examplemod.registries.ExampleRegistries;
import net.minecraft.core.RegistrySetBuilder;

public final class ExampleDataPackRegistries {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(ExampleRegistries.Keys.PART_MATERIAL, PartMaterials::boostrap);

    private ExampleDataPackRegistries() {
    }
}
