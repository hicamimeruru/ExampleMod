package com.example.examplemod.item.part;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.registries.ExampleRegistries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;

public final class PartTypes {
    public static final ResourceKey<PartType> PICKAXE_HEAD = key("pickaxe_head");
    public static final ResourceKey<PartType> HANDLE = key("handle");

    private PartTypes() {
    }

    public static void boostrap(BootstrapContext<PartType> context) {
        context.register(PICKAXE_HEAD, new PartType(Component.literal("镐头"), PICKAXE_HEAD.identifier()));
        context.register(HANDLE, new PartType(Component.literal("手柄"), HANDLE.identifier()));
    }

    private static ResourceKey<PartType> key(String name) {
        return ResourceKey.create(ExampleRegistries.PART_TYPE, ExampleMod.id(name));
    }
}
