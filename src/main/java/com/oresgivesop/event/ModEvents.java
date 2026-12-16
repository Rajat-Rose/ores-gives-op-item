package com.oresgivesop.event;

import com.oresgivesop.item.ModItems;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class ModEvents {
    public static void registerEvents() {
        registerCombatEvents();
        registerBlockBreakEvents();
        registerUseItemEvents();
        registerDeathSaveEvents();
    }

    private static void registerCombatEvents() {
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if (world.isClientSide()) {
                return InteractionResult.PASS;
            }
            ItemStack held = player.getItemInHand(hand);
            if (held.is(ModItems.COAL_SWORD) && entity instanceof LivingEntity target) {
                boolean wasBurning = target.isOnFire();
                target.setRemainingFireTicks(100);
                if (wasBurning) {
                    target.hurt(world.damageSources().playerAttack(player), 4.0f);
                }
            } else if (held.is(ModItems.COAL_SPEAR) && entity instanceof LivingEntity target) {
                target.setRemainingFireTicks(120);
            }
            return InteractionResult.PASS;
        });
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
                    Block.popResource(world, pos, drop);
                }
            } else if (tool.is(ModItems.COAL_AXE) && isLogBlock(block)) {
                Block.popResource(world, pos, new ItemStack(Items.CHARCOAL));
            } else if (tool.is(ModItems.COAL_SHOVEL)) {
                ItemStack drop = getSmeltedSoftDrop(block);
                if (!drop.isEmpty()) {
                    Block.popResource(world, pos, drop);
                }
            }
        });
    }

    private static void registerUseItemEvents() {
        UseItemCallback.EVENT.register((player, world, hand) -> {
            ItemStack stack = player.getItemInHand(hand);

            if (stack.is(ModItems.SMOKED_COAL_STEAK)) {
                player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 45, 0));
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 45, 0));
            } else if (stack.is(ModItems.COAL_WIND_CHARGE)) {
                if (!world.isClientSide() && world instanceof ServerLevel serverLevel) {
                    Vec3 look = player.getLookAngle();
                    player.setDeltaMovement(player.getDeltaMovement().add(look.x * 1.4, 0.95, look.z * 1.4));
                    player.hurtMarked = true;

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
            }

            return InteractionResult.PASS;
        });
    }

    private static void registerDeathSaveEvents() {
        ServerLivingEntityEvents.ALLOW_DEATH.register((entity, damageSource, damageAmount) -> {
            if (!(entity instanceof ServerPlayer player)) {
                return true;
            }
            ItemStack totemStack = findItemInInventory(player, ModItems.COAL_TOTEM);
            if (!totemStack.isEmpty()) {
                totemStack.shrink(1);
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

    private static boolean isLogBlock(Block block) {
        return block == Blocks.OAK_LOG || block == Blocks.SPRUCE_LOG || block == Blocks.BIRCH_LOG
                || block == Blocks.JUNGLE_LOG || block == Blocks.ACACIA_LOG || block == Blocks.DARK_OAK_LOG
                || block == Blocks.MANGROVE_LOG || block == Blocks.CHERRY_LOG;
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
