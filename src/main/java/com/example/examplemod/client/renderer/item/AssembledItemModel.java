package com.example.examplemod.client.renderer.item;

import com.example.examplemod.item.part.PartMaterial;
import com.mojang.serialization.MapCodec;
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
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Map;

public class AssembledItemModel implements ItemModel {
    private final BakingContext context;
    private final Matrix4fc transformation;
    private final ItemTransforms itemTransforms;

    public AssembledItemModel(
            BakingContext context,
            Matrix4fc transformation,
            Identifier parent
    ) {
        this.context = context;
        this.transformation = transformation;
        this.itemTransforms = context.blockModelBaker().getModel(parent).getTopTransforms();
    }

    /**
     * 这里如果level为null那就无从获取DataComponentType，也就是说依然还是需要硬编码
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

    }

    /**
     * 这里没办法直接引用DataComponentType
     * @param parent
     * @param parts
     */
    public record Unbaked(
            Identifier parent,
            Map<ResourceKey<DataComponentType<Holder<PartMaterial>>>, PartAssetProvider> parts
    ) implements ItemModel.Unbaked {
        @Override
        public @NonNull MapCodec<? extends ItemModel.Unbaked> type() {
            return null;
        }

        @Override
        public @NonNull ItemModel bake(@NonNull BakingContext context, @NonNull Matrix4fc transformation) {
            return null;
        }

        @Override
        public void resolveDependencies(@NonNull Resolver resolver) {

        }
    }
}
