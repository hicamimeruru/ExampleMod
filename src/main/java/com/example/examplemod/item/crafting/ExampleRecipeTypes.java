package com.example.examplemod.item.crafting;

import com.example.examplemod.ExampleMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ExampleRecipeTypes {
    private static final DeferredRegister<RecipeType<?>> DEFERRED_REGISTER = DeferredRegister.create(Registries.RECIPE_TYPE, ExampleMod.MOD_ID);
    public static final Supplier<RecipeType<AssemblyRecipe>> ASSEMBLING = register("assembling");

    private ExampleRecipeTypes() {
    }

    public static void register(IEventBus bus) {
        DEFERRED_REGISTER.register(bus);
    }

    private static <T extends Recipe<?>> Supplier<RecipeType<T>> register(String name) {
        return DEFERRED_REGISTER.register(name, () -> new RecipeType<>() {
        });
    }


}
