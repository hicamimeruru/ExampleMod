package com.example.examplemod.item.crafting;

import com.example.examplemod.ExampleMod;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ExampleRecipeSerializers {
    private static final DeferredRegister<RecipeSerializer<?>> DEFERRED_REGISTER = DeferredRegister.create(Registries.RECIPE_SERIALIZER, ExampleMod.MOD_ID);
    public static final Supplier<RecipeSerializer<AssemblyRecipe>> PICKAXE_ASSEMBLY = register(
            "assembly",
            AssemblyRecipe.MAP_CODEC,
            AssemblyRecipe.STREAM_CODEC
    );

    private ExampleRecipeSerializers() {
    }

    public static void register(IEventBus bus) {
        DEFERRED_REGISTER.register(bus);
    }

    private static <T extends Recipe<?>> Supplier<RecipeSerializer<T>> register(String name, MapCodec<T> mapCodec, StreamCodec<RegistryFriendlyByteBuf, T> streamCodec) {
        return DEFERRED_REGISTER.register(name, () -> new RecipeSerializer<>(mapCodec, streamCodec));
    }
}
