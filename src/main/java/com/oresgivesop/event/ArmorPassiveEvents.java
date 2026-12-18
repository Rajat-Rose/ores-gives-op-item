package com.oresgivesop.event;

import com.oresgivesop.item.ModItems;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class ArmorPassiveEvents {
    private static final int TEMP_BASALT_DURATION_TICKS = 100;

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                if (!player.isAlive()) {
                    continue;
                }
                tickPlayerGear(player);
            }
        });
    }

    private static void tickPlayerGear(ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        ItemStack head = player.getItemBySlot(EquipmentSlot.HEAD);
        ItemStack chest = player.getItemBySlot(EquipmentSlot.CHEST);
        ItemStack legs = player.getItemBySlot(EquipmentSlot.LEGGINGS);
        ItemStack feet = player.getItemBySlot(EquipmentSlot.FEET);

        // Tier 1: Coal
        if (head.is(ModItems.COAL_HELMET) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 15, 0, true, false));
        }
        if (chest.is(ModItems.COAL_CHESTPLATE) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 12, 0, true, false));
        }
        if (legs.is(ModItems.COAL_LEGGINGS) && player.isSprinting() && player.tickCount % 20 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 4, 0, true, false));
        }
        if (feet.is(ModItems.COAL_BOOTS)) {
            TempBlockCleanup.placeTempBasalt(level, player.getUUID(), player.blockPosition().below(), TEMP_BASALT_DURATION_TICKS);
        }

        // Tier 2: Copper
        if (legs.is(ModItems.COPPER_LEGGINGS) && player.isSprinting() && player.tickCount % 20 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 4, 1, true, false));
        }
        if (feet.is(ModItems.COPPER_BOOTS)) {
            player.resetFallDistance();
            if (player.tickCount % 30 == 0) {
                player.addEffect(new MobEffectInstance(MobEffects.JUMP, 20 * 5, 1, true, false));
            }
        }

        // Tier 3: Iron
        if (head.is(ModItems.IRON_HELMET) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 20 * 10, 0, true, false));
        }
        if (chest.is(ModItems.IRON_CHESTPLATE) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 5, 0, true, false));
        }
        if (legs.is(ModItems.IRON_LEGGINGS) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 20 * 5, 0, true, false));
        }
        if (feet.is(ModItems.IRON_BOOTS)) {
            player.resetFallDistance();
        }

        // Tier 4: Gold
        if (head.is(ModItems.GOLD_HELMET) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.LUCK, 20 * 10, 0, true, false));
        }
        if (chest.is(ModItems.GOLD_CHESTPLATE) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 10, 0, true, false));
        }
        if (legs.is(ModItems.GOLD_LEGGINGS) && player.tickCount % 30 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 5, 0, true, false));
        }
        if (feet.is(ModItems.GOLD_BOOTS) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 10, 0, true, false));
        }

        // Tier 5: Redstone
        if ((head.is(ModItems.REDSTONE_HELMET) || feet.is(ModItems.REDSTONE_BOOTS)) && player.tickCount % 30 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 20 * 5, 1, true, false));
        }
        if ((chest.is(ModItems.REDSTONE_CHESTPLATE) || legs.is(ModItems.REDSTONE_LEGGINGS) || feet.is(ModItems.REDSTONE_BOOTS))
                && player.tickCount % 30 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 5, 1, true, false));
        }

        // Tier 6: Lapis
        if (head.is(ModItems.LAPIS_HELMET) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 20 * 10, 0, true, false));
        }
        if (chest.is(ModItems.LAPIS_CHESTPLATE) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 5, 0, true, false));
        }
        if (legs.is(ModItems.LAPIS_LEGGINGS) && player.tickCount % 30 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 5, 0, true, false));
        }
        if (feet.is(ModItems.LAPIS_BOOTS) && player.tickCount % 30 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 20 * 6, 0, true, false));
        }

        // Tier 7: Emerald
        if ((head.is(ModItems.EMERALD_HELMET) || chest.is(ModItems.EMERALD_CHESTPLATE) || feet.is(ModItems.EMERALD_BOOTS))
                && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 5, 0, true, false));
        }
        if (head.is(ModItems.EMERALD_HELMET) && player.tickCount % 60 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 20 * 6, 1, true, false));
        }

        // Tier 8: Diamond (Safe Landing Shock Dampener & Feather-Light Descent - no Slow Falling)
        if (head.is(ModItems.DIAMOND_HELMET) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 20 * 5, 0, true, false));
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 15, 0, true, false));
        }
        if (chest.is(ModItems.DIAMOND_CHESTPLATE) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 5, 0, true, false));
        }
        if (legs.is(ModItems.DIAMOND_LEGGINGS) && player.tickCount % 30 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 5, 1, true, false));
        }
        if (feet.is(ModItems.DIAMOND_BOOTS)) {
            player.resetFallDistance();
            if (!player.onGround() && player.getDeltaMovement().y < -0.45) {
                player.setDeltaMovement(player.getDeltaMovement().x, -0.45, player.getDeltaMovement().z);
                player.hurtMarked = true;
            }
        }

        // Tier 9: Quartz
        if (head.is(ModItems.QUARTZ_HELMET) && player.tickCount % 40 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 15, 0, true, false));
            if (player.isCrouching()) {
                player.addEffect(new MobEffectInstance(MobEffects.INVISIBILITY, 20 * 4, 0, true, false));
            }
        }
        if (legs.is(ModItems.QUARTZ_LEGGINGS) && player.tickCount % 30 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 5, 1, true, false));
        }
        if (feet.is(ModItems.QUARTZ_BOOTS)) {
            player.resetFallDistance();
            if (player.tickCount % 30 == 0) {
                player.addEffect(new MobEffectInstance(MobEffects.JUMP, 20 * 5, 1, true, false));
            }
        }

        // Tier 10: Ancient Debris (Infernal God Tier)
        if (head.is(ModItems.DEBRIS_HELMET) && player.tickCount % 30 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 20 * 5, 1, true, false));
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 15, 0, true, false));
        }
        if (chest.is(ModItems.DEBRIS_CHESTPLATE) && player.tickCount % 30 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 5, 1, true, false));
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 5, 0, true, false));
        }
        if (legs.is(ModItems.DEBRIS_LEGGINGS) && player.tickCount % 30 == 0) {
            player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 20 * 5, 1, true, false));
        }
        if (feet.is(ModItems.DEBRIS_BOOTS)) {
            // Magma-Step Grounding + Impact Nullification + Lava Walk
            player.resetFallDistance();
            player.clearFire();
            if (!player.onGround() && player.getDeltaMovement().y < -1.1) {
                player.setDeltaMovement(player.getDeltaMovement().x, -1.1, player.getDeltaMovement().z);
                player.hurtMarked = true;
            }
            TempBlockCleanup.placeTempBasalt(level, player.getUUID(), player.blockPosition().below(), TEMP_BASALT_DURATION_TICKS);
        }
    }
}
