package com.example.examplemod.item.crafting;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 *
 * @param items
 */
public record AssemblyInput(
        List<ItemStack> items
) implements RecipeInput {

    @Override
    public @NotNull ItemStack getItem(int index) {
        ItemStack item = this.items.get(index);
        return item != null ? item : ItemStack.EMPTY;
    }

    @Override
    public int size() {
        return this.items.size();
    }

    @Override
    public boolean isEmpty() {
        return this.items.isEmpty();
    }

}
