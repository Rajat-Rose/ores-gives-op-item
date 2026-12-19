package com.oresgivesop.entity;

import com.oresgivesop.OresGivesOpMod;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class ModEntities {

    private ModEntities() {
    }

    private static <T extends Entity> EntityType<T> register(
            String path,
            EntityType.EntityFactory<T> factory,
            MobCategory category,
            float width,
            float height) {
        Identifier id = Identifier.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, path);
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id);
        EntityType<T> type = EntityType.Builder.of(factory, category)
                .sized(width, height)
                .build(key);
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, type);
    }

    public static final EntityType<CoalDogEntity> COAL_DOG = register(
            "coal_dog", CoalDogEntity::new, MobCategory.CREATURE, 0.6f, 0.85f);
    public static final EntityType<EmberStalkerEntity> EMBER_STALKER = register(
            "ember_stalker", EmberStalkerEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<CinderBruteEntity> CINDER_BRUTE = register(
            "cinder_brute", CinderBruteEntity::new, MobCategory.MONSTER, 0.8f, 2.2f);
    public static final EntityType<AshSpitterEntity> ASH_SPITTER = register(
            "ash_spitter", AshSpitterEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<CopperDogEntity> COPPER_DOG = register(
            "copper_dog", CopperDogEntity::new, MobCategory.CREATURE, 0.6f, 0.85f);
    public static final EntityType<SparkHoundEntity> SPARK_HOUND = register(
            "spark_hound", SparkHoundEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<VoltGolemEntity> VOLT_GOLEM = register(
            "volt_golem", VoltGolemEntity::new, MobCategory.MONSTER, 0.85f, 2.3f);
    public static final EntityType<StaticWispEntity> STATIC_WISP = register(
            "static_wisp", StaticWispEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<IronDogEntity> IRON_DOG = register(
            "iron_dog", IronDogEntity::new, MobCategory.CREATURE, 0.65f, 0.9f);
    public static final EntityType<RivetBruiserEntity> RIVET_BRUISER = register(
            "rivet_bruiser", RivetBruiserEntity::new, MobCategory.MONSTER, 0.75f, 2.1f);
    public static final EntityType<ScrapRunnerEntity> SCRAP_RUNNER = register(
            "scrap_runner", ScrapRunnerEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<AnvilWardenEntity> ANVIL_WARDEN = register(
            "anvil_warden", AnvilWardenEntity::new, MobCategory.MONSTER, 0.9f, 2.4f);
    public static final EntityType<GoldDogEntity> GOLD_DOG = register(
            "gold_dog", GoldDogEntity::new, MobCategory.CREATURE, 0.6f, 0.85f);
    public static final EntityType<GildedThiefEntity> GILDED_THIEF = register(
            "gilded_thief", GildedThiefEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<AvariceKnightEntity> AVARICE_KNIGHT = register(
            "avarice_knight", AvariceKnightEntity::new, MobCategory.MONSTER, 0.75f, 2.1f);
    public static final EntityType<MidasPhantomEntity> MIDAS_PHANTOM = register(
            "midas_phantom", MidasPhantomEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<RedstoneDogEntity> REDSTONE_DOG = register(
            "redstone_dog", RedstoneDogEntity::new, MobCategory.CREATURE, 0.6f, 0.85f);
    public static final EntityType<OverclockChargerEntity> OVERCLOCK_CHARGER = register(
            "overclock_charger", OverclockChargerEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<PulseCasterEntity> PULSE_CASTER = register(
            "pulse_caster", PulseCasterEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<CircuitCrawlerEntity> CIRCUIT_CRAWLER = register(
            "circuit_crawler", CircuitCrawlerEntity::new, MobCategory.MONSTER, 0.55f, 1.5f);
    public static final EntityType<LapisDogEntity> LAPIS_DOG = register(
            "lapis_dog", LapisDogEntity::new, MobCategory.CREATURE, 0.6f, 0.85f);
    public static final EntityType<ArcaneAcolyteEntity> ARCANE_ACOLYTE = register(
            "arcane_acolyte", ArcaneAcolyteEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<RunicStalkerEntity> RUNIC_STALKER = register(
            "runic_stalker", RunicStalkerEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<SapphireGuardianEntity> SAPPHIRE_GUARDIAN = register(
            "sapphire_guardian", SapphireGuardianEntity::new, MobCategory.MONSTER, 0.8f, 2.2f);
    public static final EntityType<EmeraldDogEntity> EMERALD_DOG = register(
            "emerald_dog", EmeraldDogEntity::new, MobCategory.CREATURE, 0.6f, 0.85f);
    public static final EntityType<VenomRaiderEntity> VENOM_RAIDER = register(
            "venom_raider", VenomRaiderEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<BlightBruteEntity> BLIGHT_BRUTE = register(
            "blight_brute", BlightBruteEntity::new, MobCategory.MONSTER, 0.75f, 2.1f);
    public static final EntityType<ShardSpitterEntity> SHARD_SPITTER = register(
            "shard_spitter", ShardSpitterEntity::new, MobCategory.MONSTER, 0.95f, 2.2f);
    public static final EntityType<DiamondDogEntity> DIAMOND_DOG = register(
            "diamond_dog", DiamondDogEntity::new, MobCategory.CREATURE, 0.6f, 0.85f);
    public static final EntityType<CrystalStalkerEntity> CRYSTAL_STALKER = register(
            "crystal_stalker", CrystalStalkerEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<DiamondColossusEntity> DIAMOND_COLOSSUS = register(
            "diamond_colossus", DiamondColossusEntity::new, MobCategory.MONSTER, 0.75f, 2.1f);
    public static final EntityType<PrismStrikerEntity> PRISM_STRIKER = register(
            "prism_striker", PrismStrikerEntity::new, MobCategory.MONSTER, 0.9f, 2.4f);
    public static final EntityType<QuartzDogEntity> QUARTZ_DOG = register(
            "quartz_dog", QuartzDogEntity::new, MobCategory.CREATURE, 0.6f, 0.85f);
    public static final EntityType<RiftLurkerEntity> RIFT_LURKER = register(
            "rift_lurker", RiftLurkerEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<QuartzReaverEntity> QUARTZ_REAVER = register(
            "quartz_reaver", QuartzReaverEntity::new, MobCategory.MONSTER, 0.75f, 2.1f);
    public static final EntityType<SoulWraithEntity> SOUL_WRAITH = register(
            "soul_wraith", SoulWraithEntity::new, MobCategory.MONSTER, 0.6f, 1.95f);
    public static final EntityType<DebrisDogEntity> DEBRIS_DOG = register(
            "debris_dog", DebrisDogEntity::new, MobCategory.CREATURE, 0.6f, 0.85f);
    public static final EntityType<InfernalJuggernautEntity> INFERNAL_JUGGERNAUT = register(
            "infernal_juggernaut", InfernalJuggernautEntity::new, MobCategory.MONSTER, 1.2f, 2.8f);
    public static final EntityType<AbyssalRavagerEntity> ABYSSAL_RAVAGER = register(
            "abyssal_ravager", AbyssalRavagerEntity::new, MobCategory.MONSTER, 1.0f, 2.2f);
    public static final EntityType<MagmaPyromancerEntity> MAGMA_PYROMANCER = register(
            "magma_pyromancer", MagmaPyromancerEntity::new, MobCategory.MONSTER, 0.7f, 2.0f);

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
        OresGivesOpMod.LOGGER.info("Registered 40 Ores Gives OP entities (30 hostile mobs and 10 Ore Dogs).");
    }
}
