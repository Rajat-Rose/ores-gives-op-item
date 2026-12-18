package com.oresgivesop.event;

import com.oresgivesop.item.ModItems;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Wolf;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public class OreDropEvents {
    private record TierPool(
            int tier,
            Item food,
            Item bone,
            Item windCharge,
            List<Item> gearPool,
            List<EntityType<?>> hostileMobs
    ) {}

    public static void register() {
        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, blockEntity) -> {
            if (level.isClientSide() || !(player instanceof ServerPlayer serverPlayer)) {
                return;
            }
            if (serverPlayer.getAbilities().instabuild) {
                return;
            }

            TierPool pool = resolveTierPool(state);
            if (pool == null) {
                return;
            }

            ServerLevel serverLevel = (ServerLevel) level;
            RandomSource random = serverLevel.getRandom();

            // Single exclusive roll:
            // 0..24: 16 food | 25..44: 8 bones | 45..64: 10 wind charges
            // 65..81: 1 gear/totem item | 82..91: 1 hostile mob | 92..99: 1 tamed ore dog
            int roll = random.nextInt(100);
            if (roll < 25) {
                spawnItemStack(serverLevel, pos, new ItemStack(pool.food(), 16));
            } else if (roll < 45) {
                spawnItemStack(serverLevel, pos, new ItemStack(pool.bone(), 8));
            } else if (roll < 65) {
                spawnItemStack(serverLevel, pos, new ItemStack(pool.windCharge(), 10));
            } else if (roll < 82) {
                Item picked = pool.gearPool().get(random.nextInt(pool.gearPool().size()));
                spawnItemStack(serverLevel, pos, new ItemStack(picked, 1));
            } else if (roll < 92) {
                spawnSingleHostileMob(serverLevel, pos, pool, random);
            } else {
                spawnSingleTamedDog(serverLevel, serverPlayer, pos, pool.tier());
            }
        });
    }

    private static void spawnItemStack(ServerLevel level, BlockPos pos, ItemStack stack) {
        ItemEntity entity = new ItemEntity(
                level,
                pos.getX() + 0.5,
                pos.getY() + 0.5,
                pos.getZ() + 0.5,
                stack
        );
        entity.setDefaultPickUpDelay();
        level.addFreshEntity(entity);
    }

    private static void spawnSingleHostileMob(ServerLevel level, BlockPos pos, TierPool pool, RandomSource random) {
        List<EntityType<?>> mobs = pool.hostileMobs();
        if (mobs.isEmpty()) {
            return;
        }
        EntityType<?> type = mobs.get(random.nextInt(mobs.size()));
        var mob = type.create(level, EntitySpawnReason.EVENT);
        if (mob == null) {
            return;
        }
        mob.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, random.nextFloat() * 360.0F, 0.0F);
        level.addFreshEntity(mob);
    }

    private static void spawnSingleTamedDog(ServerLevel level, ServerPlayer owner, BlockPos pos, int tier) {
        Wolf dog = EntityType.WOLF.create(level, EntitySpawnReason.EVENT);
        if (dog == null) {
            return;
        }
        dog.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, owner.getYRot(), 0.0F);
        if (dog instanceof TamableAnimal tamable) {
            tamable.tame(owner);
        }

        double maxHealth = 20.0 + (tier * 8.0);
        double attackDamage = 4.0 + (tier * 2.5);
        double movementSpeed = 0.30 + (tier * 0.015);

        if (dog.getAttribute(Attributes.MAX_HEALTH) != null) {
            dog.getAttribute(Attributes.MAX_HEALTH).setBaseValue(maxHealth);
            dog.setHealth((float) maxHealth);
        }
        if (dog.getAttribute(Attributes.ATTACK_DAMAGE) != null) {
            dog.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(attackDamage);
        }
        if (dog.getAttribute(Attributes.MOVEMENT_SPEED) != null) {
            dog.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(movementSpeed);
        }

        dog.setCustomName(Component.literal(owner.getName().getString() + "'s Tier " + tier + " Dog"));
        dog.setCustomNameVisible(false);

        if (tier >= 4) {
            dog.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 300, 0, true, false));
        }
        if (tier >= 7) {
            dog.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 20 * 300, 1, true, false));
        }
        if (tier == 10) {
            dog.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 300, 2, true, false));
            dog.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 20 * 300, 1, true, false));
        }

        level.addFreshEntity(dog);
    }

    private static TierPool resolveTierPool(BlockState state) {
        if (state.is(Blocks.COAL_ORE) || state.is(Blocks.DEEPSLATE_COAL_ORE)) {
            return new TierPool(
                    1,
                    ModItems.SMOKED_COAL_STEAK,
                    ModItems.COAL_BONE,
                    ModItems.COAL_WIND_CHARGE,
                    List.of(ModItems.COAL_HELMET, ModItems.COAL_CHESTPLATE, ModItems.COAL_LEGGINGS, ModItems.COAL_BOOTS, ModItems.COAL_SWORD, ModItems.COAL_MACE, ModItems.COAL_TOTEM),
                    List.of(EntityType.ZOMBIE, EntityType.SKELETON)
            );
        }
        if (state.is(Blocks.COPPER_ORE) || state.is(Blocks.DEEPSLATE_COPPER_ORE)) {
            return new TierPool(
                    2,
                    ModItems.CHARGED_COPPER_APPLE,
                    ModItems.COPPER_BONE,
                    ModItems.STORM_WIND_CHARGE,
                    List.of(ModItems.COPPER_HELMET, ModItems.COPPER_CHESTPLATE, ModItems.COPPER_LEGGINGS, ModItems.COPPER_BOOTS, ModItems.COPPER_SWORD, ModItems.COPPER_MACE, ModItems.COPPER_TOTEM),
                    List.of(EntityType.HUSK, EntityType.DROWNED)
            );
        }
        if (state.is(Blocks.IRON_ORE) || state.is(Blocks.DEEPSLATE_IRON_ORE)) {
            return new TierPool(
                    3,
                    ModItems.IRONCLAD_BERRY,
                    ModItems.IRON_BONE,
                    ModItems.STEEL_WIND_CHARGE,
                    List.of(ModItems.IRON_HELMET, ModItems.IRON_CHESTPLATE, ModItems.IRON_LEGGINGS, ModItems.IRON_BOOTS, ModItems.IRON_SWORD, ModItems.IRON_MACE, ModItems.IRON_TOTEM),
                    List.of(EntityType.IRON_GOLEM, EntityType.VINDICATOR)
            );
        }
        if (state.is(Blocks.GOLD_ORE) || state.is(Blocks.DEEPSLATE_GOLD_ORE) || state.is(Blocks.NETHER_GOLD_ORE)) {
            return new TierPool(
                    4,
                    ModItems.GILDED_HONEY_BREAD,
                    ModItems.GOLD_BONE,
                    ModItems.GILDED_WIND_CHARGE,
                    List.of(ModItems.GOLD_HELMET, ModItems.GOLD_CHESTPLATE, ModItems.GOLD_LEGGINGS, ModItems.GOLD_BOOTS, ModItems.GOLD_SWORD, ModItems.GOLD_MACE, ModItems.GOLD_TOTEM),
                    List.of(EntityType.PIGLIN_BRUTE, EntityType.PHANTOM)
            );
        }
        if (state.is(Blocks.REDSTONE_ORE) || state.is(Blocks.DEEPSLATE_REDSTONE_ORE)) {
            return new TierPool(
                    5,
                    ModItems.REDSTONE_ENERGY_CRYSTAL,
                    ModItems.REDSTONE_BONE,
                    ModItems.PULSE_WIND_CHARGE,
                    List.of(ModItems.REDSTONE_HELMET, ModItems.REDSTONE_CHESTPLATE, ModItems.REDSTONE_LEGGINGS, ModItems.REDSTONE_BOOTS, ModItems.REDSTONE_SWORD, ModItems.REDSTONE_MACE, ModItems.REDSTONE_TOTEM),
                    List.of(EntityType.CREEPER, EntityType.WITCH)
            );
        }
        if (state.is(Blocks.LAPIS_ORE) || state.is(Blocks.DEEPSLATE_LAPIS_ORE)) {
            return new TierPool(
                    6,
                    ModItems.ARCANE_LAPIS_TART,
                    ModItems.LAPIS_BONE,
                    ModItems.ARCANE_WIND_CHARGE,
                    List.of(ModItems.LAPIS_HELMET, ModItems.LAPIS_CHESTPLATE, ModItems.LAPIS_LEGGINGS, ModItems.LAPIS_BOOTS, ModItems.LAPIS_SWORD, ModItems.LAPIS_MACE, ModItems.LAPIS_TOTEM),
                    List.of(EntityType.EVOKER, EntityType.ILLUSIONER)
            );
        }
        if (state.is(Blocks.EMERALD_ORE) || state.is(Blocks.DEEPSLATE_EMERALD_ORE)) {
            return new TierPool(
                    7,
                    ModItems.EMERALD_BLESSING_FRUIT,
                    ModItems.EMERALD_BONE,
                    ModItems.VERDANT_WIND_CHARGE,
                    List.of(ModItems.EMERALD_HELMET, ModItems.EMERALD_CHESTPLATE, ModItems.EMERALD_LEGGINGS, ModItems.EMERALD_BOOTS, ModItems.EMERALD_SWORD, ModItems.EMERALD_MACE, ModItems.EMERALD_TOTEM),
                    List.of(EntityType.RAVAGER, EntityType.PILLAGER)
            );
        }
        if (state.is(Blocks.DIAMOND_ORE) || state.is(Blocks.DEEPSLATE_DIAMOND_ORE)) {
            return new TierPool(
                    8,
                    ModItems.BRILLIANT_DIAMOND_FRUIT,
                    ModItems.DIAMOND_BONE,
                    ModItems.DIAMOND_WIND_CHARGE,
                    List.of(ModItems.DIAMOND_HELMET, ModItems.DIAMOND_CHESTPLATE, ModItems.DIAMOND_LEGGINGS, ModItems.DIAMOND_BOOTS, ModItems.DIAMOND_SWORD, ModItems.DIAMOND_MACE, ModItems.DIAMOND_TOTEM),
                    List.of(EntityType.WARDEN, EntityType.VEX)
            );
        }
        if (state.is(Blocks.NETHER_QUARTZ_ORE)) {
            return new TierPool(
                    9,
                    ModItems.QUARTZ_SOUL_CANDY,
                    ModItems.QUARTZ_BONE,
                    ModItems.RIFT_WIND_CHARGE,
                    List.of(ModItems.QUARTZ_HELMET, ModItems.QUARTZ_CHESTPLATE, ModItems.QUARTZ_LEGGINGS, ModItems.QUARTZ_BOOTS, ModItems.QUARTZ_SWORD, ModItems.QUARTZ_MACE, ModItems.QUARTZ_TOTEM),
                    List.of(EntityType.ENDERMAN, EntityType.BREEZE)
            );
        }
        if (state.is(Blocks.ANCIENT_DEBRIS)) {
            return new TierPool(
                    10,
                    ModItems.MAGMA_CORE_AMBROSIA,
                    ModItems.DEBRIS_BONE,
                    ModItems.INFERNAL_WIND_CHARGE,
                    List.of(ModItems.DEBRIS_HELMET, ModItems.DEBRIS_CHESTPLATE, ModItems.DEBRIS_LEGGINGS, ModItems.DEBRIS_BOOTS, ModItems.DEBRIS_SWORD, ModItems.DEBRIS_MACE, ModItems.DEBRIS_TOTEM),
                    List.of(EntityType.WITHER_SKELETON, EntityType.BLAZE)
            );
        }
        return null;
    }
}
