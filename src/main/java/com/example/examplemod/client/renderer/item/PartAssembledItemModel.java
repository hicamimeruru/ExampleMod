package com.example.examplemod.client.renderer.item;

import com.example.examplemod.item.part.PartMaterial;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Reference2ObjectMap;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

/**
 * NOTE：这样的设想存在类型隐患
 */
public class PartAssembledItemModel implements ItemModel {
    private final BakingContext context;
    private final Matrix4fc transformation;
    private final ItemTransforms itemTransforms;
    private final Reference2ObjectMap<ResourceKey<DataComponentType<Holder<PartMaterial>>>, PartAssetProvider> assets;

    public PartAssembledItemModel(BakingContext context, Matrix4fc transformation, Identifier parent, Reference2ObjectMap<ResourceKey<DataComponentType<Holder<PartMaterial>>>, PartAssetProvider> assets) {
        this.context = context;
        this.transformation = transformation;
        this.assets = assets;
        this.itemTransforms = context.blockModelBaker().getModel(parent).getTopTransforms();
    }

    @Override
    public void update(
            ItemStackRenderState output,
            ItemStack item,
            ItemModelResolver resolver,
            ItemDisplayContext displayContext,
            @Nullable ClientLevel level,
            @Nullable ItemOwner owner,
            int seed
    ) {

    }

    public record Unbaked(
            Identifier parent,
            Reference2ObjectMap<ResourceKey<DataComponentType<Holder<PartMaterial>>>, PartAssetProvider> assets
    ) implements ItemModel.Unbaked {

        @Override
        public MapCodec<? extends ItemModel.Unbaked> type() {
            return null;
        }

        @Override
        public ItemModel bake(BakingContext context, Matrix4fc transformation) {
            return null;
        }

        @Override
        public void resolveDependencies(Resolver resolver) {
            resolver.markDependency(this.parent);
        }
    }
}
