package com.example.examplemod.inventory;

import com.example.examplemod.ExampleMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ExampleMenuTypes {
    private static final DeferredRegister<MenuType<?>> DEFERRED_REGISTER = DeferredRegister.create(Registries.MENU, ExampleMod.MOD_ID);
    public static final Supplier<MenuType<AssemblyTableMenu>> ASSEMBLY_TABLE = register("assembly_table", AssemblyTableMenu::new);

    private ExampleMenuTypes() {
    }

    public static void register(IEventBus bus) {
        DEFERRED_REGISTER.register(bus);
    }

    private static <T extends AbstractContainerMenu> Supplier<MenuType<T>> register(String name, MenuType.MenuSupplier<T> constructor) {
        return DEFERRED_REGISTER.register(
                name,
                () -> new MenuType<>(constructor, FeatureFlags.DEFAULT_FLAGS)
        );
    }
}
