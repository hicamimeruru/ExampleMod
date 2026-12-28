package com.example.examplemod.item.part;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceArrayMap;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceMap;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceMaps;
import it.unimi.dsi.fastutil.objects.Reference2ReferenceOpenHashMap;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

import java.util.Map;
import java.util.Objects;
import java.util.Set;

public final class ItemParts {
    public static final Codec<ItemParts> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.unboundedMap(PartType.REFERENCE_CODEC, PartMaterial.REFERENCE_CODEC).fieldOf("parts").forGetter(itemParts -> itemParts.parts)
    ).apply(instance, ItemParts::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, ItemParts> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.map(Reference2ReferenceArrayMap::new, PartType.STREAM_CODEC, PartMaterial.STREAM_CODEC),
            itemParts -> itemParts.parts,
            ItemParts::new
    );
    public static ItemParts EMPTY = new ItemParts(Reference2ReferenceMaps.emptyMap());
    private final Reference2ReferenceMap<Holder<PartType>, Holder<PartMaterial>> parts;

    private ItemParts(Map<Holder<PartType>, Holder<PartMaterial>> map) {
        this(new Reference2ReferenceArrayMap<>(map));
    }

    private ItemParts(Reference2ReferenceMap<Holder<PartType>, Holder<PartMaterial>> parts) {
        this.parts = parts;
    }

    public ItemParts.Mutable mutable() {
        return new ItemParts.Mutable(new Reference2ReferenceOpenHashMap<>(this.parts));
    }

    public Set<Map.Entry<Holder<PartType>, Holder<PartMaterial>>> entrySet() {
        return this.parts.entrySet();
    }

    public int size() {
        return this.parts.size();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (ItemParts) obj;
        return Objects.equals(this.parts, that.parts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(parts);
    }

    @Override
    public String toString() {
        return "ItemParts[" +
                "parts=" + parts + ']';
    }

    public static class Mutable {
        private final Reference2ReferenceMap<Holder<PartType>, Holder<PartMaterial>> parts;

        public Mutable() {
            this.parts = new Reference2ReferenceOpenHashMap<>(Reference2ReferenceMaps.emptyMap());
        }

        public Mutable(Reference2ReferenceMap<Holder<PartType>, Holder<PartMaterial>> parts) {
            this.parts = parts;
        }

        public Mutable set(Holder<PartType> type, Holder<PartMaterial> material) {
            this.parts.put(type, material);
            return this;
        }

        public ItemParts toImmutable() {
            return new ItemParts(new Reference2ReferenceArrayMap<>(this.parts));
        }
    }
}
