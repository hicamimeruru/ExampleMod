package com.example.examplemod.components;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.item.part.PartTypeComponentTypes;
import com.example.examplemod.item.part.PartMaterial;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ExampleDataComponents {
    private static final DeferredRegister<DataComponentType<?>> DEFERRED_REGISTER = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, ExampleMod.MOD_ID);
    public static final Supplier<DataComponentType<Holder<PartMaterial>>> PROVIDERS_PART_MATERIAL = register(
            "provides_part_material",
            DataComponentType.<Holder<PartMaterial>>builder()
                    .persistent(PartMaterial.REFERENCE_CODEC)
                    .networkSynchronized(PartMaterial.STREAM_CODEC)
    );
    public static final Supplier<DataComponentType<DataComponentType<Holder<PartMaterial>>>> PROVIDERS_PART_TYPE = register(
            "provides_part_type",
            DataComponentType.<DataComponentType<Holder<PartMaterial>>>builder()
                    .persistent(PartTypeComponentTypes.CODEC)
                    .networkSynchronized(PartTypeComponentTypes.STREAM_CODEC)
    );
    public static final Supplier<DataComponentType<Holder<PartMaterial>>> PICKAXE_HEAD = register(
            "pickaxe_head",
            DataComponentType.<Holder<PartMaterial>>builder()
                    .persistent(PartMaterial.REFERENCE_CODEC)
                    .networkSynchronized(PartMaterial.STREAM_CODEC)
    );
    public static final Supplier<DataComponentType<Holder<PartMaterial>>> HANDLE = register(
            "handle",
            DataComponentType.<Holder<PartMaterial>>builder()
                    .persistent(PartMaterial.REFERENCE_CODEC)
                    .networkSynchronized(PartMaterial.STREAM_CODEC)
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
