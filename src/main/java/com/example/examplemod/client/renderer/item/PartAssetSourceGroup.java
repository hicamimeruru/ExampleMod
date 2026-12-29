package com.example.examplemod.client.renderer.item;

import com.example.examplemod.item.part.PartMaterial;
import com.example.examplemod.item.part.PartType;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.jspecify.annotations.Nullable;

import java.util.Map;
import java.util.Objects;

@Deprecated
public final class PartAssetSourceGroup {
    private final Map<ResourceKey<PartType>, PartAssetSource> assets;

    public PartAssetSourceGroup(Map<ResourceKey<PartType>, PartAssetSource> assets) {
        this.assets = assets;
    }

    public @Nullable Identifier assetId(ResourceKey<PartType> part, ResourceKey<PartMaterial> material) {
        PartAssetSource source = this.assets.get(part);
        return source != null ? source.assetId(material) : null;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (PartAssetSourceGroup) obj;
        return Objects.equals(this.assets, that.assets);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assets);
    }

    @Override
    public String toString() {
        return "PartAssetGroup[" +
                "assets=" + assets + ']';
    }


}
