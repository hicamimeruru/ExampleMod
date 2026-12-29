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
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryFixedCodec;

public record PartType(
        Component description,
        Identifier assetId
) {
    public static final Codec<PartType> DIRECT_CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ComponentSerialization.CODEC.fieldOf("description").forGetter(PartType::description),
            Identifier.CODEC.fieldOf("asset_id").forGetter(PartType::assetId)
    ).apply(instance, PartType::new));
    public static final Codec<Holder<PartType>> REFERENCE_CODEC = RegistryFixedCodec.create(ExampleRegistries.PART_TYPE);
    public static final StreamCodec<RegistryFriendlyByteBuf, Holder<PartType>> STREAM_CODEC = ByteBufCodecs.holderRegistry(ExampleRegistries.PART_TYPE);

    public Identifier itemAssetId(Holder<PartMaterial> material) {
        String suffix = material.value().suffix();
        return this.assetId.withPath(path -> "parts/item_textures/" + path + "_" + suffix);
    }

    public Identifier partAssetId(Holder<PartMaterial> material) {
        String suffix = material.value().suffix();
        return this.assetId.withPath(path -> "parts/part_textures/" + path + "_" + suffix);
    }
}
