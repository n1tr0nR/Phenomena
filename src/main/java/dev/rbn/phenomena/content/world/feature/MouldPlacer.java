package dev.rbn.phenomena.content.world.feature;

import com.mojang.serialization.Codec;
import dev.rbn.phenomena.index.AllBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.HashMap;
import java.util.Map;

public class MouldPlacer extends RockPlacer {
    public MouldPlacer(Codec<NoneFeatureConfiguration> codec) {
        super(codec, AllBlocks.MOULD, AllBlocks.MILDEW);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel world = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        int radius = 3 + random.nextInt(2);

        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                for (int z = -radius; z <= radius; z++) {

                    double dist = x * x + y * y + z * z;

                    if (dist <= (radius * radius) * (0.6 + random.nextDouble() * 0.4)) {
                        BlockPos pos = origin.offset(x, y, z);

                        if (world.getBlockState(pos).is(target)) {
                            world.setBlock(
                                    pos,
                                    blockToPlace.defaultBlockState(),
                                    Block.UPDATE_ALL
                            );
                        }
                    }
                }
            }
        }

        return true;
    }
}
