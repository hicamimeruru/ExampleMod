package com.example.examplemod.item.part;

import com.example.examplemod.ExampleMod;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.function.Consumer;

public record PartInstance(Holder<PartType> type, Holder<PartMaterial> material) {
    public static final Codec<PartInstance> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            PartType.REFERENCE_CODEC.fieldOf("type").forGetter(PartInstance::type),
            PartMaterial.REFERENCE_CODEC.fieldOf("material").forGetter(PartInstance::material)
    ).apply(instance, PartInstance::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, PartInstance> STREAM_CODEC = StreamCodec.composite(
            PartType.STREAM_CODEC, PartInstance::type,
            PartMaterial.STREAM_CODEC, PartInstance::material,
            PartInstance::new
    );
    private static final Component MATERIAL_TITLE = Component.translatable(
            Util.makeDescriptionId("item", ExampleMod.id("part.material"))
    ).withStyle(ChatFormatting.GRAY);

    public Identifier itemAssetId() {
        return this.type.value().itemAssetId(this.material);
    }

    public static void addToTooltip(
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
