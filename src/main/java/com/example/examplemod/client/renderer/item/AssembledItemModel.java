package com.example.examplemod.client.renderer.item;

import com.example.examplemod.item.part.PartMaterial;
import com.example.examplemod.registries.ExampleRegistryCallbacks;
import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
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
import net.minecraft.core.component.DataComponentType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4fc;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.*;

public class AssembledItemModel implements ItemModel {
    private static final ModelDebugName DEBUG_NAME = () -> "AssembledItemModel";
    private final WeakHashMap<Map<DataComponentType<Holder<PartMaterial>>, Holder<PartMaterial>>, ItemModel> cache = new WeakHashMap<>();
    private final BakingContext context;
    private final Matrix4fc transformation;
    private final ItemTransforms itemTransforms;
    private final Map<DataComponentType<Holder<PartMaterial>>, PartAssetProvider> parts;

    public AssembledItemModel(
            BakingContext context,
            Matrix4fc transformation,
            Identifier parent,
            Map<DataComponentType<Holder<PartMaterial>>, PartAssetProvider> parts
    ) {
        this.context = context;
        this.transformation = transformation;
        this.itemTransforms = context.blockModelBaker().getModel(parent).getTopTransforms();
        this.parts = parts;
    }

    public static AssembledItemModel.Unbaked flatHandheldItem(Map<DataComponentType<Holder<PartMaterial>>, PartAssetProvider> parts) {
        return new Unbaked(Identifier.withDefaultNamespace("item/handheld"), parts);
    }

    /**
     * 这里如果level为null那就无从获取DataComponentType，也就是说依然还是需要硬编码
     *
     * @param output
     * @param item
     * @param resolver
     * @param displayContext
     * @param level
     * @param owner
     * @param seed
     */
    @Override
    public void update(
            @NonNull ItemStackRenderState output,
            @NonNull ItemStack item,
            @NonNull ItemModelResolver resolver,
            @NonNull ItemDisplayContext displayContext,
            @Nullable ClientLevel level,
            @Nullable ItemOwner owner,
            int seed
    ) {
        ImmutableMap.Builder<DataComponentType<Holder<PartMaterial>>, Holder<PartMaterial>> builder = ImmutableMap.builder();
        for (DataComponentType<Holder<PartMaterial>> component : this.parts.keySet()) {
            Holder<PartMaterial> value = item.get(component);
            if (value != null) {
                builder.put(component, value);
            }
        }
        ImmutableMap<DataComponentType<Holder<PartMaterial>>, Holder<PartMaterial>> map = builder.build();
        this.cache.computeIfAbsent(map, this::createModel).update(output, item, resolver, displayContext, level, owner, seed);
    }

    private ItemModel createModel(Map<DataComponentType<Holder<PartMaterial>>, Holder<PartMaterial>> map) {
        List<ItemModel> models = new ArrayList<>(map.size());
        for (Map.Entry<DataComponentType<Holder<PartMaterial>>, Holder<PartMaterial>> entry : map.entrySet()) {
            DataComponentType<Holder<PartMaterial>> partType = entry.getKey();
            Holder<PartMaterial> part = entry.getValue();
            PartAssetProvider asset = Objects.requireNonNull(this.parts.get(partType));
            models.add(ExampleItemModelUtil.createModel(
                    this.context,
                    asset.partTextureLocation(part),
                    this.transformation,
                    this.itemTransforms,
                    DEBUG_NAME
            ));
        }

        return new CompositeModel(models);
    }

    /**
     * 这里没办法直接引用DataComponentType
     * 怎么没办法引用？BuiltInRegistries！
     *
     * @param parent
     * @param parts
     */
    public record Unbaked(
            Identifier parent,
            Map<DataComponentType<Holder<PartMaterial>>, PartAssetProvider> parts
    ) implements ItemModel.Unbaked {
        public static final MapCodec<Unbaked> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
                Identifier.CODEC.fieldOf("parent").forGetter(Unbaked::parent),
                Codec.unboundedMap(ExampleRegistryCallbacks.DataComponentTypeCallBacks.CODEC, PartAssetSourceTypes.CODEC).fieldOf("parts").forGetter(Unbaked::parts)
        ).apply(instance, Unbaked::new));

        @Override
        public @NonNull MapCodec<? extends ItemModel.Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public @NonNull ItemModel bake(@NonNull BakingContext context, @NonNull Matrix4fc transformation) {
            return new AssembledItemModel(context, transformation, this.parent, this.parts);
        }

        @Override
        public void resolveDependencies(@NonNull Resolver resolver) {
            resolver.markDependency(this.parent);
        }
    }
}
