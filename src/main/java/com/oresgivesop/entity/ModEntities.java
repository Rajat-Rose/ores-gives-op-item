package com.oresgivesop.entity;

import com.oresgivesop.OresGivesOpMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final EntityType<CoalDogEntity> COAL_DOG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "coal_dog"),
            EntityType.Builder.of(CoalDogEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.85f)
                    .build(null)
    );

    public static final EntityType<EmberStalkerEntity> EMBER_STALKER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "ember_stalker"),
            EntityType.Builder.of(EmberStalkerEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<CinderBruteEntity> CINDER_BRUTE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "cinder_brute"),
            EntityType.Builder.of(CinderBruteEntity::new, MobCategory.MONSTER)
                    .sized(0.8f, 2.2f)
                    .build(null)
    );

    public static final EntityType<AshSpitterEntity> ASH_SPITTER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "ash_spitter"),
            EntityType.Builder.of(AshSpitterEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<CopperDogEntity> COPPER_DOG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "copper_dog"),
            EntityType.Builder.of(CopperDogEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.85f)
                    .build(null)
    );

    public static final EntityType<SparkHoundEntity> SPARK_HOUND = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "spark_hound"),
            EntityType.Builder.of(SparkHoundEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<VoltGolemEntity> VOLT_GOLEM = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "volt_golem"),
            EntityType.Builder.of(VoltGolemEntity::new, MobCategory.MONSTER)
                    .sized(0.85f, 2.3f)
                    .build(null)
    );

    public static final EntityType<StaticWispEntity> STATIC_WISP = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "static_wisp"),
            EntityType.Builder.of(StaticWispEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<IronDogEntity> IRON_DOG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "iron_dog"),
            EntityType.Builder.of(IronDogEntity::new, MobCategory.CREATURE)
                    .sized(0.65f, 0.9f)
                    .build(null)
    );

    public static final EntityType<RivetBruiserEntity> RIVET_BRUISER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "rivet_bruiser"),
            EntityType.Builder.of(RivetBruiserEntity::new, MobCategory.MONSTER)
                    .sized(0.75f, 2.1f)
                    .build(null)
    );

    public static final EntityType<ScrapRunnerEntity> SCRAP_RUNNER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "scrap_runner"),
            EntityType.Builder.of(ScrapRunnerEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<AnvilWardenEntity> ANVIL_WARDEN = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "anvil_warden"),
            EntityType.Builder.of(AnvilWardenEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 2.4f)
                    .build(null)
    );

    public static final EntityType<GoldDogEntity> GOLD_DOG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "gold_dog"),
            EntityType.Builder.of(GoldDogEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.85f)
                    .build(null)
    );

    public static final EntityType<GildedThiefEntity> GILDED_THIEF = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "gilded_thief"),
            EntityType.Builder.of(GildedThiefEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<AvariceKnightEntity> AVARICE_KNIGHT = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "avarice_knight"),
            EntityType.Builder.of(AvariceKnightEntity::new, MobCategory.MONSTER)
                    .sized(0.75f, 2.1f)
                    .build(null)
    );

    public static final EntityType<MidasPhantomEntity> MIDAS_PHANTOM = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "midas_phantom"),
            EntityType.Builder.of(MidasPhantomEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<RedstoneDogEntity> REDSTONE_DOG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "redstone_dog"),
            EntityType.Builder.of(RedstoneDogEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.85f)
                    .build(null)
    );

    public static final EntityType<OverclockChargerEntity> OVERCLOCK_CHARGER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "overclock_charger"),
            EntityType.Builder.of(OverclockChargerEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<PulseCasterEntity> PULSE_CASTER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "pulse_caster"),
            EntityType.Builder.of(PulseCasterEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<CircuitCrawlerEntity> CIRCUIT_CRAWLER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "circuit_crawler"),
            EntityType.Builder.of(CircuitCrawlerEntity::new, MobCategory.MONSTER)
                    .sized(0.55f, 1.5f)
                    .build(null)
    );

    public static final EntityType<LapisDogEntity> LAPIS_DOG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "lapis_dog"),
            EntityType.Builder.of(LapisDogEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.85f)
                    .build(null)
    );

    public static final EntityType<ArcaneAcolyteEntity> ARCANE_ACOLYTE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "arcane_acolyte"),
            EntityType.Builder.of(ArcaneAcolyteEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<RunicStalkerEntity> RUNIC_STALKER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "runic_stalker"),
            EntityType.Builder.of(RunicStalkerEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<SapphireGuardianEntity> SAPPHIRE_GUARDIAN = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "sapphire_guardian"),
            EntityType.Builder.of(SapphireGuardianEntity::new, MobCategory.MONSTER)
                    .sized(0.8f, 2.2f)
                    .build(null)
    );

    public static final EntityType<EmeraldDogEntity> EMERALD_DOG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "emerald_dog"),
            EntityType.Builder.of(EmeraldDogEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.85f)
                    .build(null)
    );

    public static final EntityType<VenomRaiderEntity> VENOM_RAIDER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "venom_raider"),
            EntityType.Builder.of(VenomRaiderEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<BlightBruteEntity> BLIGHT_BRUTE = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "blight_brute"),
            EntityType.Builder.of(BlightBruteEntity::new, MobCategory.MONSTER)
                    .sized(0.75f, 2.1f)
                    .build(null)
    );

    public static final EntityType<ShardSpitterEntity> SHARD_SPITTER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "shard_spitter"),
            EntityType.Builder.of(ShardSpitterEntity::new, MobCategory.MONSTER)
                    .sized(0.95f, 2.2f)
                    .build(null)
    );

    public static final EntityType<DiamondDogEntity> DIAMOND_DOG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "diamond_dog"),
            EntityType.Builder.of(DiamondDogEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.85f)
                    .build(null)
    );

    public static final EntityType<CrystalStalkerEntity> CRYSTAL_STALKER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "crystal_stalker"),
            EntityType.Builder.of(CrystalStalkerEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<DiamondColossusEntity> DIAMOND_COLOSSUS = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "diamond_colossus"),
            EntityType.Builder.of(DiamondColossusEntity::new, MobCategory.MONSTER)
                    .sized(0.75f, 2.1f)
                    .build(null)
    );

    public static final EntityType<PrismStrikerEntity> PRISM_STRIKER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "prism_striker"),
            EntityType.Builder.of(PrismStrikerEntity::new, MobCategory.MONSTER)
                    .sized(0.9f, 2.4f)
                    .build(null)
    );

    public static final EntityType<QuartzDogEntity> QUARTZ_DOG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "quartz_dog"),
            EntityType.Builder.of(QuartzDogEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.85f)
                    .build(null)
    );

    public static final EntityType<RiftLurkerEntity> RIFT_LURKER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "rift_lurker"),
            EntityType.Builder.of(RiftLurkerEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<QuartzReaverEntity> QUARTZ_REAVER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "quartz_reaver"),
            EntityType.Builder.of(QuartzReaverEntity::new, MobCategory.MONSTER)
                    .sized(0.75f, 2.1f)
                    .build(null)
    );

    public static final EntityType<SoulWraithEntity> SOUL_WRAITH = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "soul_wraith"),
            EntityType.Builder.of(SoulWraithEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f)
                    .build(null)
    );

    public static final EntityType<DebrisDogEntity> DEBRIS_DOG = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "debris_dog"),
            EntityType.Builder.of(DebrisDogEntity::new, MobCategory.CREATURE)
                    .sized(0.6f, 0.85f)
                    .build(null)
    );

    public static final EntityType<InfernalJuggernautEntity> INFERNAL_JUGGERNAUT = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "infernal_juggernaut"),
            EntityType.Builder.of(InfernalJuggernautEntity::new, MobCategory.MONSTER)
                    .sized(1.2f, 2.8f)
                    .build(null)
    );

    public static final EntityType<AbyssalRavagerEntity> ABYSSAL_RAVAGER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "abyssal_ravager"),
            EntityType.Builder.of(AbyssalRavagerEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 2.2f)
                    .build(null)
    );

    public static final EntityType<MagmaPyromancerEntity> MAGMA_PYROMANCER = Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "magma_pyromancer"),
            EntityType.Builder.of(MagmaPyromancerEntity::new, MobCategory.MONSTER)
                    .sized(0.7f, 2.0f)
                    .build(null)
    );

    public static void registerEntities() {
        FabricDefaultAttributeRegistry.register(COAL_DOG, CoalDogEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(EMBER_STALKER, EmberStalkerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CINDER_BRUTE, CinderBruteEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ASH_SPITTER, AshSpitterEntity.createAttributes());

        FabricDefaultAttributeRegistry.register(COPPER_DOG, CopperDogEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SPARK_HOUND, SparkHoundEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(VOLT_GOLEM, VoltGolemEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(STATIC_WISP, StaticWispEntity.createAttributes());

        FabricDefaultAttributeRegistry.register(IRON_DOG, IronDogEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(RIVET_BRUISER, RivetBruiserEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SCRAP_RUNNER, ScrapRunnerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ANVIL_WARDEN, AnvilWardenEntity.createAttributes());

        FabricDefaultAttributeRegistry.register(GOLD_DOG, GoldDogEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(GILDED_THIEF, GildedThiefEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(AVARICE_KNIGHT, AvariceKnightEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(MIDAS_PHANTOM, MidasPhantomEntity.createAttributes());

        FabricDefaultAttributeRegistry.register(REDSTONE_DOG, RedstoneDogEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(OVERCLOCK_CHARGER, OverclockChargerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(PULSE_CASTER, PulseCasterEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CIRCUIT_CRAWLER, CircuitCrawlerEntity.createAttributes());

        FabricDefaultAttributeRegistry.register(LAPIS_DOG, LapisDogEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ARCANE_ACOLYTE, ArcaneAcolyteEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(RUNIC_STALKER, RunicStalkerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SAPPHIRE_GUARDIAN, SapphireGuardianEntity.createAttributes());

        FabricDefaultAttributeRegistry.register(EMERALD_DOG, EmeraldDogEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(VENOM_RAIDER, VenomRaiderEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BLIGHT_BRUTE, BlightBruteEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SHARD_SPITTER, ShardSpitterEntity.createAttributes());

        FabricDefaultAttributeRegistry.register(DIAMOND_DOG, DiamondDogEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(CRYSTAL_STALKER, CrystalStalkerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(DIAMOND_COLOSSUS, DiamondColossusEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(PRISM_STRIKER, PrismStrikerEntity.createAttributes());

        FabricDefaultAttributeRegistry.register(QUARTZ_DOG, QuartzDogEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(RIFT_LURKER, RiftLurkerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(QUARTZ_REAVER, QuartzReaverEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(SOUL_WRAITH, SoulWraithEntity.createAttributes());

        FabricDefaultAttributeRegistry.register(DEBRIS_DOG, DebrisDogEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(INFERNAL_JUGGERNAUT, InfernalJuggernautEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ABYSSAL_RAVAGER, AbyssalRavagerEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(MAGMA_PYROMANCER, MagmaPyromancerEntity.createAttributes());
        OresGivesOpMod.LOGGER.info("Registering Ores Gives OP entities...");
    }
}
