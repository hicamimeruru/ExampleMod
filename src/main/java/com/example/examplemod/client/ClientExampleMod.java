package com.example.examplemod.client;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.client.data.ExampleSpriteSourceProvider;
import com.example.examplemod.client.data.ExampleItemModelProvider;
import com.example.examplemod.client.renderer.item.MultipartItemModel;
import com.example.examplemod.client.renderer.item.PartItemModel;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterItemModelsEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@Mod(value = ExampleMod.MOD_ID, dist = Dist.CLIENT)
public class ClientExampleMod {
    public ClientExampleMod(IEventBus bus, ModContainer container) {
        bus.addListener(ClientExampleMod::registerItemModelTypes);
        bus.addListener(ClientExampleMod::registerDataProviders);
    }

    private static void registerItemModelTypes(RegisterItemModelsEvent event) {
        event.register(ExampleMod.id("part"), PartItemModel.Unbaked.MAP_CODEC);
        event.register(ExampleMod.id("multipart"), MultipartItemModel.Unbaked.MAP_CODEC);
    }

    private static void registerDataProviders(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();

        event.addProvider(new ExampleSpriteSourceProvider(output, lookup));
        event.addProvider(new ExampleItemModelProvider(output));
    }

}
