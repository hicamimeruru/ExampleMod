package com.example.examplemod.item.part;

import com.example.examplemod.registries.ExampleRegistries;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.RegistryFixedCodec;

public record PartMaterial(
        Component description,
        String suffix
) {
    public static final Codec<PartMaterial> DIRECT_CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ComponentSerialization.CODEC.fieldOf("description").forGetter(PartMaterial::description),
            Codec.STRING.fieldOf("suffix").forGetter(PartMaterial::suffix)
    ).apply(instance, PartMaterial::new));
    public static final Codec<Holder<PartMaterial>> REFERENCE_CODEC = RegistryFixedCodec.create(ExampleRegistries.Keys.PART_MATERIAL);
    public static final StreamCodec<RegistryFriendlyByteBuf, Holder<PartMaterial>> STREAM_CODEC = ByteBufCodecs.holderRegistry(ExampleRegistries.Keys.PART_MATERIAL);
}
