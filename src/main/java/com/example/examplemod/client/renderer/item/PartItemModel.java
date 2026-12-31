package com.example.examplemod.client.renderer.item;

import com.example.examplemod.components.ExampleDataComponentTypes;
import com.example.examplemod.item.part.PartMaterial;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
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
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

public class PartItemModel implements ItemModel {
    private static final ModelDebugName DEBUG_NAME = () -> "PartItemModel";
    private final WeakHashMap<Holder<PartMaterial>, ItemModel> cache = new WeakHashMap<>();
    private final BakingContext bakingContext;
    private final Matrix4fc transformation;
    private final ItemTransforms itemTransforms;
    private final PartAssetProvider asset;

    public PartItemModel(BakingContext bakingContext, Matrix4fc transformation, Identifier parent, PartAssetProvider asset) {
        this.bakingContext = bakingContext;
        this.transformation = transformation;
        this.itemTransforms = bakingContext.blockModelBaker().getModel(parent).getTopTransforms();
        this.asset = asset;
    }

    public static PartItemModel.Unbaked flatItem(PartAssetProvider asset) {
        return new Unbaked(Identifier.withDefaultNamespace("item/generated"), asset);
    }

    public static PartItemModel.Unbaked flatHandheldItem(PartAssetProvider asset) {
        return new Unbaked(Identifier.withDefaultNamespace("item/handheld"), asset);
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
        // 硬编码的组件
        if (item.has(ExampleDataComponentTypes.PROVIDERS_PART_MATERIAL)) {
            Holder<PartMaterial> material = Objects.requireNonNull(item.get(ExampleDataComponentTypes.PROVIDERS_PART_MATERIAL));
            cache.computeIfAbsent(material, this::createItemModel).update(output, item, resolver, displayContext, level, owner, seed);
        }

    }

    private ItemModel createItemModel(Holder<PartMaterial> material) {
        Identifier id = this.asset.itemTextureLocation(material);
        ModelBaker baker = this.bakingContext.blockModelBaker();
        MaterialBaker materials = baker.materials();
        Material.Baked overlayMat = materials.get(new Material(id), DEBUG_NAME);
        ModelRenderProperties overlayRenderProps = new ModelRenderProperties(false, overlayMat, this.itemTransforms);
        QuadCollection overlayQuads = baker.compute(new ItemModelGenerator.ItemLayerKey(overlayMat, BlockModelRotation.IDENTITY, 0));

        return new CuboidItemModelWrapper(List.of(), overlayQuads, overlayRenderProps, this.transformation);
    }

    public record Unbaked(Identifier parent, PartAssetProvider asset) implements ItemModel.Unbaked {
        public static final MapCodec<Unbaked> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Identifier.CODEC.fieldOf("parent").forGetter(Unbaked::parent),
                PartAssetSourceTypes.CODEC.fieldOf("asset").forGetter(Unbaked::asset)
        ).apply(instance, Unbaked::new));

        @Override
        public MapCodec<? extends ItemModel.Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public ItemModel bake(BakingContext context, Matrix4fc transformation) {
            return new PartItemModel(context, transformation, this.parent, this.asset);
        }

        @Override
        public void resolveDependencies(Resolver resolver) {

        }
    }
}
