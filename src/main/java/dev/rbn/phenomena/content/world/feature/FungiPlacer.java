package dev.rbn.phenomena.content.world.feature;

import dev.rbn.phenomena.index.AllBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class FungiPlacer extends Feature<NoneFeatureConfiguration> {
    public FungiPlacer() {
        super(NoneFeatureConfiguration.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos pos = context.origin();
        RandomSource random = context.random();
        BlockPos below = pos.below();

        if (!level.getBlockState(below).is(AllBlocks.MOULD)) {
            return false;
        }

        if (!level.isEmptyBlock(pos)) {
            return false;
        }

        BlockState plant = AllBlocks.FUNGI_MOULD.defaultBlockState();

        level.setBlock(pos, plant, 2);

        return true;
    }
}
