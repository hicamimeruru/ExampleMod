package com.example.examplemod.inventory;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.NonNull;

public class AssemblyTableMenu extends AbstractContainerMenu {
    private final Player player;
    private final Container resultSlots = new ResultContainer();

    public AssemblyTableMenu(int containerId, Inventory inventory) {
        super(ExampleMenuTypes.ASSEMBLY_TABLE.get(), containerId);
        this.player = inventory.player;
        // 129, 34 | 114, 38
        this.addSlot(new Slot(this.resultSlots, 0, 114, 38) {

        });
        this.addStandardInventorySlots(inventory, 8, 84);
    }

    @Override
    public @NonNull ItemStack quickMoveStack(@NonNull Player player, int slotIndex) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(@NonNull Player player) {
        return true;
    }
}
