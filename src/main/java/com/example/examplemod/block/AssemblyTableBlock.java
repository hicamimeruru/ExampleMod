package com.example.examplemod.block;

import com.example.examplemod.block.entity.AssemblyTableBlockEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class AssemblyTableBlock extends BaseEntityBlock {
    public static final MapCodec<AssemblyTableBlock> MAP_CODEC = simpleCodec(AssemblyTableBlock::new);

    public AssemblyTableBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected @NonNull InteractionResult useWithoutItem(
            @NonNull BlockState state,
            @NonNull Level level,
            @NonNull BlockPos pos,
            @NonNull Player player,
            @NonNull BlockHitResult hitResult
    ) {
        if (level instanceof ServerLevel serverLevel && serverLevel.getBlockEntity(pos) instanceof AssemblyTableBlockEntity table) {
            player.openMenu(table);
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    protected @NonNull MapCodec<? extends BaseEntityBlock> codec() {
        return MAP_CODEC;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(
            @NonNull BlockPos worldPosition,
            @NonNull BlockState blockState
    ) {
        return new AssemblyTableBlockEntity(worldPosition, blockState);
    }

    @Override
    public BlockState getStateForPlacement(@NonNull BlockPlaceContext context) {
        return this.defaultBlockState();
    }

    @Override
    protected void affectNeighborsAfterRemoval(
            @NonNull BlockState state,
            @NonNull ServerLevel level,
            @NonNull BlockPos pos,
            boolean movedByPiston
    ) {
        Containers.updateNeighboursAfterDestroy(state, level, pos);
    }
}
