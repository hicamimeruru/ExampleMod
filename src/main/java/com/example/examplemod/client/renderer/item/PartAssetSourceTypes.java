package com.example.examplemod.client.renderer.item;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.item.part.PartMaterial;
import com.example.examplemod.registries.ExampleRegistries;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.ExtraCodecs;

import java.util.Map;
import java.util.function.Function;

public final class PartAssetSourceTypes {
    private static final ExtraCodecs.LateBoundIdMapper<Identifier, MapCodec<? extends PartAssetProvider>> ID_MAPPER = new ExtraCodecs.LateBoundIdMapper<>();
    public static final Codec<PartAssetProvider> CODEC = Codec.<Direct, PartAssetProvider>either(Direct.INLINE_CODEC, ID_MAPPER.codec(Identifier.CODEC)
            .dispatch(PartAssetProvider::codec, Function.identity()))
            .xmap(Either::unwrap, PartAssetSourceTypes::wrap);

    private PartAssetSourceTypes() {
    }

    public static void boostrap() {
        ID_MAPPER.put(ExampleMod.id("direct"), Direct.MAP_CODEC);
        ID_MAPPER.put(ExampleMod.id("lookup"), Lookup.MAP_CODEC);
    }

    private static Either<Direct, PartAssetProvider> wrap(PartAssetProvider source) {
        return source instanceof Direct ? Either.left((Direct) source) : Either.right(source);
    }

    public record Direct(
            Identifier assetId
    ) implements PartAssetProvider {
        public static final Codec<Direct> INLINE_CODEC = Identifier.CODEC.xmap(Direct::new, Direct::assetId);
        public static final MapCodec<Direct> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Identifier.CODEC.fieldOf("asset_id").forGetter(Direct::assetId)
        ).apply(instance, Direct::new));

        @Override
        public Identifier assetId(ResourceKey<PartMaterial> material) {
            return this.assetId;
        }

        @Override
        public MapCodec<? extends PartAssetProvider> codec() {
            return MAP_CODEC;
        }
    }

    public record Lookup(
            Identifier base,
            Map<ResourceKey<PartMaterial>, Identifier> overrides
    ) implements PartAssetProvider {
        public static final MapCodec<Lookup> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Identifier.CODEC.fieldOf("base").forGetter(Lookup::base),
                Codec.unboundedMap(ResourceKey.codec(ExampleRegistries.Keys.PART_MATERIAL), Identifier.CODEC).optionalFieldOf("overrides", Map.of()).forGetter(Lookup::overrides)
        ).apply(instance, Lookup::new));

        @Override
        public Identifier assetId(ResourceKey<PartMaterial> material) {
            return this.overrides.getOrDefault(material, this.base);
        }

        @Override
        public MapCodec<? extends PartAssetProvider> codec() {
            return MAP_CODEC;
        }
    }
}
