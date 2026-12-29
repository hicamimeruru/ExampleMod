package com.example.examplemod.client.data;

import com.example.examplemod.ExampleMod;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.AtlasIds;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.data.SpriteSourceProvider;
import net.neoforged.neoforge.client.textures.DirectoryPalettedPermutations;

import java.util.concurrent.CompletableFuture;

public class ExampleSpriteSourceProvider extends SpriteSourceProvider {
    public ExampleSpriteSourceProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, ExampleMod.MOD_ID);
    }

    @Override
    protected void gather() {
        this.atlas(AtlasIds.ITEMS)
                .addSource(
                        new DirectoryPalettedPermutations(
                                "parts/item_textures",
                                ExampleMod.id("parts/color_palettes/part_palette"),
                                "parts/color_palettes"
                        )
                )
                .addSource(
                        new DirectoryPalettedPermutations(
                                "parts/part_textures",
                                ExampleMod.id("parts/color_palettes/part_palette"),
                                "parts/color_palettes"
                        )
                );
    }
}
