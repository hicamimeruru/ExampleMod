package com.example.examplemod;

import com.example.examplemod.block.ExampleBlocks;
import com.example.examplemod.block.entity.ExampleBlockEntityTypes;
import com.example.examplemod.client.renderer.item.PartAssetSourceTypes;
import com.example.examplemod.components.ExampleDataComponentTypes;
import com.example.examplemod.data.ExampleDataPackRegistries;
import com.example.examplemod.inventory.ExampleMenuTypes;
import com.example.examplemod.item.ExampleItems;
import com.example.examplemod.item.crafting.ExampleRecipeSerializers;
import com.example.examplemod.item.crafting.ExampleRecipeTypes;
import com.example.examplemod.item.part.PartMaterial;
import com.example.examplemod.registries.ExampleRegistries;
import com.example.examplemod.registries.ExampleRegistryCallbacks;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.logging.LogUtils;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.registries.DataPackRegistryEvent;
import net.neoforged.neoforge.registries.ModifyRegistriesEvent;
import net.neoforged.neoforge.registries.NewRegistryEvent;
import org.slf4j.Logger;

@Mod(ExampleMod.MOD_ID)
public class ExampleMod {
    public static final String MOD_ID = "examplemod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public ExampleMod(IEventBus bus, ModContainer container) {
        PartAssetSourceTypes.boostrap();
        ExampleDataComponentTypes.register(bus);
        ExampleItems.register(bus);
        ExampleBlocks.register(bus);
        ExampleBlockEntityTypes.register(bus);
        ExampleMenuTypes.register(bus);
        ExampleRecipeTypes.register(bus);
        ExampleRecipeSerializers.register(bus);
        bus.addListener(ExampleMod::registerRegistries);
        bus.addListener(ExampleMod::registerDataPackRegistries);
        bus.addListener(ExampleMod::registerRegistryCallbacks);
        bus.addListener(ExampleMod::registerDataProviders);
        NeoForge.EVENT_BUS.addListener(ExampleMod::registerCommands);
    }

    public static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(MOD_ID, name);
    }

    private static void registerRegistries(NewRegistryEvent event) {
    }

    private static void registerDataPackRegistries(DataPackRegistryEvent.NewRegistry event) {
        event.dataPackRegistry(ExampleRegistries.Keys.PART_MATERIAL, PartMaterial.DIRECT_CODEC, PartMaterial.DIRECT_CODEC);
    }

    private static void registerRegistryCallbacks(ModifyRegistriesEvent event) {
        BuiltInRegistries.DATA_COMPONENT_TYPE.addCallback(ExampleRegistryCallbacks.DataComponentTypeCallBacks.INSTANCE);
    }

    private static void registerDataProviders(GatherDataEvent.Client event) {
        event.createDatapackRegistryObjects(ExampleDataPackRegistries.BUILDER);
    }

    private static void registerCommands(RegisterCommandsEvent event) {
        CommandBuildContext lookup = event.getBuildContext();
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
    }

}
