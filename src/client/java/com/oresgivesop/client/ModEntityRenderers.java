package com.oresgivesop.client;

import com.oresgivesop.OresGivesOpMod;
import com.oresgivesop.client.model.OreDogModel;
import com.oresgivesop.client.model.OreMobModel;
import com.oresgivesop.client.renderer.OreDogRenderer;
import com.oresgivesop.client.renderer.OreMobRenderer;
import com.oresgivesop.entity.*;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;

/** Registers custom model layers and unique-texture renderers for all 40 Ore entities. */
public final class ModEntityRenderers {
    private ModEntityRenderers() {
    }

    public static void register() {
        // Tier 1: Coal
        registerDog(ModEntities.COAL_DOG, "coal_dog");
        registerHostile(ModEntities.EMBER_STALKER, "ember_stalker");
        registerHostile(ModEntities.CINDER_BRUTE, "cinder_brute");
        registerHostile(ModEntities.ASH_SPITTER, "ash_spitter");

        // Tier 2: Copper
        registerDog(ModEntities.COPPER_DOG, "copper_dog");
        registerHostile(ModEntities.SPARK_HOUND, "spark_hound");
        registerHostile(ModEntities.VOLT_GOLEM, "volt_golem");
        registerHostile(ModEntities.STATIC_WISP, "static_wisp");

        // Tier 3: Iron
        registerDog(ModEntities.IRON_DOG, "iron_dog");
        registerHostile(ModEntities.RIVET_BRUISER, "rivet_bruiser");
        registerHostile(ModEntities.SCRAP_RUNNER, "scrap_runner");
        registerHostile(ModEntities.ANVIL_WARDEN, "anvil_warden");

        // Tier 4: Gold
        registerDog(ModEntities.GOLD_DOG, "gold_dog");
        registerHostile(ModEntities.GILDED_THIEF, "gilded_thief");
        registerHostile(ModEntities.AVARICE_KNIGHT, "avarice_knight");
        registerHostile(ModEntities.MIDAS_PHANTOM, "midas_phantom");

        // Tier 5: Redstone
        registerDog(ModEntities.REDSTONE_DOG, "redstone_dog");
        registerHostile(ModEntities.OVERCLOCK_CHARGER, "overclock_charger");
        registerHostile(ModEntities.PULSE_CASTER, "pulse_caster", "pulse_turret");
        registerHostile(ModEntities.CIRCUIT_CRAWLER, "circuit_crawler");

        // Tier 6: Lapis
        registerDog(ModEntities.LAPIS_DOG, "lapis_dog");
        registerHostile(ModEntities.ARCANE_ACOLYTE, "arcane_acolyte");
        registerHostile(ModEntities.RUNIC_STALKER, "runic_stalker");
        registerHostile(ModEntities.SAPPHIRE_GUARDIAN, "sapphire_guardian");

        // Tier 7: Emerald
        registerDog(ModEntities.EMERALD_DOG, "emerald_dog");
        registerHostile(ModEntities.VENOM_RAIDER, "venom_raider");
        registerHostile(ModEntities.BLIGHT_BRUTE, "blight_brute");
        registerHostile(ModEntities.SHARD_SPITTER, "shard_spitter");

        // Tier 8: Diamond
        registerDog(ModEntities.DIAMOND_DOG, "diamond_dog");
        registerHostile(ModEntities.CRYSTAL_STALKER, "crystal_stalker");
        registerHostile(ModEntities.DIAMOND_COLOSSUS, "diamond_colossus");
        registerHostile(ModEntities.PRISM_STRIKER, "prism_striker");

        // Tier 9: Quartz
        registerDog(ModEntities.QUARTZ_DOG, "quartz_dog");
        registerHostile(ModEntities.RIFT_LURKER, "rift_lurker");
        registerHostile(ModEntities.QUARTZ_REAVER, "quartz_reaver");
        registerHostile(ModEntities.SOUL_WRAITH, "soul_wraith");

        // Tier 10: Ancient Debris
        registerDog(ModEntities.DEBRIS_DOG, "debris_dog");
        registerHostile(ModEntities.INFERNAL_JUGGERNAUT, "infernal_juggernaut");
        registerHostile(ModEntities.ABYSSAL_RAVAGER, "abyssal_ravager");
        registerHostile(ModEntities.MAGMA_PYROMANCER, "magma_pyromancer");
    }

    private static <T extends Mob> void registerHostile(EntityType<T> type, String name) {
        registerHostile(type, name, name);
    }

    private static <T extends Mob> void registerHostile(
            EntityType<T> type,
            String entityName,
            String textureName
    ) {
        ModelLayerLocation layer = modelLayer(entityName);

        ModelLayerRegistry.registerModelLayer(
                layer,
                OreMobModel::createBodyLayer
        );

        EntityRenderers.register(
                type,
                context -> new OreMobRenderer<>(context, layer, texture(textureName))
        );
    }

    private static <T extends TamableAnimal> void registerDog(EntityType<T> type, String name) {
        ModelLayerLocation layer = modelLayer(name);

        ModelLayerRegistry.registerModelLayer(
                layer,
                OreDogModel::createBodyLayer
        );

        EntityRenderers.register(
                type,
                context -> new OreDogRenderer<>(context, layer, texture(name))
        );
    }

    private static ModelLayerLocation modelLayer(String name) {
        return new ModelLayerLocation(
                Identifier.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, name),
                "main"
        );
    }

    private static Identifier texture(String name) {
        return Identifier.fromNamespaceAndPath(
                OresGivesOpMod.MOD_ID,
                "textures/entity/" + name + ".png"
        );
    }
}
