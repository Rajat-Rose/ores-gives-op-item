package com.oresgivesop.event;

import com.oresgivesop.item.ModItems;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class ModEvents {
    private static boolean miningArea = false;

    public static void registerEvents() {
        registerCombatEvents();
        registerBlockBreakEvents();
        registerUseItemEvents();
        registerDeathSaveEvents();
    }

    private static void registerCombatEvents() {
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (world.isClientSide() || !(world instanceof ServerLevel serverLevel)) {
                return InteractionResult.PASS;
            }

            ItemStack held = player.getItemInHand(hand);

            if (held.is(ModItems.COAL_SWORD) && entity instanceof LivingEntity target) {
                boolean wasBurning = target.isOnFire();
                target.setRemainingFireTicks(100);
                if (wasBurning) {
                    target.hurt(serverLevel.damageSources().playerAttack(player), 4.0f);
                }
            } else if (held.is(ModItems.COAL_SPEAR) && entity instanceof LivingEntity target) {
                target.setRemainingFireTicks(120);
            } else if (held.is(ModItems.COPPER_SWORD) && entity instanceof LivingEntity target) {
                if (player.fallDistance > 0.0f || player.getRandom().nextFloat() < 0.35f) {
                    LightningBolt bolt = (LightningBolt) net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getValue(net.minecraft.resources.Identifier.withDefaultNamespace("lightning_bolt")).create(serverLevel, net.minecraft.world.entity.EntitySpawnReason.TRIGGERED);
                    if (bolt != null) {
                        bolt.snapTo(target.position());
                        serverLevel.addFreshEntity(bolt);
                    }
                }
            } else if ((held.is(ModItems.COPPER_SPEAR) || held.is(ModItems.COPPER_MACE)) && entity instanceof LivingEntity target) {
                target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 2));
                serverLevel.sendParticles(ParticleTypes.ELECTRIC_SPARK, target.getX(), target.getY() + 1.0, target.getZ(), 14, 0.4, 0.4, 0.4, 0.05);
            } else if (held.is(ModItems.IRON_SWORD) && entity instanceof LivingEntity target) {
                target.hurt(serverLevel.damageSources().playerAttack(player), 3.0f);
                Vec3 push = target.position().subtract(player.position()).normalize().scale(0.85);
                target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.2, push.z));
            } else if (held.is(ModItems.IRON_MACE) && entity instanceof LivingEntity target) {
                target.hurt(serverLevel.damageSources().playerAttack(player), 5.0f);
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 1));
                Vec3 push = target.position().subtract(player.position()).normalize().scale(1.4);
                target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.45, push.z));
            } else if (held.is(ModItems.IRON_SPEAR) && entity instanceof LivingEntity target) {
                Vec3 push = target.position().subtract(player.position()).normalize().scale(1.9);
                target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.35, push.z));
            } else if (held.is(ModItems.GOLD_SWORD) || held.is(ModItems.GOLD_MACE)) {
                if (entity instanceof LivingEntity target) {
                    target.hurt(serverLevel.damageSources().playerAttack(player), held.is(ModItems.GOLD_MACE) ? 6.0f : 4.0f);
                    if (player.getRandom().nextFloat() < 0.45f) {
                        Block.popResource(serverLevel, target.blockPosition(), new ItemStack(Items.GOLD_NUGGET, 2));
                    }
                    serverLevel.addFreshEntity(new ExperienceOrb(serverLevel, target.getX(), target.getY() + 0.5, target.getZ(), 5));
                }
            } else if (held.is(ModItems.GOLD_SPEAR) && entity instanceof LivingEntity target) {
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 1));
            } else if (held.is(ModItems.REDSTONE_SWORD) || held.is(ModItems.REDSTONE_MACE) || held.is(ModItems.REDSTONE_SPEAR)) {
                if (entity instanceof LivingEntity target) {
                    target.hurt(serverLevel.damageSources().playerAttack(player), held.is(ModItems.REDSTONE_MACE) ? 6.5f : 4.5f);
                    Vec3 pulse = target.position().subtract(player.position()).normalize().scale(1.5);
                    target.setDeltaMovement(target.getDeltaMovement().add(pulse.x, 0.4, pulse.z));
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 40, 2));
                    serverLevel.sendParticles(DustParticleOptions.REDSTONE, target.getX(), target.getY() + 1.0, target.getZ(), 18, 0.5, 0.5, 0.5, 0.05);
                }
            } else if (held.is(ModItems.LAPIS_SWORD) || held.is(ModItems.LAPIS_MACE) || held.is(ModItems.LAPIS_SPEAR)) {
                if (entity instanceof LivingEntity target) {
                    target.hurt(serverLevel.damageSources().playerAttack(player), held.is(ModItems.LAPIS_MACE) ? 7.0f : 5.0f);
                    target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0));
                    target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 70, 1));
                    serverLevel.addFreshEntity(new ExperienceOrb(serverLevel, target.getX(), target.getY() + 0.5, target.getZ(), 10));
                    serverLevel.sendParticles(ParticleTypes.ENCHANT, target.getX(), target.getY() + 1.0, target.getZ(), 22, 0.5, 0.5, 0.5, 0.08);
                }
            } else if (held.is(ModItems.EMERALD_SWORD) || held.is(ModItems.EMERALD_MACE) || held.is(ModItems.EMERALD_SPEAR)) {
                if (entity instanceof LivingEntity target) {
                    target.hurt(serverLevel.damageSources().playerAttack(player), held.is(ModItems.EMERALD_MACE) ? 7.5f : 5.5f);
                    target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 70, 1));
                    if (player.getRandom().nextFloat() < 0.25f) {
                        Block.popResource(serverLevel, target.blockPosition(), new ItemStack(Items.EMERALD));
                    }
                    serverLevel.addFreshEntity(new ExperienceOrb(serverLevel, target.getX(), target.getY() + 0.5, target.getZ(), 8));
                    serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER, target.getX(), target.getY() + 1.0, target.getZ(), 18, 0.5, 0.5, 0.5, 0.05);
                }
            } else if (held.is(ModItems.DIAMOND_SWORD) || held.is(ModItems.DIAMOND_MACE) || held.is(ModItems.DIAMOND_SPEAR)) {
                if (entity instanceof LivingEntity target) {
                    target.hurt(serverLevel.damageSources().playerAttack(player), held.is(ModItems.DIAMOND_MACE) ? 9.0f : 6.5f);
                    target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 1));
                    Vec3 push = target.position().subtract(player.position()).normalize().scale(1.6);
                    target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.45, push.z));
                    serverLevel.sendParticles(ParticleTypes.CRIT, target.getX(), target.getY() + 1.0, target.getZ(), 24, 0.5, 0.5, 0.5, 0.12);
                }
            } else if (held.is(ModItems.QUARTZ_SWORD) || held.is(ModItems.QUARTZ_MACE) || held.is(ModItems.QUARTZ_SPEAR)) {
                if (entity instanceof LivingEntity target) {
                    target.hurt(serverLevel.damageSources().playerAttack(player), held.is(ModItems.QUARTZ_MACE) ? 8.5f : 6.0f);
                    target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 70, 1));
                    Vec3 blinkBehind = target.position().subtract(player.getLookAngle().scale(2.5));
                    player.teleportTo(blinkBehind.x, target.getY(), blinkBehind.z);
                    serverLevel.sendParticles(ParticleTypes.PORTAL, player.getX(), player.getY() + 1.0, player.getZ(), 24, 0.5, 0.5, 0.5, 0.1);
                }
            } else if (held.is(ModItems.DEBRIS_SWORD) && entity instanceof LivingEntity target) {
                target.hurt(serverLevel.damageSources().playerAttack(player), 13.5f);
                target.setRemainingFireTicks(Math.max(target.getRemainingFireTicks(), 160));
                Vec3 push = target.position().subtract(player.position()).normalize().scale(1.35);
                target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.35, push.z));
                serverLevel.sendParticles(ParticleTypes.FLAME, target.getX(), target.getY() + 1.0, target.getZ(), 18, 0.45, 0.45, 0.45, 0.04);
            } else if (held.is(ModItems.DEBRIS_MACE) && entity instanceof LivingEntity target) {
                target.hurt(serverLevel.damageSources().playerAttack(player), 18.0f);
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 100, 1));
                Vec3 push = target.position().subtract(player.position()).normalize().scale(2.2);
                target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.75, push.z));
                serverLevel.sendParticles(ParticleTypes.EXPLOSION, target.getX(), target.getY() + 0.5, target.getZ(), 5, 0.35, 0.2, 0.35, 0.02);
                serverLevel.playSound(null, target.blockPosition(), SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.PLAYERS, 1.2f, 0.65f);
            } else if (held.is(ModItems.DEBRIS_SPEAR) && entity instanceof LivingEntity target) {
                target.hurt(serverLevel.damageSources().playerAttack(player), 11.0f);
                Vec3 push = target.position().subtract(player.position()).normalize().scale(2.35);
                target.setDeltaMovement(target.getDeltaMovement().add(push.x, 0.5, push.z));
                target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 40, 0));
                serverLevel.sendParticles(ParticleTypes.CRIT, target.getX(), target.getY() + 1.0, target.getZ(), 20, 0.4, 0.4, 0.4, 0.1);
            }

            // Consolidated effects formerly registered by CombatGearEvents.
            if (entity instanceof LivingEntity target) {
                Item item = held.getItem();

                if (item == ModItems.COAL_SWORD || item == ModItems.DEBRIS_SWORD) {
                    target.igniteForSeconds(item == ModItems.DEBRIS_SWORD ? 8 : 4);
                }

                if (item == ModItems.COPPER_SWORD || item == ModItems.REDSTONE_SWORD) {
                    target.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 20 * 3, 1));
                }

                if (item == ModItems.IRON_SWORD || item == ModItems.DIAMOND_SWORD || item == ModItems.DEBRIS_SWORD) {
                    target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 20 * 4, item == ModItems.DEBRIS_SWORD ? 1 : 0));
                }

                if (item == ModItems.LAPIS_SWORD || item == ModItems.QUARTZ_SWORD) {
                    target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 20 * 5, 0));
                }

                if (isTierAxe(item)) {
                    target.addEffect(new MobEffectInstance(MobEffects.MINING_FATIGUE, 20 * 3, 0));
                }

                // Preserve the pre-existing mace/spear impulse from CombatGearEvents.
                if (isTierMace(item) || isTierSpear(item)) {
                    Vec3 push = target.position().subtract(player.position()).normalize();
                    double strength = item == ModItems.DEBRIS_MACE ? 1.45 : (isTierMace(item) ? 0.95 : 0.75);
                    target.push(push.x * strength, 0.32, push.z * strength);
                }

                // Additional tier-scaled mace shockwave.
                if (isTierMace(item)) {
                    applyMaceShockwave(serverLevel, player, item);
                }
            }

            return InteractionResult.PASS;
        });
    }

    /**
     * Applies a radial windburst/slam shockwave for tier Maces.
     * Damage, radius, and knockback increase monotonically with each tier.
     * DEBRIS_MACE has the strongest shockwave.
     */
    private static void applyMaceShockwave(ServerLevel serverLevel, Player player, Item mace) {
        double radius;
        float damage;
        double knockback;
        double lift;

        if (mace == ModItems.COAL_MACE) {
            radius = 2.75;
            damage = 1.5f;
            knockback = 0.45;
            lift = 0.18;
        } else if (mace == ModItems.COPPER_MACE) {
            radius = 3.0;
            damage = 2.0f;
            knockback = 0.55;
            lift = 0.20;
        } else if (mace == ModItems.IRON_MACE) {
            radius = 3.25;
            damage = 2.5f;
            knockback = 0.65;
            lift = 0.22;
        } else if (mace == ModItems.GOLD_MACE) {
            radius = 3.5;
            damage = 3.0f;
            knockback = 0.75;
            lift = 0.24;
        } else if (mace == ModItems.REDSTONE_MACE) {
            radius = 3.75;
            damage = 3.5f;
            knockback = 0.9;
            lift = 0.26;
        } else if (mace == ModItems.LAPIS_MACE) {
            radius = 4.0;
            damage = 4.0f;
            knockback = 1.05;
            lift = 0.28;
        } else if (mace == ModItems.EMERALD_MACE) {
            radius = 4.25;
            damage = 4.75f;
            knockback = 1.2;
            lift = 0.30;
        } else if (mace == ModItems.DIAMOND_MACE) {
            radius = 4.5;
            damage = 5.5f;
            knockback = 1.35;
            lift = 0.32;
        } else if (mace == ModItems.QUARTZ_MACE) {
            radius = 4.9;
            damage = 6.5f;
            knockback = 1.5;
            lift = 0.35;
        } else if (mace == ModItems.DEBRIS_MACE) {
            radius = 6.0;
            damage = 9.0f;
            knockback = 1.9;
            lift = 0.42;
        } else {
            return;
        }

        double radiusSquared = radius * radius;

        for (Entity entity : serverLevel.getEntities(player, player.getBoundingBox().inflate(radius))) {
            if (!(entity instanceof LivingEntity living) || !living.isAlive()) {
                continue;
            }

            Vec3 offset = living.position().subtract(player.position());
            double distanceSquared = offset.lengthSqr();

            if (distanceSquared < 1.0E-6 || distanceSquared > radiusSquared) {
                continue;
            }

            double distance = Math.sqrt(distanceSquared);
            double falloff = 1.0 - (distance / radius);

            double damageScale = 0.65 + (0.35 * falloff);
            double forceScale = 0.45 + (0.55 * falloff);

            Vec3 direction = new Vec3(
                    offset.x / distance,
                    0.0,
                    offset.z / distance
            );

            living.hurt(
                    serverLevel.damageSources().playerAttack(player),
                    damage * (float) damageScale
            );

            living.setDeltaMovement(
                    living.getDeltaMovement().add(
                            direction.x * knockback * forceScale,
                            lift * forceScale,
                            direction.z * knockback * forceScale
                    )
            );
        }

        serverLevel.sendParticles(
                ParticleTypes.CLOUD,
                player.getX(),
                player.getY() + 0.15,
                player.getZ(),
                mace == ModItems.DEBRIS_MACE ? 55 : 28,
                radius * 0.45,
                0.15,
                radius * 0.45,
                0.08
        );

        serverLevel.sendParticles(
                mace == ModItems.DEBRIS_MACE ? ParticleTypes.EXPLOSION : ParticleTypes.CRIT,
                player.getX(),
                player.getY() + 0.25,
                player.getZ(),
                mace == ModItems.DEBRIS_MACE ? 8 : 4,
                radius * 0.25,
                0.1,
                radius * 0.25,
                0.02
        );

        serverLevel.playSound(
                null,
                player.blockPosition(),
                SoundEvents.WIND_CHARGE_BURST.value(),
                SoundSource.PLAYERS,
                mace == ModItems.DEBRIS_MACE ? 1.5f : 0.8f,
                mace == ModItems.DEBRIS_MACE ? 0.65f : 1.0f
        );
    }

    private static boolean isTierAxe(Item item) {
        return item == ModItems.COAL_AXE || item == ModItems.COPPER_AXE || item == ModItems.IRON_AXE
                || item == ModItems.GOLD_AXE || item == ModItems.REDSTONE_AXE || item == ModItems.LAPIS_AXE
                || item == ModItems.EMERALD_AXE || item == ModItems.DIAMOND_AXE || item == ModItems.QUARTZ_AXE
                || item == ModItems.DEBRIS_AXE;
    }

    private static boolean isTierSpear(Item item) {
        return item == ModItems.COAL_SPEAR || item == ModItems.COPPER_SPEAR || item == ModItems.IRON_SPEAR
                || item == ModItems.GOLD_SPEAR || item == ModItems.REDSTONE_SPEAR || item == ModItems.LAPIS_SPEAR
                || item == ModItems.EMERALD_SPEAR || item == ModItems.DIAMOND_SPEAR || item == ModItems.QUARTZ_SPEAR
                || item == ModItems.DEBRIS_SPEAR;
    }

    private static boolean isTierMace(Item item) {
        return item == ModItems.COAL_MACE || item == ModItems.COPPER_MACE || item == ModItems.IRON_MACE
                || item == ModItems.GOLD_MACE || item == ModItems.REDSTONE_MACE || item == ModItems.LAPIS_MACE
                || item == ModItems.EMERALD_MACE || item == ModItems.DIAMOND_MACE || item == ModItems.QUARTZ_MACE
                || item == ModItems.DEBRIS_MACE;
    }

    private static void registerBlockBreakEvents() {
        PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) -> {
            if (world.isClientSide() || !(world instanceof ServerLevel serverLevel)) {
                return;
            }

            ItemStack tool = player.getMainHandItem();
            Block block = state.getBlock();

            if (tool.is(ModItems.COAL_PICKAXE)) {
                ItemStack drop = getSmeltedOreDrop(block);
                if (!drop.isEmpty()) {
                    Block.popResource(serverLevel, pos, drop);
                }
            } else if (tool.is(ModItems.COAL_AXE) && isLogBlock(block)) {
                Block.popResource(serverLevel, pos, new ItemStack(Items.CHARCOAL));
            } else if (tool.is(ModItems.COAL_SHOVEL)) {
                ItemStack drop = getSmeltedSoftDrop(block);
                if (!drop.isEmpty()) {
                    Block.popResource(serverLevel, pos, drop);
                }
            } else if (tool.is(ModItems.COPPER_PICKAXE)) {
                player.addEffect(new MobEffectInstance(MobEffects.HASTE, 20 * 10, 1));
            } else if (tool.is(ModItems.COPPER_SHOVEL) && (block == Blocks.SAND || block == Blocks.RED_SAND || block == Blocks.GRAVEL)) {
                serverLevel.sendParticles(ParticleTypes.ELECTRIC_SPARK, pos.getX() + 0.5, pos.getY() + 0.8, pos.getZ() + 0.5, 10, 0.3, 0.3, 0.3, 0.04);
            } else if (tool.is(ModItems.IRON_PICKAXE) && !miningArea) {
                breakArea(serverLevel, player, pos, 1, tool);
            } else if (tool.is(ModItems.IRON_SHOVEL) && !miningArea && isSoftBlock(block)) {
                breakArea(serverLevel, player, pos, 1, tool);
            } else if (tool.is(ModItems.GOLD_PICKAXE)) {
                ItemStack bonus = getBonusOreDrop(block);
                if (!bonus.isEmpty()) {
                    Block.popResource(serverLevel, pos, bonus);
                }
            } else if (tool.is(ModItems.GOLD_SHOVEL) && isSoftBlock(block)) {
                if (player.getRandom().nextFloat() < 0.3f) {
                    Block.popResource(serverLevel, pos, new ItemStack(Items.GOLD_NUGGET));
                }
            } else if (tool.is(ModItems.REDSTONE_PICKAXE) || tool.is(ModItems.REDSTONE_AXE) || tool.is(ModItems.REDSTONE_SHOVEL)) {
                player.addEffect(new MobEffectInstance(MobEffects.HASTE, 20 * 12, 2));
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 8, 1));
            } else if (tool.is(ModItems.LAPIS_PICKAXE) || tool.is(ModItems.LAPIS_AXE) || tool.is(ModItems.LAPIS_SHOVEL) || tool.is(ModItems.LAPIS_HOE)) {
                serverLevel.addFreshEntity(new ExperienceOrb(serverLevel, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 6));
                serverLevel.sendParticles(ParticleTypes.ENCHANT, pos.getX() + 0.5, pos.getY() + 0.8, pos.getZ() + 0.5, 8, 0.3, 0.3, 0.3, 0.04);
            } else if (tool.is(ModItems.EMERALD_PICKAXE) || tool.is(ModItems.EMERALD_AXE) || tool.is(ModItems.EMERALD_SHOVEL) || tool.is(ModItems.EMERALD_HOE)) {
                if (player.getRandom().nextFloat() < 0.15f) {
                    Block.popResource(serverLevel, pos, new ItemStack(Items.EMERALD));
                }
                serverLevel.addFreshEntity(new ExperienceOrb(serverLevel, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 5));
            } else if (tool.is(ModItems.DIAMOND_PICKAXE) || tool.is(ModItems.DIAMOND_AXE) || tool.is(ModItems.DIAMOND_SHOVEL) || tool.is(ModItems.DIAMOND_HOE)) {
                serverLevel.addFreshEntity(new ExperienceOrb(serverLevel, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 8));
                serverLevel.sendParticles(ParticleTypes.CRIT, pos.getX() + 0.5, pos.getY() + 0.8, pos.getZ() + 0.5, 10, 0.3, 0.3, 0.3, 0.06);
            } else if (tool.is(ModItems.QUARTZ_PICKAXE) || tool.is(ModItems.QUARTZ_AXE) || tool.is(ModItems.QUARTZ_SHOVEL) || tool.is(ModItems.QUARTZ_HOE)) {
                player.addEffect(new MobEffectInstance(MobEffects.HASTE, 20 * 10, 1));
                serverLevel.addFreshEntity(new ExperienceOrb(serverLevel, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, 7));
                serverLevel.sendParticles(ParticleTypes.PORTAL, pos.getX() + 0.5, pos.getY() + 0.8, pos.getZ() + 0.5, 8, 0.3, 0.3, 0.3, 0.05);
            }
        });
    }

    private static void breakArea(ServerLevel serverLevel, Player player, BlockPos center, int radius, ItemStack tool) {
        miningArea = true;
        try {
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dy = -radius; dy <= radius; dy++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        if (dx == 0 && dy == 0 && dz == 0) {
                            continue;
                        }

                        BlockPos targetPos = center.offset(dx, dy, dz);
                        BlockState targetState = serverLevel.getBlockState(targetPos);

                        if (!targetState.isAir() && targetState.getDestroySpeed(serverLevel, targetPos) >= 0.0f && targetState.getDestroySpeed(serverLevel, targetPos) <= 10.0f) {
                            Block.dropResources(targetState, serverLevel, targetPos, null, player, tool);
                            serverLevel.destroyBlock(targetPos, false);
                        }
                    }
                }
            }
        } finally {
            miningArea = false;
        }
    }

    private static void registerUseItemEvents() {
        UseItemCallback.EVENT.register((player, world, hand) -> {
            ItemStack stack = player.getItemInHand(hand);

            if (stack.is(ModItems.SMOKED_COAL_STEAK)) {
                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 45, 0));
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 45, 0));
            } else if (stack.is(ModItems.CHARGED_COPPER_APPLE)) {
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 45, 2));
                player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 20 * 45, 1));
            } else if (stack.is(ModItems.IRONCLAD_BERRY)) {
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 45, 1));
                player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 45, 0));
            } else if (stack.is(ModItems.GILDED_HONEY_BREAD)) {
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 30, 1));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 45, 2));
                player.addEffect(new MobEffectInstance(MobEffects.LUCK, 20 * 45, 1));
            } else if (stack.is(ModItems.REDSTONE_ENERGY_CRYSTAL)) {
                player.addEffect(new MobEffectInstance(MobEffects.HASTE, 20 * 45, 2));
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 45, 2));
            } else if (stack.is(ModItems.ARCANE_LAPIS_TART)) {
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 45, 2));
                player.giveExperienceLevels(3);
            } else if (stack.is(ModItems.EMERALD_BLESSING_FRUIT)) {
                player.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 20 * 60, 2));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 30, 1));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 45, 2));
            } else if (stack.is(ModItems.BRILLIANT_DIAMOND_FRUIT)) {
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 60, 2));
                player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 45, 1));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 30, 1));
            } else if (stack.is(ModItems.QUARTZ_SOUL_CANDY)) {
                player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 20 * 45, 0));
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 45, 2));
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 45, 0));
            } else if (stack.is(ModItems.COAL_WIND_CHARGE)) {
                if (!world.isClientSide() && world instanceof ServerLevel serverLevel) {
                    Vec3 look = player.getLookAngle();
                    player.setDeltaMovement(player.getDeltaMovement().add(look.x * 1.4, 0.95, look.z * 1.4));

                    List<Entity> nearby = serverLevel.getEntities(player, player.getBoundingBox().inflate(4.5));
                    for (Entity e : nearby) {
                        if (e instanceof LivingEntity living) {
                            Vec3 push = living.position().subtract(player.position()).normalize().scale(1.5);
                            living.setDeltaMovement(living.getDeltaMovement().add(push.x, 0.65, push.z));
                            living.setRemainingFireTicks(60);
                        }
                    }

                    serverLevel.sendParticles(ParticleTypes.FLAME, player.getX(), player.getY() + 1.0, player.getZ(), 25, 1.2, 0.6, 1.2, 0.05);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.PLAYERS, 1.0f, 1.0f);
                }

                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                player.getCooldowns().addCooldown(stack, 25);
                return InteractionResult.SUCCESS;
            } else if (stack.is(ModItems.STORM_WIND_CHARGE)) {
                if (!world.isClientSide() && world instanceof ServerLevel serverLevel) {
                    Vec3 look = player.getLookAngle();
                    player.setDeltaMovement(player.getDeltaMovement().add(look.x * 1.75, 1.15, look.z * 1.75));

                    List<Entity> nearby = serverLevel.getEntities(player, player.getBoundingBox().inflate(5.0));
                    for (Entity e : nearby) {
                        if (e instanceof LivingEntity living) {
                            Vec3 push = living.position().subtract(player.position()).normalize().scale(1.8);
                            living.setDeltaMovement(living.getDeltaMovement().add(push.x, 0.75, push.z));
                            living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
                        }
                    }

                    serverLevel.sendParticles(ParticleTypes.ELECTRIC_SPARK, player.getX(), player.getY() + 1.0, player.getZ(), 30, 1.3, 0.7, 1.3, 0.06);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.PLAYERS, 1.0f, 1.2f);
                }

                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                player.getCooldowns().addCooldown(stack, 25);
                return InteractionResult.SUCCESS;
            } else if (stack.is(ModItems.STEEL_WIND_CHARGE)) {
                if (!world.isClientSide() && world instanceof ServerLevel serverLevel) {
                    Vec3 look = player.getLookAngle();
                    player.setDeltaMovement(player.getDeltaMovement().add(look.x * 1.5, 0.85, look.z * 1.5));

                    List<Entity> nearby = serverLevel.getEntities(player, player.getBoundingBox().inflate(5.5));
                    for (Entity e : nearby) {
                        if (e instanceof LivingEntity living) {
                            Vec3 push = living.position().subtract(player.position()).normalize().scale(2.1);
                            living.setDeltaMovement(living.getDeltaMovement().add(push.x, 0.65, push.z));
                            living.hurt(serverLevel.damageSources().playerAttack(player), 4.0f);
                        }
                    }

                    serverLevel.sendParticles(ParticleTypes.CLOUD, player.getX(), player.getY() + 1.0, player.getZ(), 28, 1.3, 0.6, 1.3, 0.06);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.PLAYERS, 1.0f, 0.85f);
                }

                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                player.getCooldowns().addCooldown(stack, 25);
                return InteractionResult.SUCCESS;
            } else if (stack.is(ModItems.GILDED_WIND_CHARGE)) {
                if (!world.isClientSide() && world instanceof ServerLevel serverLevel) {
                    Vec3 look = player.getLookAngle();
                    player.setDeltaMovement(player.getDeltaMovement().add(look.x * 1.65, 1.05, look.z * 1.65));

                    List<Entity> nearby = serverLevel.getEntities(player, player.getBoundingBox().inflate(5.5));
                    for (Entity e : nearby) {
                        if (e instanceof LivingEntity living) {
                            Vec3 push = living.position().subtract(player.position()).normalize().scale(2.0);
                            living.setDeltaMovement(living.getDeltaMovement().add(push.x, 0.7, push.z));
                            living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 50, 1));
                        }
                    }

                    serverLevel.addFreshEntity(new ExperienceOrb(serverLevel, player.getX(), player.getY() + 1.0, player.getZ(), 8));
                    serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER, player.getX(), player.getY() + 1.0, player.getZ(), 25, 1.3, 0.7, 1.3, 0.05);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.PLAYERS, 1.0f, 1.3f);
                }

                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                player.getCooldowns().addCooldown(stack, 25);
                return InteractionResult.SUCCESS;
            } else if (stack.is(ModItems.PULSE_WIND_CHARGE)) {
                if (!world.isClientSide() && world instanceof ServerLevel serverLevel) {
                    Vec3 look = player.getLookAngle();
                    player.setDeltaMovement(player.getDeltaMovement().add(look.x * 2.0, 1.1, look.z * 2.0));
                    player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 6, 2));

                    List<Entity> nearby = serverLevel.getEntities(player, player.getBoundingBox().inflate(5.5));
                    for (Entity e : nearby) {
                        if (e instanceof LivingEntity living) {
                            Vec3 push = living.position().subtract(player.position()).normalize().scale(2.2);
                            living.setDeltaMovement(living.getDeltaMovement().add(push.x, 0.75, push.z));
                        }
                    }

                    serverLevel.sendParticles(DustParticleOptions.REDSTONE, player.getX(), player.getY() + 1.0, player.getZ(), 30, 1.3, 0.7, 1.3, 0.06);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.PLAYERS, 1.0f, 1.45f);
                }

                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                player.getCooldowns().addCooldown(stack, 15);
                return InteractionResult.SUCCESS;
            } else if (stack.is(ModItems.ARCANE_WIND_CHARGE)) {
                if (!world.isClientSide() && world instanceof ServerLevel serverLevel) {
                    Vec3 look = player.getLookAngle();
                    player.setDeltaMovement(player.getDeltaMovement().add(look.x * 1.85, 1.15, look.z * 1.85));

                    List<Entity> nearby = serverLevel.getEntities(player, player.getBoundingBox().inflate(6.0));
                    for (Entity e : nearby) {
                        if (e instanceof LivingEntity living) {
                            Vec3 push = living.position().subtract(player.position()).normalize().scale(2.0);
                            living.setDeltaMovement(living.getDeltaMovement().add(push.x, 0.75, push.z));
                            living.addEffect(new MobEffectInstance(MobEffects.GLOWING, 80, 0));
                            living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
                        }
                    }

                    serverLevel.addFreshEntity(new ExperienceOrb(serverLevel, player.getX(), player.getY() + 1.0, player.getZ(), 10));
                    serverLevel.sendParticles(ParticleTypes.ENCHANT, player.getX(), player.getY() + 1.0, player.getZ(), 35, 1.5, 0.8, 1.5, 0.08);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.PLAYERS, 1.0f, 1.25f);
                }

                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                player.getCooldowns().addCooldown(stack, 20);
                return InteractionResult.SUCCESS;
            } else if (stack.is(ModItems.VERDANT_WIND_CHARGE)) {
                if (!world.isClientSide() && world instanceof ServerLevel serverLevel) {
                    Vec3 look = player.getLookAngle();
                    player.setDeltaMovement(player.getDeltaMovement().add(look.x * 1.8, 1.1, look.z * 1.8));

                    List<Entity> nearby = serverLevel.getEntities(player, player.getBoundingBox().inflate(6.0));
                    for (Entity e : nearby) {
                        if (e instanceof LivingEntity living) {
                            Vec3 push = living.position().subtract(player.position()).normalize().scale(2.1);
                            living.setDeltaMovement(living.getDeltaMovement().add(push.x, 0.75, push.z));
                            living.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60, 1));
                        }
                    }

                    serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER, player.getX(), player.getY() + 1.0, player.getZ(), 35, 1.4, 0.7, 1.4, 0.06);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.PLAYERS, 1.0f, 1.2f);
                }

                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                player.getCooldowns().addCooldown(stack, 20);
                return InteractionResult.SUCCESS;
            } else if (stack.is(ModItems.DIAMOND_WIND_CHARGE)) {
                if (!world.isClientSide() && world instanceof ServerLevel serverLevel) {
                    Vec3 look = player.getLookAngle();
                    player.setDeltaMovement(player.getDeltaMovement().add(look.x * 2.0, 1.2, look.z * 2.0));

                    List<Entity> nearby = serverLevel.getEntities(player, player.getBoundingBox().inflate(6.5));
                    for (Entity e : nearby) {
                        if (e instanceof LivingEntity living) {
                            Vec3 push = living.position().subtract(player.position()).normalize().scale(2.3);
                            living.setDeltaMovement(living.getDeltaMovement().add(push.x, 0.8, push.z));
                            living.hurt(serverLevel.damageSources().playerAttack(player), 5.0f);
                        }
                    }

                    serverLevel.sendParticles(ParticleTypes.CRIT, player.getX(), player.getY() + 1.0, player.getZ(), 35, 1.5, 0.8, 1.5, 0.14);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.PLAYERS, 1.0f, 1.1f);
                }

                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                player.getCooldowns().addCooldown(stack, 20);
                return InteractionResult.SUCCESS;
            } else if (stack.is(ModItems.RIFT_WIND_CHARGE)) {
                if (!world.isClientSide() && world instanceof ServerLevel serverLevel) {
                    Vec3 look = player.getLookAngle();
                    player.setDeltaMovement(player.getDeltaMovement().add(look.x * 2.1, 1.15, look.z * 2.1));

                    List<Entity> nearby = serverLevel.getEntities(player, player.getBoundingBox().inflate(6.0));
                    for (Entity e : nearby) {
                        if (e instanceof LivingEntity living) {
                            Vec3 push = living.position().subtract(player.position()).normalize().scale(2.2);
                            living.setDeltaMovement(living.getDeltaMovement().add(push.x, 0.75, push.z));
                            living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 60, 1));
                        }
                    }

                    serverLevel.sendParticles(ParticleTypes.PORTAL, player.getX(), player.getY() + 1.0, player.getZ(), 40, 1.5, 0.8, 1.5, 0.12);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.PLAYERS, 1.0f, 1.35f);
                }

                if (!player.isCreative()) {
                    stack.shrink(1);
                }
                player.getCooldowns().addCooldown(stack, 20);
                return InteractionResult.SUCCESS;
            } else if (isTierShield(stack.getItem())) {
                if (!world.isClientSide()) {
                    player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 3,
                            stack.is(ModItems.DEBRIS_SHIELD) ? 2 : 1, true, false));
                    player.getCooldowns().addCooldown(stack, 60);
                }
                return InteractionResult.SUCCESS;
            }

            return InteractionResult.PASS;
        });
    }

    private static boolean isTierShield(Item item) {
        return item == ModItems.COAL_SHIELD || item == ModItems.COPPER_SHIELD || item == ModItems.IRON_SHIELD
                || item == ModItems.GOLD_SHIELD || item == ModItems.REDSTONE_SHIELD || item == ModItems.LAPIS_SHIELD
                || item == ModItems.EMERALD_SHIELD || item == ModItems.DIAMOND_SHIELD || item == ModItems.QUARTZ_SHIELD
                || item == ModItems.DEBRIS_SHIELD;
    }

    private static void registerDeathSaveEvents() {
        ServerLivingEntityEvents.ALLOW_DEATH.register((entity, damageSource, damageAmount) -> {
            if (!(entity instanceof ServerPlayer player)) {
                return true;
            }

            ItemStack coalTotem = findItemInInventory(player, ModItems.COAL_TOTEM);
            if (!coalTotem.isEmpty()) {
                coalTotem.shrink(1);
                player.setHealth(Math.max(1.0f, player.getMaxHealth() * 0.5f));
                player.removeAllEffects();
                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 30, 0));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 15, 1));

                Level level = player.level();
                if (level instanceof ServerLevel serverLevel) {
                    List<Entity> nearby = serverLevel.getEntities(player, player.getBoundingBox().inflate(6.0));
                    for (Entity e : nearby) {
                        if (e instanceof LivingEntity living) {
                            Vec3 away = living.position().subtract(player.position()).normalize().scale(1.8);
                            living.setDeltaMovement(away.x, 0.7, away.z);
                            living.setRemainingFireTicks(100);
                        }
                    }

                    serverLevel.sendParticles(ParticleTypes.FLAME, player.getX(), player.getY() + 1.0, player.getZ(), 40, 2.0, 1.0, 2.0, 0.08);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 1.0f);
                }

                return false;
            }

            ItemStack copperTotem = findItemInInventory(player, ModItems.COPPER_TOTEM);
            if (!copperTotem.isEmpty()) {
                copperTotem.shrink(1);
                player.setHealth(Math.max(1.0f, player.getMaxHealth() * 0.6f));
                player.removeAllEffects();
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 25, 2));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 15, 1));

                Level level = player.level();
                if (level instanceof ServerLevel serverLevel) {
                    List<Entity> nearby = serverLevel.getEntities(player, player.getBoundingBox().inflate(6.5));
                    for (Entity e : nearby) {
                        if (e instanceof LivingEntity living) {
                            LightningBolt bolt = (LightningBolt) net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getValue(net.minecraft.resources.Identifier.withDefaultNamespace("lightning_bolt")).create(serverLevel, net.minecraft.world.entity.EntitySpawnReason.TRIGGERED);
                            if (bolt != null) {
                                bolt.snapTo(living.position());
                                serverLevel.addFreshEntity(bolt);
                            }
                        }
                    }

                    serverLevel.sendParticles(ParticleTypes.ELECTRIC_SPARK, player.getX(), player.getY() + 1.0, player.getZ(), 45, 2.0, 1.0, 2.0, 0.08);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 1.15f);
                }

                return false;
            }

            ItemStack ironTotem = findItemInInventory(player, ModItems.IRON_TOTEM);
            if (!ironTotem.isEmpty()) {
                ironTotem.shrink(1);
                player.setHealth(Math.max(1.0f, player.getMaxHealth() * 0.7f));
                player.removeAllEffects();
                player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 30, 1));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 30, 2));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 15, 1));

                Level level = player.level();
                if (level instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.CLOUD, player.getX(), player.getY() + 1.0, player.getZ(), 45, 2.0, 1.0, 2.0, 0.08);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 0.9f);
                }

                return false;
            }

            ItemStack goldTotem = findItemInInventory(player, ModItems.GOLD_TOTEM);
            if (!goldTotem.isEmpty()) {
                goldTotem.shrink(1);
                player.setHealth(Math.max(1.0f, player.getMaxHealth() * 0.75f));
                player.removeAllEffects();
                player.addEffect(new MobEffectInstance(MobEffects.LUCK, 20 * 45, 2));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 30, 2));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 20, 1));

                Level level = player.level();
                if (level instanceof ServerLevel serverLevel) {
                    Block.popResource(serverLevel, player.blockPosition(), new ItemStack(Items.GOLD_INGOT, 3));
                    serverLevel.addFreshEntity(new ExperienceOrb(serverLevel, player.getX(), player.getY() + 1.0, player.getZ(), 20));
                    serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER, player.getX(), player.getY() + 1.0, player.getZ(), 45, 2.0, 1.0, 2.0, 0.08);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 1.25f);
                }

                return false;
            }

            ItemStack redstoneTotem = findItemInInventory(player, ModItems.REDSTONE_TOTEM);
            if (!redstoneTotem.isEmpty()) {
                redstoneTotem.shrink(1);
                player.setHealth(Math.max(1.0f, player.getMaxHealth() * 0.75f));
                player.removeAllEffects();
                player.addEffect(new MobEffectInstance(MobEffects.HASTE, 20 * 35, 2));
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 35, 2));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 15, 1));

                Level level = player.level();
                if (level instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(DustParticleOptions.REDSTONE, player.getX(), player.getY() + 1.0, player.getZ(), 45, 2.0, 1.0, 2.0, 0.08);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 1.4f);
                }

                return false;
            }

            ItemStack lapisTotem = findItemInInventory(player, ModItems.LAPIS_TOTEM);
            if (!lapisTotem.isEmpty()) {
                lapisTotem.shrink(1);
                player.setHealth(Math.max(1.0f, player.getMaxHealth() * 0.75f));
                player.removeAllEffects();
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 25, 1));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 30, 2));

                Level level = player.level();
                if (level instanceof ServerLevel serverLevel) {
                    serverLevel.addFreshEntity(new ExperienceOrb(serverLevel, player.getX(), player.getY() + 1.0, player.getZ(), 35));
                    serverLevel.sendParticles(ParticleTypes.ENCHANT, player.getX(), player.getY() + 1.0, player.getZ(), 50, 2.0, 1.0, 2.0, 0.08);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 1.3f);
                }

                return false;
            }

            ItemStack emeraldTotem = findItemInInventory(player, ModItems.EMERALD_TOTEM);
            if (!emeraldTotem.isEmpty()) {
                emeraldTotem.shrink(1);
                player.setHealth(Math.max(1.0f, player.getMaxHealth() * 0.8f));
                player.removeAllEffects();
                player.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 20 * 60, 2));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 25, 2));
                player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 35, 2));

                Level level = player.level();
                if (level instanceof ServerLevel serverLevel) {
                    Block.popResource(serverLevel, player.blockPosition(), new ItemStack(Items.EMERALD, 2));
                    serverLevel.sendParticles(ParticleTypes.HAPPY_VILLAGER, player.getX(), player.getY() + 1.0, player.getZ(), 50, 2.0, 1.0, 2.0, 0.08);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 1.2f);
                }

                return false;
            }

            ItemStack diamondTotem = findItemInInventory(player, ModItems.DIAMOND_TOTEM);
            if (!diamondTotem.isEmpty()) {
                diamondTotem.shrink(1);
                player.setHealth(Math.max(1.0f, player.getMaxHealth() * 0.85f));
                player.removeAllEffects();
                player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 35, 1));
                player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 20 * 40, 1));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 25, 1));

                Level level = player.level();
                if (level instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.CRIT, player.getX(), player.getY() + 1.0, player.getZ(), 55, 2.0, 1.0, 2.0, 0.14);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 1.35f);
                }

                return false;
            }

            ItemStack quartzTotem = findItemInInventory(player, ModItems.QUARTZ_TOTEM);
            if (!quartzTotem.isEmpty()) {
                quartzTotem.shrink(1);
                player.setHealth(Math.max(1.0f, player.getMaxHealth() * 0.85f));
                player.removeAllEffects();
                player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 20 * 30, 0));
                player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 30, 2));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 25, 1));

                Level level = player.level();
                if (level instanceof ServerLevel serverLevel) {
                    Vec3 look = player.getLookAngle();
                    player.teleportTo(player.getX() + look.x * 6.0, player.getY(), player.getZ() + look.z * 6.0);
                    serverLevel.sendParticles(ParticleTypes.PORTAL, player.getX(), player.getY() + 1.0, player.getZ(), 55, 2.0, 1.0, 2.0, 0.12);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 1.35f);
                }

                return false;
            }

            ItemStack debrisTotem = findItemInInventory(player, ModItems.DEBRIS_TOTEM);
            if (!debrisTotem.isEmpty()) {
                debrisTotem.shrink(1);
                player.setHealth(player.getMaxHealth());
                player.removeAllEffects();
                player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 20 * 60, 2));
                player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 60, 1));
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 60, 2));

                Level level = player.level();
                if (level instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.FLAME, player.getX(), player.getY() + 1.0, player.getZ(), 70, 2.5, 1.2, 2.5, 0.12);
                    serverLevel.playSound(null, player.blockPosition(), SoundEvents.TOTEM_USE, SoundSource.PLAYERS, 1.0f, 0.75f);
                }

                return false;
            }

            return true;
        });
    }

    private static ItemStack findItemInInventory(Player player, Item targetItem) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.is(targetItem)) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }

    private static ItemStack getSmeltedOreDrop(Block block) {
        if (block == Blocks.IRON_ORE || block == Blocks.DEEPSLATE_IRON_ORE) {
            return new ItemStack(Items.IRON_INGOT);
        }
        if (block == Blocks.GOLD_ORE || block == Blocks.DEEPSLATE_GOLD_ORE || block == Blocks.NETHER_GOLD_ORE) {
            return new ItemStack(Items.GOLD_INGOT);
        }
        if (block == Blocks.COPPER_ORE || block == Blocks.DEEPSLATE_COPPER_ORE) {
            return new ItemStack(Items.COPPER_INGOT);
        }
        return ItemStack.EMPTY;
    }

    private static ItemStack getBonusOreDrop(Block block) {
        if (block == Blocks.GOLD_ORE || block == Blocks.DEEPSLATE_GOLD_ORE || block == Blocks.NETHER_GOLD_ORE) {
            return new ItemStack(Items.RAW_GOLD, 2);
        }
        if (block == Blocks.IRON_ORE || block == Blocks.DEEPSLATE_IRON_ORE) {
            return new ItemStack(Items.RAW_IRON, 2);
        }
        if (block == Blocks.COPPER_ORE || block == Blocks.DEEPSLATE_COPPER_ORE) {
            return new ItemStack(Items.RAW_COPPER, 3);
        }
        return ItemStack.EMPTY;
    }

    private static boolean isLogBlock(Block block) {
        return block == Blocks.OAK_LOG || block == Blocks.SPRUCE_LOG || block == Blocks.BIRCH_LOG
                || block == Blocks.JUNGLE_LOG || block == Blocks.ACACIA_LOG || block == Blocks.DARK_OAK_LOG
                || block == Blocks.MANGROVE_LOG || block == Blocks.CHERRY_LOG;
    }

    private static boolean isSoftBlock(Block block) {
        return block == Blocks.DIRT || block == Blocks.GRASS_BLOCK || block == Blocks.SAND
                || block == Blocks.RED_SAND || block == Blocks.GRAVEL || block == Blocks.CLAY;
    }

    private static ItemStack getSmeltedSoftDrop(Block block) {
        if (block == Blocks.SAND || block == Blocks.RED_SAND) {
            return new ItemStack(Items.GLASS);
        }
        if (block == Blocks.CLAY) {
            return new ItemStack(Items.BRICK, 4);
        }
        if (block == Blocks.GRAVEL) {
            return new ItemStack(Items.FLINT);
        }
        return ItemStack.EMPTY;
    }
}
