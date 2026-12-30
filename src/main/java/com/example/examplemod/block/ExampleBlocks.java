package com.example.examplemod.block;

import com.example.examplemod.ExampleMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;

public final class ExampleBlocks {
    private static final DeferredRegister<Block> DEFERRED_REGISTER = DeferredRegister.create(Registries.BLOCK, ExampleMod.MOD_ID);
    public static final Supplier<Block> ASSEMBLY_TABLE = register("assembly_table", AssemblyTableBlock::new);

    private ExampleBlocks() {
    }

    public static void register(IEventBus bus) {
        DEFERRED_REGISTER.register(bus);
    }

    private static Supplier<Block> register(String name, Function<BlockBehaviour.Properties, Block> function) {
        return DEFERRED_REGISTER.register(name, id -> function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, id))));
    }
}
