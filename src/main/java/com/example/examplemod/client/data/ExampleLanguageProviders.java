package com.example.examplemod.client.data;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.item.ExampleItems;
import com.example.examplemod.item.part.PartMaterial;
import com.example.examplemod.item.part.PartMaterials;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.common.data.LanguageProvider;

public final class ExampleLanguageProviders {
    private ExampleLanguageProviders() {
    }

    public static void add(LanguageProvider provider, ResourceKey<PartMaterial> material, String name) {
        provider.add(material.identifier().toLanguageKey("part_material"), name);
    }

    public static class ZnCn extends LanguageProvider {

        public ZnCn(PackOutput output) {
            super(output, ExampleMod.MOD_ID, "zh_cn");
        }

        @Override
        protected void addTranslations() {
            ExampleLanguageProviders.add(this, PartMaterials.EMPTY, "空");
            ExampleLanguageProviders.add(this, PartMaterials.AMETHYST, "紫水晶");
            this.add("item.examplemod.part.material", "部件材料：");
            this.add(ExampleItems.PICKAXE_HEAD.get(), "镐头");
            this.add(ExampleItems.HANDLE.get(), "柄");
            this.add(ExampleItems.PICKAXE.get(), "镐");
        }
    }
}
