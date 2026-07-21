package dev.rbn.phenomena.index;

import dev.rbn.phenomena.Phenomena;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;

public class AllSounds {
    public static void register(){}

    public static final SoundEvent BLOOM_LOOP = register("bloom_loop");
    public static final SoundEvent BLOOM_MOOD = register("bloom_mood");

    public static final SoundEvent ENTROPY_THROW = register("entropy_throw");
    public static final SoundEvent ENTROPY_SPIN = register("entropy_spin");

    private static SoundEvent register(String name){
        return Registry.register(BuiltInRegistries.SOUND_EVENT, Phenomena.id(name), SoundEvent.createVariableRangeEvent(Phenomena.id(name)));
    }
}
