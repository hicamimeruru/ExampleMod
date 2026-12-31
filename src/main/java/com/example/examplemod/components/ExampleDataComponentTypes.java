package com.example.examplemod.components;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.item.part.PartMaterial;
import com.example.examplemod.registries.ExampleRegistryCallbacks;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ExampleDataComponentTypes {
    private static final DeferredRegister<DataComponentType<?>> DEFERRED_REGISTER = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, ExampleMod.MOD_ID);
    public static final Supplier<DataComponentType<Holder<PartMaterial>>> PROVIDERS_PART_MATERIAL = register(
            "provides_part_material",
            DataComponentType.<Holder<PartMaterial>>builder()
                    .persistent(PartMaterial.REFERENCE_CODEC)
                    .networkSynchronized(PartMaterial.STREAM_CODEC)
    );
    // WARN: 触发循环依赖 已解决√
    public static final Supplier<DataComponentType<DataComponentType<Holder<PartMaterial>>>> PROVIDERS_PART_TYPE = register(
            "provides_part_type",
            DataComponentType.<DataComponentType<Holder<PartMaterial>>>builder()
                    .persistent(ExampleRegistryCallbacks.DataComponentTypeCallBacks.CODEC)
                    .networkSynchronized(ExampleRegistryCallbacks.DataComponentTypeCallBacks.STREAM_CODEC)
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

    private ExampleDataComponentTypes() {
    }

    public static void register(IEventBus bus) {
        DEFERRED_REGISTER.register(bus);
    }

    private static <T> Supplier<DataComponentType<T>> register(String name, DataComponentType.Builder<T> builder) {
        return DEFERRED_REGISTER.register(name, builder::build);
    }

    public static final class Keys {
        public static final ResourceKey<DataComponentType<?>> PROVIDERS_PART_MATERIAL = key("provides_part_material");

        private Keys() {
        }

        private static ResourceKey<DataComponentType<?>> key(String name) {
            return ResourceKey.create(Registries.DATA_COMPONENT_TYPE, ExampleMod.id(name));
        }
    }
}
