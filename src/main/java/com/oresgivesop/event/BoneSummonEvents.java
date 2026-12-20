package com.oresgivesop.event;

import com.oresgivesop.entity.ModEntities;
import com.oresgivesop.item.ModItems;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class BoneSummonEvents {
    public static void register() {
        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack stack = player.getItemInHand(hand);
            EntityType<? extends TamableAnimal> dogType = getDogType(stack.getItem());
            if (dogType == null) {
                return InteractionResult.PASS;
            }

            if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer)) {
                return InteractionResult.SUCCESS;
            }

            ServerLevel serverLevel = serverPlayer.level();
            TamableAnimal companion = dogType.create(serverLevel, EntitySpawnReason.EVENT);
            if (companion == null) {
                return InteractionResult.PASS;
            }

            companion.snapTo(
                    serverPlayer.getX() + 1.2,
                    serverPlayer.getY(),
                    serverPlayer.getZ() + 1.2,
                    serverPlayer.getYRot(),
                    0.0F
            );
            companion.tame(serverPlayer);
            companion.setCustomName(Component.literal(serverPlayer.getName().getString() + "'s Ore Dog"));
            companion.setCustomNameVisible(false);
            serverLevel.addFreshEntity(companion);

            level.playSound(null, serverPlayer.blockPosition(), net.minecraft.core.registries.BuiltInRegistries.SOUND_EVENT.getValue(net.minecraft.resources.Identifier.withDefaultNamespace("entity.wolf.growl")), SoundSource.PLAYERS, 1.0F, 1.0F);
            player.getCooldowns().addCooldown(stack, 20 * 10);

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }

            return InteractionResult.SUCCESS;
        });
    }

    private static EntityType<? extends TamableAnimal> getDogType(Item item) {
        if (item == ModItems.COAL_BONE) return ModEntities.COAL_DOG;
        if (item == ModItems.COPPER_BONE) return ModEntities.COPPER_DOG;
        if (item == ModItems.IRON_BONE) return ModEntities.IRON_DOG;
        if (item == ModItems.GOLD_BONE) return ModEntities.GOLD_DOG;
        if (item == ModItems.REDSTONE_BONE) return ModEntities.REDSTONE_DOG;
        if (item == ModItems.LAPIS_BONE) return ModEntities.LAPIS_DOG;
        if (item == ModItems.EMERALD_BONE) return ModEntities.EMERALD_DOG;
        if (item == ModItems.DIAMOND_BONE) return ModEntities.DIAMOND_DOG;
        if (item == ModItems.QUARTZ_BONE) return ModEntities.QUARTZ_DOG;
        if (item == ModItems.DEBRIS_BONE) return ModEntities.DEBRIS_DOG;
        return null;
    }
}
