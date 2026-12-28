package com.example.examplemod.components;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.item.part.ItemParts;
import com.example.examplemod.item.part.PartInstance;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ExampleDataComponents {
    private static final DeferredRegister<DataComponentType<?>> DEFERRED_REGISTER = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, ExampleMod.MOD_ID);
    public static final Supplier<DataComponentType<ItemParts>> PARTS = register(
            "parts",
            DataComponentType.<ItemParts>builder()
                    .persistent(ItemParts.CODEC)
                    .networkSynchronized(ItemParts.STREAM_CODEC)
    );
    public static final Supplier<DataComponentType<PartInstance>> PART = register(
            "part",
            DataComponentType.<PartInstance>builder()
                    .persistent(PartInstance.CODEC)
                    .networkSynchronized(PartInstance.STREAM_CODEC)
    );

    private ExampleDataComponents() {
    }

    public static void register(IEventBus bus) {
        DEFERRED_REGISTER.register(bus);
    }

    private static <T> Supplier<DataComponentType<T>> register(String name, DataComponentType.Builder<T> builder) {
        return DEFERRED_REGISTER.register(name, builder::build);
    }


}
