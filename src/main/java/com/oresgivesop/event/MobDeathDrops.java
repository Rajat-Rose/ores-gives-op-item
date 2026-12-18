package com.oresgivesop.event;

import com.oresgivesop.entity.ModEntities;
import com.oresgivesop.item.ModItems;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;

/**
 * Rare armor-only drops from hostile ore mobs.
 * Does not interact with block breaking or ore rewards.
 */
public final class MobDeathDrops {

    private static final float ARMOR_DROP_CHANCE = 0.12F;

    private MobDeathDrops() {
    }

    public static void register() {
        ServerLivingEntityEvents.AFTER_DEATH.register(MobDeathDrops::afterDeath);
    }

    private static void afterDeath(
            LivingEntity entity,
            net.minecraft.world.damagesource.DamageSource source
    ) {
        if (!(entity.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        List<Item> tierArmor = armorFor(entity);

        if (tierArmor.isEmpty()) {
            return;
        }

        if (entity.getRandom().nextFloat() >= ARMOR_DROP_CHANCE) {
            return;
        }

        Item selected = tierArmor.get(
                entity.getRandom().nextInt(tierArmor.size())
        );

        entity.spawnAtLocation(serverLevel, new ItemStack(selected));
    }

    private static List<Item> armorFor(LivingEntity entity) {
        var type = entity.getType();

        // Tier 1: Coal
        if (type == ModEntities.EMBER_STALKER
                || type == ModEntities.CINDER_BRUTE
                || type == ModEntities.ASH_SPITTER) {
            return List.of(
                    ModItems.COAL_HELMET,
                    ModItems.COAL_CHESTPLATE,
                    ModItems.COAL_LEGGINGS,
                    ModItems.COAL_BOOTS
            );
        }

        // Tier 2: Copper
        if (type == ModEntities.SPARK_HOUND
                || type == ModEntities.VOLT_GOLEM
                || type == ModEntities.STATIC_WISP) {
            return List.of(
                    ModItems.COPPER_HELMET,
                    ModItems.COPPER_CHESTPLATE,
                    ModItems.COPPER_LEGGINGS,
                    ModItems.COPPER_BOOTS
            );
        }

        // Tier 3: Iron
        if (type == ModEntities.RIVET_BRUISER
                || type == ModEntities.SCRAP_RUNNER
                || type == ModEntities.ANVIL_WARDEN) {
            return List.of(
                    ModItems.IRON_HELMET,
                    ModItems.IRON_CHESTPLATE,
                    ModItems.IRON_LEGGINGS,
                    ModItems.IRON_BOOTS
            );
        }

        // Tier 4: Gold
        if (type == ModEntities.GILDED_THIEF
                || type == ModEntities.AVARICE_KNIGHT
                || type == ModEntities.MIDAS_PHANTOM) {
            return List.of(
                    ModItems.GOLD_HELMET,
                    ModItems.GOLD_CHESTPLATE,
                    ModItems.GOLD_LEGGINGS,
                    ModItems.GOLD_BOOTS
            );
        }

        // Tier 5: Redstone
        if (type == ModEntities.OVERCLOCK_CHARGER
                || type == ModEntities.PULSE_CASTER
                || type == ModEntities.CIRCUIT_CRAWLER) {
            return List.of(
                    ModItems.REDSTONE_HELMET,
                    ModItems.REDSTONE_CHESTPLATE,
                    ModItems.REDSTONE_LEGGINGS,
                    ModItems.REDSTONE_BOOTS
            );
        }

        // Tier 6: Lapis
        if (type == ModEntities.ARCANE_ACOLYTE
                || type == ModEntities.RUNIC_STALKER
                || type == ModEntities.SAPPHIRE_GUARDIAN) {
            return List.of(
                    ModItems.LAPIS_HELMET,
                    ModItems.LAPIS_CHESTPLATE,
                    ModItems.LAPIS_LEGGINGS,
                    ModItems.LAPIS_BOOTS
            );
        }

        // Tier 7: Emerald
        if (type == ModEntities.VENOM_RAIDER
                || type == ModEntities.BLIGHT_BRUTE
                || type == ModEntities.SHARD_SPITTER) {
            return List.of(
                    ModItems.EMERALD_HELMET,
                    ModItems.EMERALD_CHESTPLATE,
                    ModItems.EMERALD_LEGGINGS,
                    ModItems.EMERALD_BOOTS
            );
        }

        // Tier 8: Diamond
        if (type == ModEntities.CRYSTAL_STALKER
                || type == ModEntities.DIAMOND_COLOSSUS
                || type == ModEntities.PRISM_STRIKER) {
            return List.of(
                    ModItems.DIAMOND_HELMET,
                    ModItems.DIAMOND_CHESTPLATE,
                    ModItems.DIAMOND_LEGGINGS,
                    ModItems.DIAMOND_BOOTS
            );
        }

        // Tier 9: Quartz
        if (type == ModEntities.RIFT_LURKER
                || type == ModEntities.QUARTZ_REAVER
                || type == ModEntities.SOUL_WRAITH) {
            return List.of(
                    ModItems.QUARTZ_HELMET,
                    ModItems.QUARTZ_CHESTPLATE,
                    ModItems.QUARTZ_LEGGINGS,
                    ModItems.QUARTZ_BOOTS
            );
        }

        // Tier 10: Ancient Debris
        if (type == ModEntities.INFERNAL_JUGGERNAUT
                || type == ModEntities.ABYSSAL_RAVAGER
                || type == ModEntities.MAGMA_PYROMANCER) {
            return List.of(
                    ModItems.DEBRIS_HELMET,
                    ModItems.DEBRIS_CHESTPLATE,
                    ModItems.DEBRIS_LEGGINGS,
                    ModItems.DEBRIS_BOOTS
            );
        }

        return List.of();
    }
}
