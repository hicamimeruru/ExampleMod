package com.example.examplemod.item.crafting;

import com.example.examplemod.components.ExampleDataComponentTypes;
import com.example.examplemod.item.part.PartMaterial;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryCodecs;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public record AssemblyRecipe(
        HolderSet<Item> input,
        Holder<Item> result,
        PlacementInfo info
) implements Recipe<AssemblyInput> {
    public static final MapCodec<AssemblyRecipe> MAP_CODEC = RecordCodecBuilder.<AssemblyRecipe>mapCodec(instance -> instance.group(
            RegistryCodecs.homogeneousList(Registries.ITEM).fieldOf("input").forGetter(AssemblyRecipe::input),
            Item.CODEC.fieldOf("result").forGetter(AssemblyRecipe::result)
    ).apply(instance, AssemblyRecipe::new)).validate(recipe -> {
        List<Holder<Item>> items = new ArrayList<>();
        for (Holder<Item> item : recipe.input) {
            if (!item.value().components().has(ExampleDataComponentTypes.PROVIDERS_PART_MATERIAL) || !item.value().components().has(ExampleDataComponentTypes.PROVIDERS_PART_TYPE)) {
                items.add(item);
            }
        }

        return items.isEmpty() ? DataResult.success(recipe) : DataResult.error(() -> "These input items do not have a providers_part_material or provider_part_type data component: " + items.stream().map(Holder::getRegisteredName).toList());
    });
    public static final StreamCodec<RegistryFriendlyByteBuf, AssemblyRecipe> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.holderSet(Registries.ITEM), AssemblyRecipe::input,
            ByteBufCodecs.holderRegistry(Registries.ITEM), AssemblyRecipe::result,
            AssemblyRecipe::new
    );

    public AssemblyRecipe(HolderSet<Item> input, Holder<Item> result) {
        this(input, result, input.size() == 0 ? PlacementInfo.NOT_PLACEABLE : PlacementInfo.create(Ingredient.of(input)));
    }

    @Override
    public boolean matches(AssemblyInput input, @NonNull Level level) {
        if (this.input.size() != input.size() || this.input.size() == 0 || input.isEmpty()) {
            return false;
        }

        for (ItemStack item : input.items()) {
            if (!this.input.contains(item.typeHolder())) {
                return false;
            }
        }

        return true;
    }

    @Override
    public @NonNull ItemStack assemble(@NonNull AssemblyInput input) {
        ItemStack resultItem = new ItemStack(this.result);
        for (ItemStack inputItem : input.items()) {
            DataComponentType<Holder<PartMaterial>> part = Objects.requireNonNull(inputItem.get(ExampleDataComponentTypes.PROVIDERS_PART_TYPE));
            Holder<PartMaterial> material = Objects.requireNonNull(inputItem.get(ExampleDataComponentTypes.PROVIDERS_PART_MATERIAL));
            resultItem.set(part, material);
        }

        return resultItem;
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public @NonNull String group() {
        return "";
    }

    @Override
    public @NonNull RecipeSerializer<? extends Recipe<AssemblyInput>> getSerializer() {
        return null;
    }

    @Override
    public @NonNull PlacementInfo placementInfo() {
        return this.info;
    }

    @Override
    public @NonNull RecipeType<? extends Recipe<AssemblyInput>> getType() {
        return ExampleRecipeTypes.ASSEMBLING.get();
    }

    @Override
    public @NonNull RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }
}
