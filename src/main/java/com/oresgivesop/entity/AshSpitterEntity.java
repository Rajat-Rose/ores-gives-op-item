package com.oresgivesop.entity;

import java.util.UUID;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.skeleton.Skeleton;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class AshSpitterEntity extends Skeleton {
    private final ServerBossEvent bossEvent = new ServerBossEvent(UUID.randomUUID(),
            Component.translatable("entity.oresgivesop.ash_spitter"),
            BossEvent.BossBarColor.RED,
            BossEvent.BossBarOverlay.PROGRESS
    );

    public AshSpitterEntity(EntityType<? extends Skeleton> entityType, Level level) {
        super(entityType, level);
        this.setCustomName(Component.translatable("entity.oresgivesop.ash_spitter"));
        this.setCustomNameVisible(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Skeleton.createAttributes()
                .add(Attributes.MAX_HEALTH, 65.0)
                .add(Attributes.MOVEMENT_SPEED, 0.28)
                .add(Attributes.ATTACK_DAMAGE, 6.0)
                .add(Attributes.FOLLOW_RANGE, 30.0);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide() && this.level() instanceof ServerLevel serverLevel) {
            this.bossEvent.setProgress(Math.max(0.0f, Math.min(1.0f, this.getHealth() / this.getMaxHealth())));

            LivingEntity target = this.getTarget();
            if (target != null && target.isAlive() && this.tickCount % 50 == 0 && this.distanceTo(target) <= 22.0) {
                Vec3 dir = target.position().add(0, target.getBbHeight() * 0.5, 0)
                        .subtract(this.position().add(0, this.getEyeHeight(), 0)).normalize();
                serverLevel.sendParticles(ParticleTypes.FLAME, this.getX() + dir.x, this.getEyeY(), this.getZ() + dir.z, 10, 0.15, 0.15, 0.15, 0.02);
                if (this.distanceTo(target) <= 6.0) {
                    target.setRemainingFireTicks(80);
                    target.hurt(serverLevel.damageSources().mobAttack(this), 5.0f);
                } else {
                    Vec3 hitPos = this.position().add(0, this.getEyeHeight(), 0).add(dir.scale(this.distanceTo(target)));
                    if (hitPos.distanceTo(target.position().add(0, 1.0, 0)) <= 2.2) {
                        target.setRemainingFireTicks(80);
                        target.hurt(serverLevel.damageSources().mobAttack(this), 5.0f);
                    }
                }
            }
        }
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    @Override
    public void remove(RemovalReason reason) {
        super.remove(reason);
        this.bossEvent.removeAllPlayers();
    }
}
