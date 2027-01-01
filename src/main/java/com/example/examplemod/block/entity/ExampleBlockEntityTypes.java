package com.example.examplemod.block.entity;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.block.ExampleBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Arrays;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public final class ExampleBlockEntityTypes {
    private static final DeferredRegister<BlockEntityType<?>> DEFERRED_REGISTER = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ExampleMod.MOD_ID);
    public static final Supplier<BlockEntityType<AssemblyTableBlockEntity>> ASSEMBLY_TABLE = register("assembly_table", AssemblyTableBlockEntity::new, ExampleBlocks.ASSEMBLY_TABLE);

    private ExampleBlockEntityTypes() {
    }

    public static void register(IEventBus bus) {
        DEFERRED_REGISTER.register(bus);
    }

    @SafeVarargs
    private static <T extends BlockEntity> Supplier<BlockEntityType<T>> register(String name, BlockEntityType.BlockEntitySupplier<? extends T> factory, Supplier<Block>... blocks) {
        return DEFERRED_REGISTER.register(name, () -> new BlockEntityType<>(factory, Arrays.stream(blocks).map(Supplier::get).collect(Collectors.toSet())));
    }
}
