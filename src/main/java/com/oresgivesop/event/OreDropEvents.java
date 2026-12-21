package com.oresgivesop.event;

import com.oresgivesop.entity.ModEntities;
import com.oresgivesop.item.ModItems;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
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
            List<EntityType<?>> hostileMobs,
            EntityType<? extends TamableAnimal> dogType
    ) {}

    public static void register() {
        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, blockEntity) -> {
            if (level.isClientSide() || ToolFoodEvents.isAreaBreakInProgress()
                    || !(player instanceof ServerPlayer serverPlayer)) {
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

            // Exactly one exclusive roll per eligible ore break; never add a second reward listener.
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
                spawnSingleTamedDog(serverLevel, serverPlayer, pos, pool);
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

        mob.snapTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, random.nextFloat() * 360.0F, 0.0F);
        level.addFreshEntity(mob);
    }

    private static void spawnSingleTamedDog(ServerLevel level, ServerPlayer owner, BlockPos pos, TierPool pool) {
        TamableAnimal dog = pool.dogType().create(level, EntitySpawnReason.EVENT);
        if (dog == null) {
            return;
        }

        dog.snapTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, owner.getYRot(), 0.0F);
        dog.tame(owner);
        dog.setCustomName(Component.literal(owner.getName().getString() + "'s Tier " + pool.tier() + " Ore Dog"));
        dog.setCustomNameVisible(false);
        level.addFreshEntity(dog);
    }

    private static TierPool resolveTierPool(BlockState state) {
        if (state.is(Blocks.COAL_ORE) || state.is(Blocks.DEEPSLATE_COAL_ORE)) {
            return new TierPool(1, ModItems.SMOKED_COAL_STEAK, ModItems.COAL_BONE, ModItems.COAL_WIND_CHARGE,
                    List.of(ModItems.COAL_HELMET, ModItems.COAL_CHESTPLATE, ModItems.COAL_LEGGINGS, ModItems.COAL_BOOTS, ModItems.COAL_SWORD, ModItems.COAL_MACE, ModItems.COAL_TOTEM),
                    List.of(ModEntities.EMBER_STALKER, ModEntities.CINDER_BRUTE, ModEntities.ASH_SPITTER), ModEntities.COAL_DOG);
        }
        if (state.is(Blocks.COPPER_ORE) || state.is(Blocks.DEEPSLATE_COPPER_ORE)) {
            return new TierPool(2, ModItems.CHARGED_COPPER_APPLE, ModItems.COPPER_BONE, ModItems.STORM_WIND_CHARGE,
                    List.of(ModItems.COPPER_HELMET, ModItems.COPPER_CHESTPLATE, ModItems.COPPER_LEGGINGS, ModItems.COPPER_BOOTS, ModItems.COPPER_SWORD, ModItems.COPPER_MACE, ModItems.COPPER_TOTEM),
                    List.of(ModEntities.SPARK_HOUND, ModEntities.VOLT_GOLEM, ModEntities.STATIC_WISP), ModEntities.COPPER_DOG);
        }
        if (state.is(Blocks.IRON_ORE) || state.is(Blocks.DEEPSLATE_IRON_ORE)) {
            return new TierPool(3, ModItems.IRONCLAD_BERRY, ModItems.IRON_BONE, ModItems.STEEL_WIND_CHARGE,
                    List.of(ModItems.IRON_HELMET, ModItems.IRON_CHESTPLATE, ModItems.IRON_LEGGINGS, ModItems.IRON_BOOTS, ModItems.IRON_SWORD, ModItems.IRON_MACE, ModItems.IRON_TOTEM),
                    List.of(ModEntities.RIVET_BRUISER, ModEntities.SCRAP_RUNNER, ModEntities.ANVIL_WARDEN), ModEntities.IRON_DOG);
        }
        if (state.is(Blocks.GOLD_ORE) || state.is(Blocks.DEEPSLATE_GOLD_ORE) || state.is(Blocks.NETHER_GOLD_ORE)) {
            return new TierPool(4, ModItems.GILDED_HONEY_BREAD, ModItems.GOLD_BONE, ModItems.GILDED_WIND_CHARGE,
                    List.of(ModItems.GOLD_HELMET, ModItems.GOLD_CHESTPLATE, ModItems.GOLD_LEGGINGS, ModItems.GOLD_BOOTS, ModItems.GOLD_SWORD, ModItems.GOLD_MACE, ModItems.GOLD_TOTEM),
                    List.of(ModEntities.GILDED_THIEF, ModEntities.AVARICE_KNIGHT, ModEntities.MIDAS_PHANTOM), ModEntities.GOLD_DOG);
        }
        if (state.is(Blocks.REDSTONE_ORE) || state.is(Blocks.DEEPSLATE_REDSTONE_ORE)) {
            return new TierPool(5, ModItems.REDSTONE_ENERGY_CRYSTAL, ModItems.REDSTONE_BONE, ModItems.PULSE_WIND_CHARGE,
                    List.of(ModItems.REDSTONE_HELMET, ModItems.REDSTONE_CHESTPLATE, ModItems.REDSTONE_LEGGINGS, ModItems.REDSTONE_BOOTS, ModItems.REDSTONE_SWORD, ModItems.REDSTONE_MACE, ModItems.REDSTONE_TOTEM),
                    List.of(ModEntities.OVERCLOCK_CHARGER, ModEntities.PULSE_CASTER, ModEntities.CIRCUIT_CRAWLER), ModEntities.REDSTONE_DOG);
        }
        if (state.is(Blocks.LAPIS_ORE) || state.is(Blocks.DEEPSLATE_LAPIS_ORE)) {
            return new TierPool(6, ModItems.ARCANE_LAPIS_TART, ModItems.LAPIS_BONE, ModItems.ARCANE_WIND_CHARGE,
                    List.of(ModItems.LAPIS_HELMET, ModItems.LAPIS_CHESTPLATE, ModItems.LAPIS_LEGGINGS, ModItems.LAPIS_BOOTS, ModItems.LAPIS_SWORD, ModItems.LAPIS_MACE, ModItems.LAPIS_TOTEM),
                    List.of(ModEntities.ARCANE_ACOLYTE, ModEntities.RUNIC_STALKER, ModEntities.SAPPHIRE_GUARDIAN), ModEntities.LAPIS_DOG);
        }
        if (state.is(Blocks.EMERALD_ORE) || state.is(Blocks.DEEPSLATE_EMERALD_ORE)) {
            return new TierPool(7, ModItems.EMERALD_BLESSING_FRUIT, ModItems.EMERALD_BONE, ModItems.VERDANT_WIND_CHARGE,
                    List.of(ModItems.EMERALD_HELMET, ModItems.EMERALD_CHESTPLATE, ModItems.EMERALD_LEGGINGS, ModItems.EMERALD_BOOTS, ModItems.EMERALD_SWORD, ModItems.EMERALD_MACE, ModItems.EMERALD_TOTEM),
                    List.of(ModEntities.VENOM_RAIDER, ModEntities.BLIGHT_BRUTE, ModEntities.SHARD_SPITTER), ModEntities.EMERALD_DOG);
        }
        if (state.is(Blocks.DIAMOND_ORE) || state.is(Blocks.DEEPSLATE_DIAMOND_ORE)) {
            return new TierPool(8, ModItems.BRILLIANT_DIAMOND_FRUIT, ModItems.DIAMOND_BONE, ModItems.DIAMOND_WIND_CHARGE,
                    List.of(ModItems.DIAMOND_HELMET, ModItems.DIAMOND_CHESTPLATE, ModItems.DIAMOND_LEGGINGS, ModItems.DIAMOND_BOOTS, ModItems.DIAMOND_SWORD, ModItems.DIAMOND_MACE, ModItems.DIAMOND_TOTEM),
                    List.of(ModEntities.CRYSTAL_STALKER, ModEntities.DIAMOND_COLOSSUS, ModEntities.PRISM_STRIKER), ModEntities.DIAMOND_DOG);
        }
        if (state.is(Blocks.NETHER_QUARTZ_ORE)) {
            return new TierPool(9, ModItems.QUARTZ_SOUL_CANDY, ModItems.QUARTZ_BONE, ModItems.RIFT_WIND_CHARGE,
                    List.of(ModItems.QUARTZ_HELMET, ModItems.QUARTZ_CHESTPLATE, ModItems.QUARTZ_LEGGINGS, ModItems.QUARTZ_BOOTS, ModItems.QUARTZ_SWORD, ModItems.QUARTZ_MACE, ModItems.QUARTZ_TOTEM),
                    List.of(ModEntities.RIFT_LURKER, ModEntities.QUARTZ_REAVER, ModEntities.SOUL_WRAITH), ModEntities.QUARTZ_DOG);
        }
        if (state.is(Blocks.ANCIENT_DEBRIS)) {
            return new TierPool(10, ModItems.MAGMA_CORE_AMBROSIA, ModItems.DEBRIS_BONE, ModItems.INFERNAL_WIND_CHARGE,
                    List.of(ModItems.DEBRIS_HELMET, ModItems.DEBRIS_CHESTPLATE, ModItems.DEBRIS_LEGGINGS, ModItems.DEBRIS_BOOTS, ModItems.DEBRIS_SWORD, ModItems.DEBRIS_MACE, ModItems.DEBRIS_TOTEM),
                    List.of(ModEntities.INFERNAL_JUGGERNAUT, ModEntities.ABYSSAL_RAVAGER, ModEntities.MAGMA_PYROMANCER), ModEntities.DEBRIS_DOG);
        }
        return null;
    }
}
