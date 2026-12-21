package com.oresgivesop.item;

import com.oresgivesop.OresGivesOpMod;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.Map;

public final class ModArmorMaterials {

    private ModArmorMaterials() {}

    public static final ResourceKey<EquipmentAsset> COAL_ASSET = equipmentAsset("coal");
    public static final ResourceKey<EquipmentAsset> COPPER_ASSET = equipmentAsset("copper");
    public static final ResourceKey<EquipmentAsset> IRON_ASSET = equipmentAsset("iron_ore");
    public static final ResourceKey<EquipmentAsset> GOLD_ASSET = equipmentAsset("gold_ore");
    public static final ResourceKey<EquipmentAsset> REDSTONE_ASSET = equipmentAsset("redstone");
    public static final ResourceKey<EquipmentAsset> LAPIS_ASSET = equipmentAsset("lapis");
    public static final ResourceKey<EquipmentAsset> EMERALD_ASSET = equipmentAsset("emerald");
    public static final ResourceKey<EquipmentAsset> DIAMOND_ASSET = equipmentAsset("diamond_ore");
    public static final ResourceKey<EquipmentAsset> QUARTZ_ASSET = equipmentAsset("quartz");
    public static final ResourceKey<EquipmentAsset> DEBRIS_ASSET = equipmentAsset("ancient_debris");

    private static ResourceKey<EquipmentAsset> equipmentAsset(String name) {
        return ResourceKey.create(
                EquipmentAssets.ROOT_ID,
                Identifier.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, name)
        );
    }

    private static ArmorMaterial createMaterial(
            ArmorMaterial original,
            ResourceKey<EquipmentAsset> asset,
            int boots,
            int leggings,
            int chestplate,
            int helmet,
            int enchantmentValue,
            float toughness,
            float knockbackResistance
    ) {
        return new ArmorMaterial(
                original.durability(),
                Map.of(
                        ArmorType.BOOTS, boots,
                        ArmorType.LEGGINGS, leggings,
                        ArmorType.CHESTPLATE, chestplate,
                        ArmorType.HELMET, helmet
                ),
                enchantmentValue,
                original.equipSound(),
                toughness,
                knockbackResistance,
                original.repairIngredient(),
                asset
        );
    }

    public static final ArmorMaterial COAL = createMaterial(
            ArmorMaterials.LEATHER, COAL_ASSET,
            2, 3, 4, 2, 16, 0.1F, 0.02F
    );

    public static final ArmorMaterial COPPER = createMaterial(
            ArmorMaterials.CHAINMAIL, COPPER_ASSET,
            2, 4, 5, 2, 18, 0.2F, 0.04F
    );

    public static final ArmorMaterial IRON = createMaterial(
            ArmorMaterials.IRON, IRON_ASSET,
            3, 5, 7, 3, 20, 0.3F, 0.06F
    );

    public static final ArmorMaterial GOLD = createMaterial(
            ArmorMaterials.GOLD, GOLD_ASSET,
            3, 6, 7, 3, 22, 0.4F, 0.08F
    );

    public static final ArmorMaterial REDSTONE = createMaterial(
            ArmorMaterials.IRON, REDSTONE_ASSET,
            3, 6, 8, 3, 24, 0.5F, 0.10F
    );

    public static final ArmorMaterial LAPIS = createMaterial(
            ArmorMaterials.IRON, LAPIS_ASSET,
            4, 7, 9, 4, 26, 0.6F, 0.12F
    );

    public static final ArmorMaterial EMERALD = createMaterial(
            ArmorMaterials.DIAMOND, EMERALD_ASSET,
            5, 8, 10, 5, 28, 0.8F, 0.15F
    );

    public static final ArmorMaterial DIAMOND = createMaterial(
            ArmorMaterials.DIAMOND, DIAMOND_ASSET,
            6, 9, 11, 6, 30, 1.0F, 0.20F
    );

    public static final ArmorMaterial QUARTZ = createMaterial(
            ArmorMaterials.NETHERITE, QUARTZ_ASSET,
            7, 10, 12, 7, 32, 1.5F, 0.30F
    );

    public static final ArmorMaterial DEBRIS = createMaterial(
            ArmorMaterials.NETHERITE, DEBRIS_ASSET,
            8, 11, 13, 8, 35, 2.0F, 0.40F
    );
}
