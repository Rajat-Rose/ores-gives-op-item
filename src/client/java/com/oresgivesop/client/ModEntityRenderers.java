package com.oresgivesop.client;

import com.oresgivesop.entity.ModEntities;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.SkeletonRenderer;
import net.minecraft.client.renderer.entity.WolfRenderer;
import net.minecraft.client.renderer.entity.ZombieRenderer;

public class ModEntityRenderers {
    public static void register() {
        // Tier 1: Coal
        EntityRenderers.register(ModEntities.COAL_DOG, WolfRenderer::new);
        EntityRenderers.register(ModEntities.EMBER_STALKER, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.CINDER_BRUTE, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.ASH_SPITTER, ZombieRenderer::new);

        // Tier 2: Copper
        EntityRenderers.register(ModEntities.COPPER_DOG, WolfRenderer::new);
        EntityRenderers.register(ModEntities.SPARK_HOUND, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.VOLT_GOLEM, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.STATIC_WISP, SkeletonRenderer::new);

        // Tier 3: Iron
        EntityRenderers.register(ModEntities.IRON_DOG, WolfRenderer::new);
        EntityRenderers.register(ModEntities.RIVET_BRUISER, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.SCRAP_RUNNER, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.ANVIL_WARDEN, ZombieRenderer::new);

        // Tier 4: Gold
        EntityRenderers.register(ModEntities.GOLD_DOG, WolfRenderer::new);
        EntityRenderers.register(ModEntities.GILDED_THIEF, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.AVARICE_KNIGHT, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.MIDAS_PHANTOM, ZombieRenderer::new);

        // Tier 5: Redstone
        EntityRenderers.register(ModEntities.REDSTONE_DOG, WolfRenderer::new);
        EntityRenderers.register(ModEntities.OVERCLOCK_CHARGER, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.PULSE_CASTER, SkeletonRenderer::new);
        EntityRenderers.register(ModEntities.CIRCUIT_CRAWLER, ZombieRenderer::new);

        // Tier 6: Lapis
        EntityRenderers.register(ModEntities.LAPIS_DOG, WolfRenderer::new);
        EntityRenderers.register(ModEntities.ARCANE_ACOLYTE, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.RUNIC_STALKER, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.SAPPHIRE_GUARDIAN, ZombieRenderer::new);

        // Tier 7: Emerald
        EntityRenderers.register(ModEntities.EMERALD_DOG, WolfRenderer::new);
        EntityRenderers.register(ModEntities.EMERALD_ZEALOT, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.TRADE_WARDEN, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.JADE_RAVAGER, ZombieRenderer::new);

        // Tier 8: Diamond
        EntityRenderers.register(ModEntities.DIAMOND_DOG, WolfRenderer::new);
        EntityRenderers.register(ModEntities.DIAMOND_STALKER, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.FACET_WARDEN, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.PRISM_COLOSSUS, ZombieRenderer::new);

        // Tier 9: Quartz
        EntityRenderers.register(ModEntities.QUARTZ_DOG, WolfRenderer::new);
        EntityRenderers.register(ModEntities.RIFT_LURKER, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.QUARTZ_REAVER, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.SOUL_WRAITH, ZombieRenderer::new);

        // Tier 10: Ancient Debris
        EntityRenderers.register(ModEntities.DEBRIS_DOG, WolfRenderer::new);
        EntityRenderers.register(ModEntities.INFERNAL_JUGGERNAUT, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.ABYSSAL_RAVAGER, ZombieRenderer::new);
        EntityRenderers.register(ModEntities.MAGMA_PYROMANCER, SkeletonRenderer::new);
    }
}
