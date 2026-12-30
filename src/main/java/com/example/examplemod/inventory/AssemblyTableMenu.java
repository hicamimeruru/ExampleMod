package com.example.examplemod.inventory;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

public class AssemblyTableMenu extends AbstractContainerMenu {
    private final Player player;

    public AssemblyTableMenu(int containerId, Inventory inventory) {
        super(ExampleMenuTypes.ASSEMBLY_TABLE.get(), containerId);
        this.player = inventory.player;
    }

    @Override
    public @NonNull ItemStack quickMoveStack(@NonNull Player player, int slotIndex) {
        return null;
    }

    @Override
    public boolean stillValid(@NonNull Player player) {
        return false;
    }
}
