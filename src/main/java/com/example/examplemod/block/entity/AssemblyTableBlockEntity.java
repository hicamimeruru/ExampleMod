package com.example.examplemod.block.entity;

import com.example.examplemod.inventory.AssemblyTableMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;

public class AssemblyTableBlockEntity extends BaseContainerBlockEntity {
    private static final Component DEFAULT_NAME = Component.translatable("container.examplemod.assembly_table");
    private NonNullList<ItemStack> items = NonNullList.of(ItemStack.EMPTY);

    public AssemblyTableBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ExampleBlockEntityTypes.ASSEMBLY_TABLE.get(), worldPosition, blockState);
    }

    @Override
    protected @NonNull Component getDefaultName() {
        return DEFAULT_NAME;
    }

    @Override
    protected @NonNull NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    protected void setItems(@NonNull NonNullList<ItemStack> items) {
        this.items = items;
    }

    @Override
    protected @NonNull AbstractContainerMenu createMenu(int containerId, @NonNull Inventory inventory) {
        return new AssemblyTableMenu(containerId, inventory);
    }

    @Override
    public int getContainerSize() {
        return this.items.size();
    }
}
