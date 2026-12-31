package com.example.examplemod.client.renderer.item;

import com.example.examplemod.components.ExampleDataComponentTypes;
import com.example.examplemod.item.part.PartMaterial;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.CompositeModel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.resources.model.ModelDebugName;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4fc;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

public class PickaxeItemModel implements ItemModel {
    private static final ModelDebugName DEBUG_NAME = () -> "PickaxeItemModel";
    private final HashMap<CacheKey, ItemModel> cache = new HashMap<>();
    private final BakingContext context;
    private final Matrix4fc transformation;
    private final ItemTransforms itemTransforms;
    private final PartAssetProvider pickaxeHeadAsset;
    private final PartAssetProvider handleAsset;

    public PickaxeItemModel(BakingContext context, Matrix4fc transformation, PartAssetProvider pickaxeHeadAsset, PartAssetProvider handleAsset) {
        this.context = context;
        this.transformation = transformation;
        this.itemTransforms = context.blockModelBaker().getModel(Identifier.withDefaultNamespace("item/handheld")).getTopTransforms();
        this.pickaxeHeadAsset = pickaxeHeadAsset;
        this.handleAsset = handleAsset;
    }

    public static PickaxeItemModel.Unbaked of(PartAssetProvider pickaxeHeadAsset, PartAssetProvider handleAsset) {
        return new Unbaked(pickaxeHeadAsset, handleAsset);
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
        if (item.has(ExampleDataComponentTypes.PICKAXE_HEAD) && item.has(ExampleDataComponentTypes.HANDLE)) {
            Holder<PartMaterial> head = Objects.requireNonNull(item.get(ExampleDataComponentTypes.PICKAXE_HEAD));
            Holder<PartMaterial> handle = Objects.requireNonNull(item.get(ExampleDataComponentTypes.HANDLE));
            CacheKey key = new CacheKey(head, handle);
            this.cache.computeIfAbsent(key, this::createItemModel).update(output, item, resolver, displayContext, level, owner, seed);
        }
    }

    private ItemModel createItemModel(CacheKey key) {
        List<ItemModel> models = new ArrayList<>(2);
        models.add(ExampleItemModelUtil.createModel(
                this.context,
                this.handleAsset.partTextureLocation(key.handle),
                this.transformation,
                this.itemTransforms,
                DEBUG_NAME
        ));
        models.add(ExampleItemModelUtil.createModel(
                this.context,
                this.pickaxeHeadAsset.partTextureLocation(key.pickaxeHead),
                this.transformation,
                this.itemTransforms,
                DEBUG_NAME
        ));
        return new CompositeModel(models);
    }

    private record CacheKey(Holder<PartMaterial> pickaxeHead, Holder<PartMaterial> handle) {

    }

    public record Unbaked(PartAssetProvider pickaxeHeadAsset, PartAssetProvider handleAsset) implements ItemModel.Unbaked {
        public static final MapCodec<Unbaked> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                PartAssetSourceTypes.CODEC.fieldOf("pickaxe_head").forGetter(Unbaked::pickaxeHeadAsset),
                PartAssetSourceTypes.CODEC.fieldOf("handle").forGetter(Unbaked::handleAsset)
        ).apply(instance, Unbaked::new));

        @Override
        public MapCodec<? extends ItemModel.Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public ItemModel bake(BakingContext context, Matrix4fc transformation) {
            return new PickaxeItemModel(context, transformation, this.pickaxeHeadAsset, this.handleAsset);
        }

        @Override
        public void resolveDependencies(Resolver resolver) {

        }
    }
}
