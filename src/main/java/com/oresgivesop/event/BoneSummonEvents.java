package com.oresgivesop.event;

import com.oresgivesop.item.ModItems;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class BoneSummonEvents {
    public static void register() {
        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack stack = player.getItemInHand(hand);
            Item item = stack.getItem();

            int tier = getBoneTier(item);
            if (tier == 0) {
                return InteractionResult.PASS;
            }

            if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer)) {
                return InteractionResult.SUCCESS;
            }

            ServerLevel serverLevel = serverPlayer.serverLevel();
            Wolf companion = EntityType.WOLF.create(serverLevel, EntitySpawnReason.EVENT);
            if (companion == null) {
                return InteractionResult.PASS;
            }

            companion.moveTo(
                    serverPlayer.getX() + 1.2,
                    serverPlayer.getY(),
                    serverPlayer.getZ() + 1.2,
                    serverPlayer.getYRot(),
                    0.0F
            );
            applyTierStats(companion, serverPlayer, tier);
            serverLevel.addFreshEntity(companion);

            level.playSound(null, serverPlayer.blockPosition(), SoundEvents.WOLF_AMBIENT, SoundSource.PLAYERS, 1.0F, 1.0F);
            player.getCooldowns().addCooldown(stack, 20 * 10);

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }

            return InteractionResult.SUCCESS;
        });
    }

    private static int getBoneTier(Item item) {
        if (item == ModItems.COAL_BONE) return 1;
        if (item == ModItems.COPPER_BONE) return 2;
        if (item == ModItems.IRON_BONE) return 3;
        if (item == ModItems.GOLD_BONE) return 4;
        if (item == ModItems.REDSTONE_BONE) return 5;
        if (item == ModItems.LAPIS_BONE) return 6;
        if (item == ModItems.EMERALD_BONE) return 7;
        if (item == ModItems.DIAMOND_BONE) return 8;
        if (item == ModItems.QUARTZ_BONE) return 9;
        if (item == ModItems.DEBRIS_BONE) return 10;
        return 0;
    }

    private static void applyTierStats(Wolf wolf, ServerPlayer owner, int tier) {
        if (wolf instanceof TamableAnimal tamable) {
            tamable.tame(owner);
        }

        double maxHealth = 20.0 + (tier * 8.0);
        double attackDamage = 4.0 + (tier * 2.5);
        double movementSpeed = 0.30 + (tier * 0.015);

        if (wolf.getAttribute(Attributes.MAX_HEALTH) != null) {
            wolf.getAttribute(Attributes.MAX_HEALTH).setBaseValue(maxHealth);
            wolf.setHealth((float) maxHealth);
        }
        if (wolf.getAttribute(Attributes.ATTACK_DAMAGE) != null) {
            wolf.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(attackDamage);
        }
        if (wolf.getAttribute(Attributes.MOVEMENT_SPEED) != null) {
            wolf.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(movementSpeed);
        }

        wolf.setCustomName(Component.literal(owner.getName().getString() + "'s Tier " + tier + " Hound"));
        wolf.setCustomNameVisible(false);

        if (tier >= 4) {
            wolf.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 300, 0, true, false));
        }
        if (tier >= 7) {
            wolf.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 300, 1, true, false));
        }
        if (tier == 10) {
            wolf.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 300, 2, true, false));
            wolf.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 20 * 300, 1, true, false));
        }
    }
}
