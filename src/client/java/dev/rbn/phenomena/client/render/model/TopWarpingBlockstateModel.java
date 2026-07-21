package dev.rbn.phenomena.client.render.model;

import dev.rbn.phenomena.client.render.model.emitter.TopWarpingEmitter;
import dev.rbn.phenomena.client.render.model.emitter.WarpingEmitter;
import net.fabricmc.fabric.api.client.model.loading.v1.wrapper.WrapperBlockStateModel;
import net.fabricmc.fabric.api.renderer.v1.mesh.QuadEmitter;
import net.minecraft.client.renderer.block.model.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.function.Predicate;

public class TopWarpingBlockstateModel extends WrapperBlockStateModel {
    public TopWarpingBlockstateModel(BlockStateModel wrapped){
        super(wrapped);
    }

    @Override
    public void emitQuads(@NonNull QuadEmitter emitter, @NonNull BlockAndTintGetter blockView, @NonNull BlockPos pos, @NonNull BlockState state, @NonNull RandomSource random, @NonNull Predicate<@Nullable Direction> cullTest) {
        wrapped.emitQuads(
                new TopWarpingEmitter(emitter, pos),
                blockView,
                pos,
                state,
                random,
                dir -> {
                    if (dir == null) return true;

                    BlockState neighbour =
                            blockView.getBlockState(pos.relative(dir));

                    return neighbour.getBlock() == state.getBlock();
                }
        );
    }
}