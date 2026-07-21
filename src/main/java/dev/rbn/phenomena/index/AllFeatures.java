package dev.rbn.phenomena.index;

import dev.rbn.phenomena.Phenomena;
import dev.rbn.phenomena.content.world.feature.FungiPlacer;
import dev.rbn.phenomena.content.world.feature.MouldPlacer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class AllFeatures {
    public static final Feature<NoneFeatureConfiguration> MOULD = new MouldPlacer(NoneFeatureConfiguration.CODEC);
    public static final Feature<NoneFeatureConfiguration> FUNGI = new FungiPlacer();

    public static void register(){
        Registry.register(BuiltInRegistries.FEATURE, Phenomena.id("mould"), MOULD);
        Registry.register(BuiltInRegistries.FEATURE, Phenomena.id("fungi"), FUNGI);
    }
}
