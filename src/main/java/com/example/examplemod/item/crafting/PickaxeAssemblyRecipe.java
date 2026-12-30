//package com.example.examplemod.item.crafting;
//
//import com.example.examplemod.components.ExampleDataComponents;
//import com.example.examplemod.item.ExampleItems;
//import com.mojang.serialization.MapCodec;
//import net.minecraft.network.RegistryFriendlyByteBuf;
//import net.minecraft.network.codec.StreamCodec;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.crafting.Recipe;
//import net.minecraft.world.item.crafting.RecipeSerializer;
//import net.minecraft.world.level.Level;
//import org.jspecify.annotations.NonNull;
//
//import java.util.Objects;
//
///**
// * 如果把这里改成List{PartMaterial}
// * <p>
// * 可能的问题：非预期的DataComponentType，这里的数据驱动也没有意义。
// * <p>
// * 对于数据包来说没有可配置的部分，但考虑到Recipe本就是数据驱动...
// * <p>
// * 已对上述设想尝试，遭遇泛型问题...不能假设从注册表反序列化的DataComponentType...但换句话来说，本就不该修改
// * <p>
// * LATEST NOTE: 泛型问题无法解决
// * <p>
// * 不用DataComponentType，硬编码Item呢？
// *
// */
//public enum PickaxeAssemblyRecipe implements AssemblyRecipe {
//    INSTANCE;
//    public static final MapCodec<PickaxeAssemblyRecipe> MAP_CODEC = MapCodec.unit(INSTANCE);
//    public static final StreamCodec<RegistryFriendlyByteBuf, PickaxeAssemblyRecipe> STREAM_CODEC = StreamCodec.unit(INSTANCE);
//
//    @Override
//    public boolean matches(@NonNull AssemblyInput input, @NonNull Level level) {
//        return input.size() == 2 && input.has(ExampleDataComponents.PICKAXE_HEAD) && input.has(ExampleDataComponents.HANDLE);
//    }
//
//    @Override
//    public @NonNull ItemStack assemble(@NonNull AssemblyInput input) {
//        ItemStack item = new ItemStack(ExampleItems.PICKAXE.get());
//        item.set(ExampleDataComponents.PICKAXE_HEAD, Objects.requireNonNull(input.get(ExampleDataComponents.PICKAXE_HEAD)));
//        item.set(ExampleDataComponents.HANDLE, Objects.requireNonNull(input.get(ExampleDataComponents.HANDLE)));
//        return item;
//    }
//
//    @Override
//    public @NonNull RecipeSerializer<? extends Recipe<AssemblyInput>> getSerializer() {
//        return ExampleRecipeSerializers.PICKAXE_ASSEMBLY.get();
//    }
//
//}
