package com.example.examplemod.client.renderer.item;

import com.example.examplemod.item.part.PartMaterial;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.Map;

public interface PartAssetSource {

    static PartAssetSource direct(Identifier assetId) {
        return new PartAssetSourceTypes.Direct(assetId);
    }

    static PartAssetSource lookup(Identifier base, Map<ResourceKey<PartMaterial>, Identifier> overrides) {
        return new PartAssetSourceTypes.Lookup(base, overrides);
    }

    Identifier assetId(ResourceKey<PartMaterial> material);

    MapCodec<? extends PartAssetSource> codec();

    default Identifier partAssetId(Holder<PartMaterial> material) {
        String suffix = material.value().suffix();
        Identifier assetId = this.assetId(material.unwrapKey().orElseThrow());
        return assetId.withPath(path -> "parts/part_textures/" + path + "_" + suffix);
    }

    default Identifier itemAssetId(Holder<PartMaterial> material) {
        String suffix = material.value().suffix();
        Identifier assetId = this.assetId(material.unwrapKey().orElseThrow());
        return assetId.withPath(path -> "parts/item_textures/" + path + "_" + suffix);
    }
}
