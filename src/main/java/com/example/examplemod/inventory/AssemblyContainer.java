package com.example.examplemod.inventory;

import com.example.examplemod.components.ExampleDataComponentTypes;
import com.example.examplemod.item.crafting.AssemblyInput;
import com.google.common.collect.ImmutableList;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;

public interface AssemblyContainer extends Container {
    /**
     * 现在需要Item -> DataComponentType
     * 目前有...不对？需要区别Item，不同的Item表示不同部件的语义
     *
     * @see ExampleDataComponentTypes#PROVIDERS_PART_MATERIAL
     * 具有此组件的Item被视为部件
     * <p>
     * 需要建立Item -> DataComponentType的映射，不对...
     *
     */
    default AssemblyInput asAssemblyInput() {
        ImmutableList.Builder<ItemStack> builder = ImmutableList.builder();
        this.forEach(builder::add);
        return new AssemblyInput(builder.build());
    }
}
