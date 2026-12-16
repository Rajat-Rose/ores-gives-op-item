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

    public static void registerEntities() {
        FabricDefaultAttributeRegistry.register(COAL_DOG, CoalDogEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(EMBER_STALKER, EmberStalkerEntity.createAttributes());
        OresGivesOpMod.LOGGER.info("Registering Ores Gives OP entities...");
    }
}
