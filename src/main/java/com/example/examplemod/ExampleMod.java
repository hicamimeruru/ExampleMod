package com.example.examplemod;

import com.example.examplemod.client.renderer.item.PartAssetSourceTypes;
import com.example.examplemod.components.ExampleDataComponents;
import com.example.examplemod.data.ExampleDataPackRegistries;
import com.example.examplemod.item.ExampleItems;
import com.example.examplemod.item.part.PartMaterial;
import com.example.examplemod.item.part.PartType;
import com.example.examplemod.registries.ExampleRegistries;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;
import org.slf4j.Logger;

@Mod(ExampleMod.MOD_ID)
public class ExampleMod {
    public static final String MOD_ID = "examplemod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ExampleMod(IEventBus bus, ModContainer container) {
        PartAssetSourceTypes.boostrap();
        ExampleDataComponents.register(bus);
        ExampleItems.register(bus);
        bus.addListener(ExampleMod::registerDataPackRegistries);
        bus.addListener(ExampleMod::registerDataProviders);
    }

    public static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }

    private static void registerDataPackRegistries(DataPackRegistryEvent.NewRegistry event) {
        event.dataPackRegistry(ExampleRegistries.PART_TYPE, PartType.DIRECT_CODEC, PartType.DIRECT_CODEC);
        event.dataPackRegistry(ExampleRegistries.PART_MATERIAL, PartMaterial.DIRECT_CODEC, PartMaterial.DIRECT_CODEC);
    }

    private static void registerDataProviders(GatherDataEvent.Client event) {
        event.createDatapackRegistryObjects(ExampleDataPackRegistries.BUILDER);
    }

}
