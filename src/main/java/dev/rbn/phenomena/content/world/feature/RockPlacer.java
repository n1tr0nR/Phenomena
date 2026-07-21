package dev.rbn.phenomena.content.world.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public abstract class RockPlacer extends Feature<NoneFeatureConfiguration> {
    protected final Block blockToPlace;
    protected final Block target;

    public RockPlacer(Codec<NoneFeatureConfiguration> codec, Block blockToPlace, Block target) {
        super(codec);
        this.blockToPlace = blockToPlace;
        this.target = target;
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