package com.example.examplemod.registries;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.item.part.PartMaterial;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;

public final class ExampleRegistries {
    private ExampleRegistries() {
    }

    public static final class Keys {
        public static final ResourceKey<Registry<PartMaterial>> PART_MATERIAL = key("part_material");

        private Keys() {
        }

        private static <T> ResourceKey<Registry<T>> key(String name) {
            return ResourceKey.createRegistryKey(ExampleMod.id(name));
        }
    }
}
