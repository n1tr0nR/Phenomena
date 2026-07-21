package dev.rbn.phenomena.content.items.entropy;

import dev.rbn.phenomena.index.AllSounds;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

public class EntropyItem extends Item {
    public EntropyItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull InteractionResult use(@NonNull Level level, @NonNull Player player, @NonNull InteractionHand interactionHand) {
        return ItemUtils.startUsingInstantly(level, player, interactionHand);
    }

    @Override
    public @NonNull ItemStack finishUsingItem(@NonNull ItemStack stack, Level level, @NonNull LivingEntity entity) {
        if (!level.isClientSide()) {
            EntropyEntity entropy = new EntropyEntity(level, entity, stack.copy());
            entropy.shootFromRotation(entity, entity.getXRot(), entity.getYRot(), 0.0F, 1.8F, 0.0F);
            level.addFreshEntity(entropy);

            level.playSound(null, entity.blockPosition(), AllSounds.ENTROPY_THROW, SoundSource.PLAYERS, 1.0F, 0.8F + level.getRandom().nextFloat() * 0.4F);

            if (entity instanceof Player player && !player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }

        return stack;
    }

    @Override
    public boolean releaseUsing(@NonNull ItemStack stack, Level level, @NonNull LivingEntity entity, int i) {
        if (!level.isClientSide()) {
            EntropyEntity entropy = new EntropyEntity(level, entity, stack.copy());
            entropy.shootFromRotation(entity, entity.getXRot(), entity.getYRot(), 0.0F, 2F, 0.0F);
            level.addFreshEntity(entropy);

            level.playSound(null, entity.blockPosition(), AllSounds.ENTROPY_THROW, SoundSource.PLAYERS, 1.0F, 0.8F + level.getRandom().nextFloat() * 0.4F);

            if (entity instanceof Player player && !player.getAbilities().instabuild) {
                stack.shrink(1);
            }
        }

        return super.releaseUsing(stack, level, entity, i);
    }
}