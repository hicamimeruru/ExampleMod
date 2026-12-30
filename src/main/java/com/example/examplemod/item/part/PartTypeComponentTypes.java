package com.example.examplemod.item.part;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.components.ExampleDataComponents;
import com.example.examplemod.registries.ExampleBuiltInRegistries;
import com.example.examplemod.registries.ExampleRegistries;
import com.mojang.serialization.Codec;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class PartTypeComponentTypes {
    public static final Codec<DataComponentType<Holder<PartMaterial>>> CODEC = Codec.lazyInitialized(ExampleBuiltInRegistries.PART_TYPE_COMPONENT_TYPE::byNameCodec);
    public static final StreamCodec<RegistryFriendlyByteBuf, DataComponentType<Holder<PartMaterial>>> STREAM_CODEC = ByteBufCodecs.registry(ExampleRegistries.PART_TYPE_COMPONENT_TYPE);
    private static final DeferredRegister<DataComponentType<Holder<PartMaterial>>> DEFERRED_REGISTER = DeferredRegister.create(ExampleRegistries.PART_TYPE_COMPONENT_TYPE, ExampleMod.MOD_ID);
    public static final Supplier<DataComponentType<Holder<PartMaterial>>> PICKAXE_HEAD = register("pickaxe_head", ExampleDataComponents.PICKAXE_HEAD);
    public static final Supplier<DataComponentType<Holder<PartMaterial>>> HANDLE = register("handle", ExampleDataComponents.HANDLE);

    private PartTypeComponentTypes() {
    }

    public static void register(IEventBus bus) {
        DEFERRED_REGISTER.register(bus);
    }

    private static Supplier<DataComponentType<Holder<PartMaterial>>> register(String name, Supplier<DataComponentType<Holder<PartMaterial>>> component) {
        return DEFERRED_REGISTER.register(name, component);
    }
}
