package com.oresgivesop.event;

import com.oresgivesop.item.ModItems;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class CombatGearEvents {
    public static void register() {
        AttackEntityCallback.EVENT.register((player, level, hand, entity, hitResult) -> {
            if (level.isClientSide() || !(entity instanceof LivingEntity target)) {
                return InteractionResult.PASS;
            }

            ItemStack stack = player.getItemInHand(hand);
            Item item = stack.getItem();

            // Swords: tier-scaled combat debuffs / bursts
            if (item == ModItems.COAL_SWORD || item == ModItems.DEBRIS_SWORD) {
                target.igniteForSeconds(item == ModItems.DEBRIS_SWORD ? 8 : 4);
            }
            if (item == ModItems.COPPER_SWORD || item == ModItems.REDSTONE_SWORD) {
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 20 * 3, 1));
            }
            if (item == ModItems.IRON_SWORD || item == ModItems.DIAMOND_SWORD || item == ModItems.DEBRIS_SWORD) {
                target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 20 * 4, item == ModItems.DEBRIS_SWORD ? 1 : 0));
            }
            if (item == ModItems.LAPIS_SWORD || item == ModItems.QUARTZ_SWORD) {
                target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 20 * 5, 0));
            }

            // Maces & Spears: bonus knockback / slam impulse
            if (isTierMace(item) || isTierSpear(item)) {
                Vec3 push = target.position().subtract(player.position()).normalize();
                double strength = item == ModItems.DEBRIS_MACE ? 1.45 : (isTierMace(item) ? 0.95 : 0.75);
                target.push(push.x * strength, 0.32, push.z * strength);
                target.hurtMarked = true;
            }

            // Axes: cleave pressure
            if (isTierAxe(item)) {
                target.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 20 * 3, 0));
            }

            return InteractionResult.PASS;
        });

        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack stack = player.getItemInHand(hand);
            Item item = stack.getItem();

            if (isTierWindCharge(item)) {
                if (!level.isClientSide()) {
                    launchWindDash(player, level, item);
                    if (!player.getAbilities().instabuild) {
                        stack.shrink(1);
                    }
                    player.getCooldowns().addCooldown(stack, 20);
                }
                return InteractionResult.SUCCESS;
            }

            if (isTierShield(item)) {
                if (!level.isClientSide()) {
                    player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 3, item == ModItems.DEBRIS_SHIELD ? 2 : 1, true, false));
                    player.getCooldowns().addCooldown(stack, 60);
                }
                return InteractionResult.SUCCESS;
            }

            return InteractionResult.PASS;
        });
    }

    private static void launchWindDash(Player player, Level level, Item item) {
        double power = item == ModItems.INFERNAL_WIND_CHARGE ? 1.85 : 1.25;
        Vec3 look = player.getLookAngle();
        player.setDeltaMovement(look.x * power, Math.max(0.55, look.y * power + 0.35), look.z * power);
        player.hurtMarked = true;
        player.resetFallDistance();
        level.playSound(null, player.blockPosition(), SoundEvents.WIND_CHARGE_BURST.value(), SoundSource.PLAYERS, 1.0f, 1.0f);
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

    private static boolean isTierShield(Item item) {
        return item == ModItems.COAL_SHIELD || item == ModItems.COPPER_SHIELD || item == ModItems.IRON_SHIELD
                || item == ModItems.GOLD_SHIELD || item == ModItems.REDSTONE_SHIELD || item == ModItems.LAPIS_SHIELD
                || item == ModItems.EMERALD_SHIELD || item == ModItems.DIAMOND_SHIELD || item == ModItems.QUARTZ_SHIELD
                || item == ModItems.DEBRIS_SHIELD;
    }

    private static boolean isTierWindCharge(Item item) {
        return item == ModItems.COAL_WIND_CHARGE || item == ModItems.STORM_WIND_CHARGE
                || item == ModItems.STEEL_WIND_CHARGE || item == ModItems.GILDED_WIND_CHARGE
                || item == ModItems.PULSE_WIND_CHARGE || item == ModItems.ARCANE_WIND_CHARGE
                || item == ModItems.VERDANT_WIND_CHARGE || item == ModItems.DIAMOND_WIND_CHARGE
                || item == ModItems.RIFT_WIND_CHARGE || item == ModItems.INFERNAL_WIND_CHARGE;
    }
}
