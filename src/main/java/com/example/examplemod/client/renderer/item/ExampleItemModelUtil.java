package com.example.examplemod.client.renderer.item;

import net.minecraft.client.renderer.block.dispatch.BlockModelRotation;
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ModelRenderProperties;
import net.minecraft.client.resources.model.ModelBaker;
import net.minecraft.client.resources.model.ModelDebugName;
import net.minecraft.client.resources.model.cuboid.ItemModelGenerator;
import net.minecraft.client.resources.model.cuboid.ItemTransforms;
import net.minecraft.client.resources.model.geometry.QuadCollection;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.client.resources.model.sprite.MaterialBaker;
import net.minecraft.resources.Identifier;
import org.joml.Matrix4fc;

import java.util.List;

public final class ExampleItemModelUtil {
    private ExampleItemModelUtil() {
    }

    public static ItemModel createModel(
            ItemModel.BakingContext context,
            Identifier assetId,
            Matrix4fc transformation,
            ItemTransforms itemTransforms,
            ModelDebugName name
    ) {
        ModelBaker baker = context.blockModelBaker();
        MaterialBaker materials = baker.materials();

        Material.Baked overlayMat = materials.get(new Material(assetId), name);
        ModelRenderProperties overlayRenderProps = new ModelRenderProperties(false, overlayMat, itemTransforms);
        QuadCollection overlayQuads = baker.compute(new ItemModelGenerator.ItemLayerKey(overlayMat, BlockModelRotation.IDENTITY, 0));
        return new CuboidItemModelWrapper(List.of(), overlayQuads, overlayRenderProps, transformation);
    }
}
