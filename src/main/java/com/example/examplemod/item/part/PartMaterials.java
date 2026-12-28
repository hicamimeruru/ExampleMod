package com.example.examplemod.item.part;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.registries.ExampleRegistries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;

public final class PartMaterials {
    public static final ResourceKey<PartMaterial> AMETHYST = key("amethyst");

    private PartMaterials() {
    }

    public static void boostrap(BootstrapContext<PartMaterial> context) {
        context.register(AMETHYST, new PartMaterial("amethyst"));
    }

    private static ResourceKey<PartMaterial> key(String name) {
        return ResourceKey.create(ExampleRegistries.PART_MATERIAL, ExampleMod.id(name));
    }
}
