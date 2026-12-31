package com.example.examplemod.item.part;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.registries.ExampleRegistries;
import net.minecraft.ChatFormatting;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;

public final class PartMaterials {
    public static final ResourceKey<PartMaterial> EMPTY = key("empty");
    public static final ResourceKey<PartMaterial> AMETHYST = key("amethyst");

    private PartMaterials() {
    }

    public static void boostrap(BootstrapContext<PartMaterial> context) {
        context.register(EMPTY, new PartMaterial(Component.translatable("part_material.examplemod.empty").withStyle(ChatFormatting.WHITE), "part_palette"));
        context.register(AMETHYST, new PartMaterial(Component.translatable("part_material.examplemod.amethyst").withStyle(ChatFormatting.DARK_PURPLE), "amethyst"));
    }

    private static ResourceKey<PartMaterial> key(String name) {
        return ResourceKey.create(ExampleRegistries.Keys.PART_MATERIAL, ExampleMod.id(name));
    }
}
