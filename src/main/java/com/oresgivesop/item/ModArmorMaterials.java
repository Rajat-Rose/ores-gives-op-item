package com.oresgivesop.item;

import com.oresgivesop.OresGivesOpMod;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

/**
 * Custom equipment asset keys for all ten ore tiers.
 * Each tier preserves its corresponding vanilla armor material statistics.
 */
public final class ModArmorMaterials {

    private ModArmorMaterials() {}

    // Equipment asset keys — names must match the equipment JSON filenames.

    public static final ResourceKey<EquipmentAsset> COAL_ASSET =
            equipmentAsset("coal");

    public static final ResourceKey<EquipmentAsset> COPPER_ASSET =
            equipmentAsset("copper");

    public static final ResourceKey<EquipmentAsset> IRON_ASSET =
            equipmentAsset("iron_ore");

    public static final ResourceKey<EquipmentAsset> GOLD_ASSET =
            equipmentAsset("gold_ore");

    public static final ResourceKey<EquipmentAsset> REDSTONE_ASSET =
            equipmentAsset("redstone");

    public static final ResourceKey<EquipmentAsset> LAPIS_ASSET =
            equipmentAsset("lapis");

    public static final ResourceKey<EquipmentAsset> EMERALD_ASSET =
            equipmentAsset("emerald");

    public static final ResourceKey<EquipmentAsset> DIAMOND_ASSET =
            equipmentAsset("diamond_ore");

    public static final ResourceKey<EquipmentAsset> QUARTZ_ASSET =
            equipmentAsset("quartz");

    public static final ResourceKey<EquipmentAsset> DEBRIS_ASSET =
            equipmentAsset("ancient_debris");

    private static ResourceKey<EquipmentAsset> equipmentAsset(String name) {
        return ResourceKey.create(
                EquipmentAssets.ROOT_ID,
                Identifier.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, name)
        );
    }

    private static ArmorMaterial withAsset(
            ArmorMaterial original,
            ResourceKey<EquipmentAsset> asset
    ) {
        return new ArmorMaterial(
                original.durability(),
                original.defense(),
                original.enchantmentValue(),
                original.equipSound(),
                original.toughness(),
                original.knockbackResistance(),
                original.repairIngredient(),
                asset
        );
    }

    // Tier armor materials.

    public static final ArmorMaterial COAL =
            withAsset(ArmorMaterials.LEATHER, COAL_ASSET);

    public static final ArmorMaterial COPPER =
            withAsset(ArmorMaterials.CHAINMAIL, COPPER_ASSET);

    public static final ArmorMaterial IRON =
            withAsset(ArmorMaterials.IRON, IRON_ASSET);

    public static final ArmorMaterial GOLD =
            withAsset(ArmorMaterials.GOLD, GOLD_ASSET);

    public static final ArmorMaterial REDSTONE =
            withAsset(ArmorMaterials.IRON, REDSTONE_ASSET);

    public static final ArmorMaterial LAPIS =
            withAsset(ArmorMaterials.IRON, LAPIS_ASSET);

    public static final ArmorMaterial EMERALD =
            withAsset(ArmorMaterials.DIAMOND, EMERALD_ASSET);

    public static final ArmorMaterial DIAMOND =
            withAsset(ArmorMaterials.DIAMOND, DIAMOND_ASSET);

    public static final ArmorMaterial QUARTZ =
            withAsset(ArmorMaterials.NETHERITE, QUARTZ_ASSET);

    public static final ArmorMaterial DEBRIS =
            withAsset(ArmorMaterials.NETHERITE, DEBRIS_ASSET);
}
