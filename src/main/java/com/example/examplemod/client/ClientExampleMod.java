package com.example.examplemod.client;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.client.data.ExampleLanguageProviders;
import com.example.examplemod.client.data.ExampleModelProvider;
import com.example.examplemod.client.data.ExampleSpriteSourceProvider;
import com.example.examplemod.client.gui.screens.AssemblyTableScreen;
import com.example.examplemod.client.renderer.item.AssembledItemModel;
import com.example.examplemod.client.renderer.item.PartItemModel;
import com.example.examplemod.client.renderer.item.PickaxeItemModel;
import com.example.examplemod.components.ExampleDataComponentTypes;
import com.example.examplemod.inventory.ExampleMenuTypes;
import com.example.examplemod.item.part.ExampleItemTooltipProviders;
import com.example.examplemod.item.part.PartMaterial;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.client.event.RegisterItemModelsEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

@Mod(value = ExampleMod.MOD_ID, dist = Dist.CLIENT)
public class ClientExampleMod {
    public ClientExampleMod(IEventBus bus, ModContainer container) {
        bus.addListener(ClientExampleMod::registerMenuScreens);
        bus.addListener(ClientExampleMod::registerItemModelTypes);
        bus.addListener(ClientExampleMod::registerDataProviders);
        NeoForge.EVENT_BUS.addListener(ClientExampleMod::registerClientCommands);
        NeoForge.EVENT_BUS.addListener(ClientExampleMod::addToTooltip);
    }

    private static void registerMenuScreens(RegisterMenuScreensEvent event) {
        event.register(ExampleMenuTypes.ASSEMBLY_TABLE.get(), AssemblyTableScreen::new);
    }

    private static void registerItemModelTypes(RegisterItemModelsEvent event) {
        event.register(ExampleMod.id("part"), PartItemModel.Unbaked.MAP_CODEC);
        event.register(ExampleMod.id("pickaxe"), PickaxeItemModel.Unbaked.MAP_CODEC);
        event.register(ExampleMod.id("assembled"), AssembledItemModel.Unbaked.MAP_CODEC);
    }

    private static void registerDataProviders(GatherDataEvent.Client event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();

        event.addProvider(new ExampleSpriteSourceProvider(output, lookup));
        event.addProvider(new ExampleModelProvider(output));
        event.addProvider(new ExampleLanguageProviders.ZnCn(output));
    }

    private static void registerClientCommands(RegisterClientCommandsEvent event) {
        CommandBuildContext lookup = event.getBuildContext();
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

    }

    private static void addToTooltip(ItemTooltipEvent event) {
        Item.TooltipContext context = event.getContext();
        ItemStack item = event.getItemStack();
        TooltipFlag flags = event.getFlags();
        List<Component> toolTip = event.getToolTip();

        if (item.has(ExampleDataComponentTypes.PROVIDERS_PART_MATERIAL)) {
            Holder<PartMaterial> material = Objects.requireNonNull(item.get(ExampleDataComponentTypes.PROVIDERS_PART_MATERIAL));
            ExampleItemTooltipProviders.providersPartMaterial(material, context, toolTip::add, flags, item);
        }
    }

}
