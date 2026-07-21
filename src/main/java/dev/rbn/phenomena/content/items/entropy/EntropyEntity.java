package dev.rbn.phenomena.content.items.entropy;

import dev.rbn.phenomena.index.AllEntities;
import dev.rbn.phenomena.index.AllItems;
import dev.rbn.phenomena.index.AllSounds;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

public class EntropyEntity extends AbstractArrow {
    private static final int RETURN_TIME = 60;
    private static final int MAX_BOUNCES = 8;

    private boolean returning;
    private int bounces;
    private int life;

    public EntropyEntity(EntityType<? extends EntropyEntity> type, Level level) {
        super(type, level);
    }

    public EntropyEntity(Level level, LivingEntity owner, ItemStack stack) {
        super(AllEntities.ENTROPY, owner, level, stack.copy(), stack.copy());
        setOwner(owner);
    }

    public EntropyEntity(Level level, double x, double y, double z, ItemStack stack) {
        super(AllEntities.ENTROPY, x, y, z, level, stack.copy(), stack.copy());
    }

    @Override
    public void tick() {
        super.tick();
        life++;

        if (!returning && (life >= RETURN_TIME || bounces >= MAX_BOUNCES)) {
            returning = true;
        }

        if (returning) {
            returnToOwner();
            setNoGravity(true);
            setNoPhysics(true);
        }
    }

    private void returnToOwner() {
        Entity owner = getOwner();

        if (!(owner instanceof LivingEntity living) || !owner.isAlive()) {
            discard();
            return;
        }

        Vec3 target = living.position().add(0,  1, 0);
        Vec3 direction = target.subtract(position());

        double distance = direction.length();

        if (distance < 1.25) {
            if (living instanceof Player player && !player.getAbilities().instabuild) {
                player.getInventory().placeItemBackInInventory(getPickupItem());
            }

            discard();
            return;
        }

        direction = direction.normalize();
        Vec3 velocity = getDeltaMovement();

        velocity = velocity.add(direction);
        velocity = velocity.add(0.0, 0.02, 0.0);

        double maxSpeed = 2.5;

        if (velocity.lengthSqr() > maxSpeed * maxSpeed) {
            velocity = velocity.normalize().scale(maxSpeed);
        }

        setDeltaMovement(velocity);

        needsSync = true;
    }

    @Override
    protected void onHitBlock(BlockHitResult hit) {
        if (returning) {
            return;
        }

        Vec3 motion = getDeltaMovement();

        Direction face = hit.getDirection();

        switch (face.getAxis()) {
            case X -> motion = new Vec3(-motion.x * 0.9F, motion.y, motion.z* 0.9F);
            case Y -> motion = new Vec3(motion.x* 0.9F, -motion.y, motion.z* 0.9F);
            case Z -> motion = new Vec3(motion.x* 0.9F, motion.y, -motion.z* 0.9F);
        }

        Vec3 normal = Vec3.atLowerCornerOf(face.getUnitVec3i());
        setPos(position().add(normal.scale(0.1)));

        setDeltaMovement(motion.scale(0.9));

        bounces++;

        level().playSound(
                null,
                blockPosition(),
                SoundEvents.HEAVY_CORE_BREAK,
                SoundSource.PLAYERS,
                4.0F,
                0.8F + level().getRandom().nextFloat() * 0.4F
        );

        needsSync = true;
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        Entity target = hit.getEntity();
        DamageSource source = damageSources().arrow(this, getOwner());
        target.hurt(source, 8.0F);

        if (!returning) {
            Vec3 reflected = getDeltaMovement().scale(-0.75);
            setDeltaMovement(reflected);
            needsSync = true;
        }
    }

    @Override
    protected boolean tryPickup(@NonNull Player player) {
        return false;
    }

    @Override
    protected @NonNull ItemStack getDefaultPickupItem() {
        return AllItems.ENTROPY.getDefaultInstance();
    }
}