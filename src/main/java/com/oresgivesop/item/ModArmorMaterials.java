package com.oresgivesop.item;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

/** Custom equipment asset keys while preserving each tier\'s previous vanilla material statistics. */
public final class ModArmorMaterials {
    private ModArmorMaterials() {}

    public static final ResourceKey<EquipmentAsset> COAL_ASSET = EquipmentAssets.createId("coal");
    public static final ResourceKey<EquipmentAsset> COPPER_ASSET = EquipmentAssets.createId("copper");
    public static final ResourceKey<EquipmentAsset> IRON_ASSET = EquipmentAssets.createId("iron_ore");
    public static final ResourceKey<EquipmentAsset> GOLD_ASSET = EquipmentAssets.createId("gold_ore");
    public static final ResourceKey<EquipmentAsset> REDSTONE_ASSET = EquipmentAssets.createId("redstone");
    public static final ResourceKey<EquipmentAsset> LAPIS_ASSET = EquipmentAssets.createId("lapis");
    public static final ResourceKey<EquipmentAsset> EMERALD_ASSET = EquipmentAssets.createId("emerald");
    public static final ResourceKey<EquipmentAsset> DIAMOND_ASSET = EquipmentAssets.createId("diamond_ore");
    public static final ResourceKey<EquipmentAsset> QUARTZ_ASSET = EquipmentAssets.createId("quartz");
    public static final ResourceKey<EquipmentAsset> DEBRIS_ASSET = EquipmentAssets.createId("ancient_debris");

    private static ArmorMaterial withAsset(ArmorMaterial original, ResourceKey<EquipmentAsset> asset) {
        return new ArmorMaterial(original.durability(), original.defense(), original.enchantmentValue(),
                original.equipSound(), original.toughness(), original.knockbackResistance(),
                original.repairIngredient(), asset);
    }

    public static final ArmorMaterial COAL = withAsset(ArmorMaterials.LEATHER, COAL_ASSET);
    public static final ArmorMaterial COPPER = withAsset(ArmorMaterials.CHAINMAIL, COPPER_ASSET);
    public static final ArmorMaterial IRON = withAsset(ArmorMaterials.IRON, IRON_ASSET);
    public static final ArmorMaterial GOLD = withAsset(ArmorMaterials.GOLD, GOLD_ASSET);
    public static final ArmorMaterial REDSTONE = withAsset(ArmorMaterials.IRON, REDSTONE_ASSET);
    public static final ArmorMaterial LAPIS = withAsset(ArmorMaterials.IRON, LAPIS_ASSET);
    public static final ArmorMaterial EMERALD = withAsset(ArmorMaterials.DIAMOND, EMERALD_ASSET);
    public static final ArmorMaterial DIAMOND = withAsset(ArmorMaterials.DIAMOND, DIAMOND_ASSET);
    public static final ArmorMaterial QUARTZ = withAsset(ArmorMaterials.NETHERITE, QUARTZ_ASSET);
    public static final ArmorMaterial DEBRIS = withAsset(ArmorMaterials.NETHERITE, DEBRIS_ASSET);
}
