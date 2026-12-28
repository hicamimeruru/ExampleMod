package com.example.examplemod.client.renderer.item;

import com.example.examplemod.components.ExampleDataComponents;
import com.example.examplemod.item.part.PartInstance;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.dispatch.BlockModelRotation;
import net.minecraft.client.renderer.item.*;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelDebugName;
import net.minecraft.client.resources.model.cuboid.ItemModelGenerator;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.client.resources.model.sprite.MaterialBaker;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.WeakHashMap;

public class PartItemModel implements ItemModel {
    private static final ModelDebugName DEBUG_NAME = () -> "PartItemModel";
    private static final WeakHashMap<PartInstance, ItemModel> CACHE = new WeakHashMap<>();
    private final BakingContext bakingContext;
    private final Matrix4fc transformation;
    private final ItemTransforms itemTransforms;

    public PartItemModel(BakingContext bakingContext, Matrix4fc transformation) {
        this.bakingContext = bakingContext;
        this.transformation = transformation;
        this.itemTransforms = bakingContext.blockModelBaker().getModel(Identifier.withDefaultNamespace("item/generated")).getTopTransforms();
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
        PartInstance part = item.get(ExampleDataComponents.PART);
        if (part != null) {
            CACHE.computeIfAbsent(part, this::createItemModel).update(output, item, resolver, displayContext, level, owner, seed);
        }
    }

    private ItemModel createItemModel(PartInstance part) {
        ModelBaker baker = this.bakingContext.blockModelBaker();
        MaterialBaker materials = baker.materials();
        Material.Baked overlayMat = materials.get(new Material(part.itemAssetId()), DEBUG_NAME);
        ModelRenderProperties overlayRenderProps = new ModelRenderProperties(false, overlayMat, this.itemTransforms);
        QuadCollection overlayQuads = baker.compute(new ItemModelGenerator.ItemLayerKey(overlayMat, BlockModelRotation.IDENTITY, 0));
        return new CuboidItemModelWrapper(List.of(), overlayQuads, overlayRenderProps, this.transformation);
    }

    public record Unbaked() implements ItemModel.Unbaked {
        public static final Unbaked INSTANCE = new Unbaked();
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(Unbaked.INSTANCE);

        @Override
        public MapCodec<? extends ItemModel.Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public ItemModel bake(BakingContext context, Matrix4fc transformation) {
            return new PartItemModel(context, transformation);
        }

        @Override
        public void resolveDependencies(Resolver resolver) {

        }
    }
}
