package com.example.examplemod.client.renderer.item;

import com.example.examplemod.components.ExampleDataComponents;
import com.example.examplemod.item.part.ItemParts;
import com.example.examplemod.item.part.PartInstance;
import com.example.examplemod.item.part.PartMaterial;
import com.example.examplemod.item.part.PartType;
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
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public class MultipartItemModel implements ItemModel {
    private static final ModelDebugName DEBUG_NAME = () -> "MultiPartItemModel";
    private static final WeakHashMap<PartInstance, ItemModel> PART_MODEL_CACHE = new WeakHashMap<>();
    private static final WeakHashMap<ItemParts, ItemModel> ITEM_MODEL_CACHE = new WeakHashMap<>();
    private final BakingContext bakingContext;
    private final Matrix4fc transformation;
    private final ItemTransforms itemTransforms;

    public MultipartItemModel(BakingContext bakingContext, Matrix4fc transformation) {
        this.bakingContext = bakingContext;
        this.transformation = transformation;
        this.itemTransforms = bakingContext.blockModelBaker().getModel(Identifier.withDefaultNamespace("item/handheld")).getTopTransforms();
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
        ItemParts parts = item.get(ExampleDataComponents.PARTS);
        if (parts != null) {
            ITEM_MODEL_CACHE.computeIfAbsent(parts, this::createItemModel).update(output, item, resolver, displayContext, level, owner, seed);
        }
    }

    private ItemModel createItemModel(ItemParts parts) {
        List<ItemModel> models = new ArrayList<>(parts.size());
        for (Map.Entry<Holder<PartType>, Holder<PartMaterial>> entry : parts.entrySet()) {
            ItemModel model = PART_MODEL_CACHE.computeIfAbsent(new PartInstance(entry.getKey(), entry.getValue()), this::createPartModel);
            models.add(model);
        }
        return new CompositeModel(models);
    }

    private ItemModel createPartModel(PartInstance part) {
        ModelBaker baker = this.bakingContext.blockModelBaker();
        MaterialBaker materials = baker.materials();

        Material.Baked overlayMat = materials.get(new Material(part.type().value().partAssetId(part.material())), DEBUG_NAME);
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
            return new MultipartItemModel(context, transformation);
        }

        @Override
        public void resolveDependencies(Resolver resolver) {

        }
    }
}
