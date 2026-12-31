package com.example.examplemod.registries;

import com.example.examplemod.components.ExampleDataComponentTypes;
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

import java.util.Set;

public final class ExampleRegistryCallbacks {

    private ExampleRegistryCallbacks() {
    }

    public enum DataComponentTypeCallBacks implements AddCallback<DataComponentType<?>>, ClearCallback<DataComponentType<?>> {
        INSTANCE;
        // 以备扩展之需
        private static final Set<ResourceKey<DataComponentType<?>>> EXCLUDES = Set.of(ExampleDataComponentTypes.Keys.PROVIDERS_PART_MATERIAL);
        private static final BiMap<Identifier, DataComponentType<Holder<PartMaterial>>> COMPONENTS = HashBiMap.create();
        public static final Codec<DataComponentType<Holder<PartMaterial>>> CODEC = Codec.lazyInitialized(() -> {
            BiMap<DataComponentType<Holder<PartMaterial>>, Identifier> valueToId = COMPONENTS.inverse();
            return ExtraCodecs.idResolverCodec(Identifier.CODEC, COMPONENTS::get, valueToId::get);
        });
        public static final StreamCodec<ByteBuf, DataComponentType<Holder<PartMaterial>>> STREAM_CODEC = ByteBufCodecs.fromCodec(CODEC);

        @Override
        public void onAdd(
                @NonNull Registry<DataComponentType<?>> registry,
                int id,
                @NonNull ResourceKey<DataComponentType<?>> key,
                @NonNull DataComponentType<?> value
        ) {
            if (!EXCLUDES.contains(key) && value.codec() == PartMaterial.REFERENCE_CODEC && value.streamCodec() == PartMaterial.STREAM_CODEC) {
                //noinspection unchecked
                DataComponentType<Holder<PartMaterial>> component = (DataComponentType<Holder<PartMaterial>>) value;
                COMPONENTS.put(key.identifier(), component);
            }
        }

        @Override
        public void onClear(
                @NonNull Registry<DataComponentType<?>> registry,
                boolean full
        ) {
            if (full) COMPONENTS.clear();
        }
    }
}
