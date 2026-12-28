package com.example.examplemod.item.part;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;

public record PartInstance(Holder<PartType> type, Holder<PartMaterial> material) {
    public static final Codec<PartInstance> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            PartType.REFERENCE_CODEC.fieldOf("type").forGetter(PartInstance::type),
            PartMaterial.REFERENCE_CODEC.fieldOf("material").forGetter(PartInstance::material)
    ).apply(instance, PartInstance::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, PartInstance> STREAM_CODEC = StreamCodec.composite(
            PartType.STREAM_CODEC, PartInstance::type,
            PartMaterial.STREAM_CODEC, PartInstance::material,
            PartInstance::new
    );

    public Identifier itemAssetId() {
        return this.type.value().itemAssetId(this.material);
    }
}
