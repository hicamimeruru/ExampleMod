package com.example.examplemod.item.part;

import com.example.examplemod.ExampleMod;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;

import java.util.function.Consumer;

public final class ExampleItemTooltipProviders {
    private static final Component MATERIAL_TITLE = Component.translatable(
            Util.makeDescriptionId("item", ExampleMod.id("part.material"))
    ).withStyle(ChatFormatting.GRAY);

    private ExampleItemTooltipProviders() {
    }

    public static void providersPartMaterial(
            Holder<PartMaterial> part,
            Item.TooltipContext context,
            Consumer<Component> consumer,
            TooltipFlag flag,
            DataComponentGetter components
    ) {
        consumer.accept(MATERIAL_TITLE);
        consumer.accept(CommonComponents.space().append(part.value().description()));
    }


}
