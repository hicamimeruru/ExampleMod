package com.example.examplemod.registries;

import com.example.examplemod.components.ExampleDataComponentTypes;
import com.example.examplemod.event.ExampleEventHooks;
import com.example.examplemod.item.part.PartMaterial;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ExtraCodecs;
import net.neoforged.neoforge.registries.callback.AddCallback;
import net.neoforged.neoforge.registries.callback.ClearCallback;
import org.jspecify.annotations.NonNull;

import java.util.HashSet;
import java.util.Set;

public final class ExampleRegistryCallbacks {

    private ExampleRegistryCallbacks() {
    }

    /**
     * Registry<DataComponentType<Holder<PartMaterial>>> registry -> CODEC
     */

    public enum DataComponentTypeCallBacks implements AddCallback<DataComponentType<?>>, ClearCallback<DataComponentType<?>> {
        INSTANCE;
        // 以备扩展之需
        private static final Set<ResourceKey<DataComponentType<?>>> EXCLUDES = new HashSet<>();
        private static final BiMap<Identifier, DataComponentType<Holder<PartMaterial>>> PART_COMPONENTS = HashBiMap.create();
        public static final Codec<DataComponentType<Holder<PartMaterial>>> CODEC = Codec.lazyInitialized(() -> {
            BiMap<DataComponentType<Holder<PartMaterial>>, Identifier> valueToId = PART_COMPONENTS.inverse();
            return ExtraCodecs.idResolverCodec(Identifier.CODEC, PART_COMPONENTS::get, valueToId::get);
        });
        public static final StreamCodec<ByteBuf, DataComponentType<Holder<PartMaterial>>> STREAM_CODEC = ByteBufCodecs.fromCodec(CODEC);
        private static boolean initialized = false;

        @Override
        public void onAdd(
                @NonNull Registry<DataComponentType<?>> registry,
                int id,
                @NonNull ResourceKey<DataComponentType<?>> key,
                @NonNull DataComponentType<?> value
        ) {
            if (!initialized) {
                EXCLUDES.add(ExampleDataComponentTypes.Keys.PROVIDERS_PART_MATERIAL);
                EXCLUDES.addAll(ExampleEventHooks.fireRegisterExcludedDataComponentType());
                initialized = true;
            }

            if (!EXCLUDES.contains(key) && value.codec() == PartMaterial.REFERENCE_CODEC && value.streamCodec() == PartMaterial.STREAM_CODEC) {
                //noinspection unchecked
                DataComponentType<Holder<PartMaterial>> component = (DataComponentType<Holder<PartMaterial>>) value;
                PART_COMPONENTS.put(key.identifier(), component);
            }
        }

        @Override
        public void onClear(
                @NonNull Registry<DataComponentType<?>> registry,
                boolean full
        ) {
            if (full) {
                EXCLUDES.clear();
                PART_COMPONENTS.clear();
                initialized = false;
            }
        }
    }
}
