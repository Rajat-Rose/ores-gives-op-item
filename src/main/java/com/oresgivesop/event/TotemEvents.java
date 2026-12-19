package com.oresgivesop.event;

import com.oresgivesop.item.ModItems;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class TotemEvents {
    public static void register() {
        ServerLivingEntityEvents.ALLOW_DEATH.register((entity, damageSource, damageAmount) -> {
            if (!(entity instanceof ServerPlayer player)) {
                return true;
            }

            InteractionHand hand = findTotemHand(player);
            if (hand == null) {
                return true;
            }

            ItemStack stack = player.getItemInHand(hand);
            Item totemItem = stack.getItem();

            player.setHealth(1.0F);
            player.removeAllEffects();
            applyTotemEffects(player, totemItem);

            stack.shrink(1);
           ((ServerLevel) player.level()).getChunkSource().broadcastAndSend(
                    player,
                    new ClientboundEntityEventPacket(player, (byte) 35)
            );
            return false;
        });
    }

    private static InteractionHand findTotemHand(ServerPlayer player) {
        if (isTierTotem(player.getMainHandItem())) {
            return InteractionHand.MAIN_HAND;
        }
        if (isTierTotem(player.getOffhandItem())) {
            return InteractionHand.OFF_HAND;
        }
        return null;
    }

    private static boolean isTierTotem(ItemStack stack) {
        return stack.is(ModItems.COAL_TOTEM)
                || stack.is(ModItems.COPPER_TOTEM)
                || stack.is(ModItems.IRON_TOTEM)
                || stack.is(ModItems.GOLD_TOTEM)
                || stack.is(ModItems.REDSTONE_TOTEM)
                || stack.is(ModItems.LAPIS_TOTEM)
                || stack.is(ModItems.EMERALD_TOTEM)
                || stack.is(ModItems.DIAMOND_TOTEM)
                || stack.is(ModItems.QUARTZ_TOTEM)
                || stack.is(ModItems.DEBRIS_TOTEM);
    }

    private static void applyTotemEffects(ServerPlayer player, Item totem) {
        if (totem == ModItems.COAL_TOTEM) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 10, 0));
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 15, 0));
        } else if (totem == ModItems.COPPER_TOTEM) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 12, 1));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 15, 0));
        } else if (totem == ModItems.IRON_TOTEM) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 15, 1));
            player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 15, 0));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 20, 0));
        } else if (totem == ModItems.GOLD_TOTEM) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 20, 1));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 30, 1));
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 30, 0));
        } else if (totem == ModItems.REDSTONE_TOTEM) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 18, 1));
            player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 25, 1));
            player.addEffect(new MobEffectInstance(MobEffects.HASTE, 20 * 25, 1));
        } else if (totem == ModItems.LAPIS_TOTEM) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 20, 1));
            player.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 20 * 30, 0));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 25, 1));
        } else if (totem == ModItems.EMERALD_TOTEM) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 25, 2));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 35, 1));
            player.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 20 * 40, 1));
        } else if (totem == ModItems.DIAMOND_TOTEM) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 25, 2));
            player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 25, 1));
            player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 20 * 25, 1));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 40, 2));
        } else if (totem == ModItems.QUARTZ_TOTEM) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 30, 2));
            player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 35, 2));
            player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 20 * 30, 1));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 45, 2));
        } else if (totem == ModItems.DEBRIS_TOTEM) {
            player.clearFire();
            player.resetFallDistance();
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 40, 3));
            player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 40, 2));
            player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 20 * 40, 2));
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 60, 0));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 60, 3));
        }
    }
}
