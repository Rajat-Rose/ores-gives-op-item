package com.oresgivesop.item;

import com.oresgivesop.OresGivesOpMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;

public class ModItems {
    public static final FoodProperties SMOKED_COAL_STEAK_FOOD = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.8f)
            .build();

    public static final FoodProperties CHARGED_COPPER_APPLE_FOOD = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.9f)
            .alwaysEdible()
            .build();

    public static final FoodProperties IRONCLAD_BERRY_FOOD = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.85f)
            .alwaysEdible()
            .build();

    public static final FoodProperties GILDED_HONEY_BREAD_FOOD = new FoodProperties.Builder()
            .nutrition(10)
            .saturationModifier(1.0f)
            .alwaysEdible()
            .build();

    public static final FoodProperties REDSTONE_ENERGY_CRYSTAL_FOOD = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.9f)
            .alwaysEdible()
            .build();

    public static final FoodProperties ARCANE_LAPIS_TART_FOOD = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.95f)
            .alwaysEdible()
            .build();

    public static final FoodProperties EMERALD_BLESSING_FRUIT_FOOD = new FoodProperties.Builder()
            .nutrition(10)
            .saturationModifier(1.0f)
            .alwaysEdible()
            .build();

    public static final FoodProperties BRILLIANT_DIAMOND_FRUIT_FOOD = new FoodProperties.Builder()
            .nutrition(12)
            .saturationModifier(1.1f)
            .alwaysEdible()
            .build();

    public static final FoodProperties QUARTZ_SOUL_CANDY_FOOD = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.95f)
            .alwaysEdible()
            .build();

    public static final FoodProperties MAGMA_CORE_AMBROSIA_FOOD = new FoodProperties.Builder()
            .nutrition(14)
            .saturationModifier(1.2f)
            .alwaysEdible()
            .build();

    private static Item wearableArmor(String name, ArmorMaterial material, ArmorType slotType, int durability) {
        return register(name, new ArmorItem(material, slotType, new Item.Properties().durability(durability)));
    }

    // Tier 1: Coal Ore (Wearable Armor)
    public static final Item COAL_HELMET = wearableArmor("coal_helmet", ModArmorMaterials.COAL, ArmorType.HELMET, 120);
    public static final Item COAL_CHESTPLATE = wearableArmor("coal_chestplate", ModArmorMaterials.COAL, ArmorType.CHESTPLATE, 170);
    public static final Item COAL_LEGGINGS = wearableArmor("coal_leggings", ModArmorMaterials.COAL, ArmorType.LEGGINGS, 160);
    public static final Item COAL_BOOTS = wearableArmor("coal_boots", ModArmorMaterials.COAL, ArmorType.BOOTS, 135);

    public static final Item COAL_SWORD = register("coal_sword", new Item(new Item.Properties()));
    public static final Item COAL_PICKAXE = register("coal_pickaxe", new Item(new Item.Properties()));
    public static final Item COAL_AXE = register("coal_axe", new Item(new Item.Properties()));
    public static final Item COAL_HOE = register("coal_hoe", new Item(new Item.Properties()));
    public static final Item COAL_SHOVEL = register("coal_shovel", new Item(new Item.Properties()));
    public static final Item COAL_SPEAR = register("coal_spear", new Item(new Item.Properties()));
    public static final Item COAL_SHIELD = register("coal_shield", new Item(new Item.Properties()));
    public static final Item COAL_MACE = register("coal_mace", new Item(new Item.Properties()));
    public static final Item COAL_TOTEM = register("coal_totem", new Item(new Item.Properties()));
    public static final Item COAL_WIND_CHARGE = register("coal_wind_charge", new Item(new Item.Properties()));

    public static final Item SMOKED_COAL_STEAK = register("smoked_coal_steak",
            new Item(new Item.Properties().food(SMOKED_COAL_STEAK_FOOD)));
    public static final Item COAL_BONE = register("coal_bone", new Item(new Item.Properties()));

    // Tier 2: Copper Ore (Wearable Armor)
    public static final Item COPPER_HELMET = wearableArmor("copper_helmet", ModArmorMaterials.COPPER, ArmorType.HELMET, 165);
    public static final Item COPPER_CHESTPLATE = wearableArmor("copper_chestplate", ModArmorMaterials.COPPER, ArmorType.CHESTPLATE, 240);
    public static final Item COPPER_LEGGINGS = wearableArmor("copper_leggings", ModArmorMaterials.COPPER, ArmorType.LEGGINGS, 225);
    public static final Item COPPER_BOOTS = wearableArmor("copper_boots", ModArmorMaterials.COPPER, ArmorType.BOOTS, 195);

    public static final Item COPPER_SWORD = register("copper_sword", new Item(new Item.Properties()));
    public static final Item COPPER_PICKAXE = register("copper_pickaxe", new Item(new Item.Properties()));
    public static final Item COPPER_AXE = register("copper_axe", new Item(new Item.Properties()));
    public static final Item COPPER_HOE = register("copper_hoe", new Item(new Item.Properties()));
    public static final Item COPPER_SHOVEL = register("copper_shovel", new Item(new Item.Properties()));
    public static final Item COPPER_SPEAR = register("copper_spear", new Item(new Item.Properties()));
    public static final Item COPPER_SHIELD = register("copper_shield", new Item(new Item.Properties()));
    public static final Item COPPER_MACE = register("copper_mace", new Item(new Item.Properties()));
    public static final Item COPPER_TOTEM = register("copper_totem", new Item(new Item.Properties()));
    public static final Item STORM_WIND_CHARGE = register("storm_wind_charge", new Item(new Item.Properties()));

    public static final Item CHARGED_COPPER_APPLE = register("charged_copper_apple",
            new Item(new Item.Properties().food(CHARGED_COPPER_APPLE_FOOD)));
    public static final Item COPPER_BONE = register("copper_bone", new Item(new Item.Properties()));

    // Tier 3: Iron Ore (Wearable Armor)
    public static final Item IRON_HELMET = wearableArmor("iron_helmet", ModArmorMaterials.IRON, ArmorType.HELMET, 220);
    public static final Item IRON_CHESTPLATE = wearableArmor("iron_chestplate", ModArmorMaterials.IRON, ArmorType.CHESTPLATE, 320);
    public static final Item IRON_LEGGINGS = wearableArmor("iron_leggings", ModArmorMaterials.IRON, ArmorType.LEGGINGS, 300);
    public static final Item IRON_BOOTS = wearableArmor("iron_boots", ModArmorMaterials.IRON, ArmorType.BOOTS, 260);

    public static final Item IRON_SWORD = register("iron_sword", new Item(new Item.Properties()));
    public static final Item IRON_PICKAXE = register("iron_pickaxe", new Item(new Item.Properties()));
    public static final Item IRON_AXE = register("iron_axe", new Item(new Item.Properties()));
    public static final Item IRON_HOE = register("iron_hoe", new Item(new Item.Properties()));
    public static final Item IRON_SHOVEL = register("iron_shovel", new Item(new Item.Properties()));
    public static final Item IRON_SPEAR = register("iron_spear", new Item(new Item.Properties()));
    public static final Item IRON_SHIELD = register("iron_shield", new Item(new Item.Properties()));
    public static final Item IRON_MACE = register("iron_mace", new Item(new Item.Properties()));
    public static final Item IRON_TOTEM = register("iron_totem", new Item(new Item.Properties()));
    public static final Item STEEL_WIND_CHARGE = register("steel_wind_charge", new Item(new Item.Properties()));

    public static final Item IRONCLAD_BERRY = register("ironclad_berry",
            new Item(new Item.Properties().food(IRONCLAD_BERRY_FOOD)));
    public static final Item IRON_BONE = register("iron_bone", new Item(new Item.Properties()));

    // Tier 4: Gold Ore (Wearable Armor)
    public static final Item GOLD_HELMET = wearableArmor("gold_helmet", ModArmorMaterials.GOLD, ArmorType.HELMET, 140);
    public static final Item GOLD_CHESTPLATE = wearableArmor("gold_chestplate", ModArmorMaterials.GOLD, ArmorType.CHESTPLATE, 200);
    public static final Item GOLD_LEGGINGS = wearableArmor("gold_leggings", ModArmorMaterials.GOLD, ArmorType.LEGGINGS, 185);
    public static final Item GOLD_BOOTS = wearableArmor("gold_boots", ModArmorMaterials.GOLD, ArmorType.BOOTS, 160);

    public static final Item GOLD_SWORD = register("gold_sword", new Item(new Item.Properties()));
    public static final Item GOLD_PICKAXE = register("gold_pickaxe", new Item(new Item.Properties()));
    public static final Item GOLD_AXE = register("gold_axe", new Item(new Item.Properties()));
    public static final Item GOLD_HOE = register("gold_hoe", new Item(new Item.Properties()));
    public static final Item GOLD_SHOVEL = register("gold_shovel", new Item(new Item.Properties()));
    public static final Item GOLD_SPEAR = register("gold_spear", new Item(new Item.Properties()));
    public static final Item GOLD_SHIELD = register("gold_shield", new Item(new Item.Properties()));
    public static final Item GOLD_MACE = register("gold_mace", new Item(new Item.Properties()));
    public static final Item GOLD_TOTEM = register("gold_totem", new Item(new Item.Properties()));
    public static final Item GILDED_WIND_CHARGE = register("gilded_wind_charge", new Item(new Item.Properties()));

    public static final Item GILDED_HONEY_BREAD = register("gilded_honey_bread",
            new Item(new Item.Properties().food(GILDED_HONEY_BREAD_FOOD)));
    public static final Item GOLD_BONE = register("gold_bone", new Item(new Item.Properties()));

    // Tier 5: Redstone Ore (Wearable Armor)
    public static final Item REDSTONE_HELMET = wearableArmor("redstone_helmet", ModArmorMaterials.REDSTONE, ArmorType.HELMET, 240);
    public static final Item REDSTONE_CHESTPLATE = wearableArmor("redstone_chestplate", ModArmorMaterials.REDSTONE, ArmorType.CHESTPLATE, 350);
    public static final Item REDSTONE_LEGGINGS = wearableArmor("redstone_leggings", ModArmorMaterials.REDSTONE, ArmorType.LEGGINGS, 325);
    public static final Item REDSTONE_BOOTS = wearableArmor("redstone_boots", ModArmorMaterials.REDSTONE, ArmorType.BOOTS, 285);

    public static final Item REDSTONE_SWORD = register("redstone_sword", new Item(new Item.Properties()));
    public static final Item REDSTONE_PICKAXE = register("redstone_pickaxe", new Item(new Item.Properties()));
    public static final Item REDSTONE_AXE = register("redstone_axe", new Item(new Item.Properties()));
    public static final Item REDSTONE_HOE = register("redstone_hoe", new Item(new Item.Properties()));
    public static final Item REDSTONE_SHOVEL = register("redstone_shovel", new Item(new Item.Properties()));
    public static final Item REDSTONE_SPEAR = register("redstone_spear", new Item(new Item.Properties()));
    public static final Item REDSTONE_SHIELD = register("redstone_shield", new Item(new Item.Properties()));
    public static final Item REDSTONE_MACE = register("redstone_mace", new Item(new Item.Properties()));
    public static final Item REDSTONE_TOTEM = register("redstone_totem", new Item(new Item.Properties()));
    public static final Item PULSE_WIND_CHARGE = register("pulse_wind_charge", new Item(new Item.Properties()));

    public static final Item REDSTONE_ENERGY_CRYSTAL = register("redstone_energy_crystal",
            new Item(new Item.Properties().food(REDSTONE_ENERGY_CRYSTAL_FOOD)));
    public static final Item REDSTONE_BONE = register("redstone_bone", new Item(new Item.Properties()));

    // Tier 6: Lapis Lazuli Ore (Wearable Armor)
    public static final Item LAPIS_HELMET = wearableArmor("lapis_helmet", ModArmorMaterials.LAPIS, ArmorType.HELMET, 250);
    public static final Item LAPIS_CHESTPLATE = wearableArmor("lapis_chestplate", ModArmorMaterials.LAPIS, ArmorType.CHESTPLATE, 360);
    public static final Item LAPIS_LEGGINGS = wearableArmor("lapis_leggings", ModArmorMaterials.LAPIS, ArmorType.LEGGINGS, 340);
    public static final Item LAPIS_BOOTS = wearableArmor("lapis_boots", ModArmorMaterials.LAPIS, ArmorType.BOOTS, 295);

    public static final Item LAPIS_SWORD = register("lapis_sword", new Item(new Item.Properties()));
    public static final Item LAPIS_PICKAXE = register("lapis_pickaxe", new Item(new Item.Properties()));
    public static final Item LAPIS_AXE = register("lapis_axe", new Item(new Item.Properties()));
    public static final Item LAPIS_HOE = register("lapis_hoe", new Item(new Item.Properties()));
    public static final Item LAPIS_SHOVEL = register("lapis_shovel", new Item(new Item.Properties()));
    public static final Item LAPIS_SPEAR = register("lapis_spear", new Item(new Item.Properties()));
    public static final Item LAPIS_SHIELD = register("lapis_shield", new Item(new Item.Properties()));
    public static final Item LAPIS_MACE = register("lapis_mace", new Item(new Item.Properties()));
    public static final Item LAPIS_TOTEM = register("lapis_totem", new Item(new Item.Properties()));
    public static final Item ARCANE_WIND_CHARGE = register("arcane_wind_charge", new Item(new Item.Properties()));

    public static final Item ARCANE_LAPIS_TART = register("arcane_lapis_tart",
            new Item(new Item.Properties().food(ARCANE_LAPIS_TART_FOOD)));
    public static final Item LAPIS_BONE = register("lapis_bone", new Item(new Item.Properties()));

    // Tier 7: Emerald Ore (Wearable Armor)
    public static final Item EMERALD_HELMET = wearableArmor("emerald_helmet", ModArmorMaterials.EMERALD, ArmorType.HELMET, 363);
    public static final Item EMERALD_CHESTPLATE = wearableArmor("emerald_chestplate", ModArmorMaterials.EMERALD, ArmorType.CHESTPLATE, 528);
    public static final Item EMERALD_LEGGINGS = wearableArmor("emerald_leggings", ModArmorMaterials.EMERALD, ArmorType.LEGGINGS, 495);
    public static final Item EMERALD_BOOTS = wearableArmor("emerald_boots", ModArmorMaterials.EMERALD, ArmorType.BOOTS, 429);

    public static final Item EMERALD_SWORD = register("emerald_sword", new Item(new Item.Properties()));
    public static final Item EMERALD_PICKAXE = register("emerald_pickaxe", new Item(new Item.Properties()));
    public static final Item EMERALD_AXE = register("emerald_axe", new Item(new Item.Properties()));
    public static final Item EMERALD_HOE = register("emerald_hoe", new Item(new Item.Properties()));
    public static final Item EMERALD_SHOVEL = register("emerald_shovel", new Item(new Item.Properties()));
    public static final Item EMERALD_SPEAR = register("emerald_spear", new Item(new Item.Properties()));
    public static final Item EMERALD_SHIELD = register("emerald_shield", new Item(new Item.Properties()));
    public static final Item EMERALD_MACE = register("emerald_mace", new Item(new Item.Properties()));
    public static final Item EMERALD_TOTEM = register("emerald_totem", new Item(new Item.Properties()));
    public static final Item VERDANT_WIND_CHARGE = register("verdant_wind_charge", new Item(new Item.Properties()));

    public static final Item EMERALD_BLESSING_FRUIT = register("emerald_blessing_fruit",
            new Item(new Item.Properties().food(EMERALD_BLESSING_FRUIT_FOOD)));
    public static final Item EMERALD_BONE = register("emerald_bone", new Item(new Item.Properties()));

    // Tier 8: Diamond Ore (Wearable Armor)
    public static final Item DIAMOND_HELMET = wearableArmor("diamond_helmet", ModArmorMaterials.DIAMOND, ArmorType.HELMET, 400);
    public static final Item DIAMOND_CHESTPLATE = wearableArmor("diamond_chestplate", ModArmorMaterials.DIAMOND, ArmorType.CHESTPLATE, 580);
    public static final Item DIAMOND_LEGGINGS = wearableArmor("diamond_leggings", ModArmorMaterials.DIAMOND, ArmorType.LEGGINGS, 540);
    public static final Item DIAMOND_BOOTS = wearableArmor("diamond_boots", ModArmorMaterials.DIAMOND, ArmorType.BOOTS, 470);

    public static final Item DIAMOND_SWORD = register("diamond_sword", new Item(new Item.Properties()));
    public static final Item DIAMOND_PICKAXE = register("diamond_pickaxe", new Item(new Item.Properties()));
    public static final Item DIAMOND_AXE = register("diamond_axe", new Item(new Item.Properties()));
    public static final Item DIAMOND_HOE = register("diamond_hoe", new Item(new Item.Properties()));
    public static final Item DIAMOND_SHOVEL = register("diamond_shovel", new Item(new Item.Properties()));
    public static final Item DIAMOND_SPEAR = register("diamond_spear", new Item(new Item.Properties()));
    public static final Item DIAMOND_SHIELD = register("diamond_shield", new Item(new Item.Properties()));
    public static final Item DIAMOND_MACE = register("diamond_mace", new Item(new Item.Properties()));
    public static final Item DIAMOND_TOTEM = register("diamond_totem", new Item(new Item.Properties()));
    public static final Item DIAMOND_WIND_CHARGE = register("diamond_wind_charge", new Item(new Item.Properties()));

    public static final Item BRILLIANT_DIAMOND_FRUIT = register("brilliant_diamond_fruit",
            new Item(new Item.Properties().food(BRILLIANT_DIAMOND_FRUIT_FOOD)));
    public static final Item DIAMOND_BONE = register("diamond_bone", new Item(new Item.Properties()));

    // Tier 9: Nether Quartz Ore (Wearable Armor)
    public static final Item QUARTZ_HELMET = wearableArmor("quartz_helmet", ModArmorMaterials.QUARTZ, ArmorType.HELMET, 430);
    public static final Item QUARTZ_CHESTPLATE = wearableArmor("quartz_chestplate", ModArmorMaterials.QUARTZ, ArmorType.CHESTPLATE, 620);
    public static final Item QUARTZ_LEGGINGS = wearableArmor("quartz_leggings", ModArmorMaterials.QUARTZ, ArmorType.LEGGINGS, 580);
    public static final Item QUARTZ_BOOTS = wearableArmor("quartz_boots", ModArmorMaterials.QUARTZ, ArmorType.BOOTS, 510);

    public static final Item QUARTZ_SWORD = register("quartz_sword", new Item(new Item.Properties()));
    public static final Item QUARTZ_PICKAXE = register("quartz_pickaxe", new Item(new Item.Properties()));
    public static final Item QUARTZ_AXE = register("quartz_axe", new Item(new Item.Properties()));
    public static final Item QUARTZ_HOE = register("quartz_hoe", new Item(new Item.Properties()));
    public static final Item QUARTZ_SHOVEL = register("quartz_shovel", new Item(new Item.Properties()));
    public static final Item QUARTZ_SPEAR = register("quartz_spear", new Item(new Item.Properties()));
    public static final Item QUARTZ_SHIELD = register("quartz_shield", new Item(new Item.Properties()));
    public static final Item QUARTZ_MACE = register("quartz_mace", new Item(new Item.Properties()));
    public static final Item QUARTZ_TOTEM = register("quartz_totem", new Item(new Item.Properties()));
    public static final Item RIFT_WIND_CHARGE = register("rift_wind_charge", new Item(new Item.Properties()));

    public static final Item QUARTZ_SOUL_CANDY = register("quartz_soul_candy",
            new Item(new Item.Properties().food(QUARTZ_SOUL_CANDY_FOOD)));
    public static final Item QUARTZ_BONE = register("quartz_bone", new Item(new Item.Properties()));

    // Tier 10: Ancient Debris (Wearable Armor)
    public static final Item DEBRIS_HELMET = wearableArmor("debris_helmet", ModArmorMaterials.DEBRIS, ArmorType.HELMET, 520);
    public static final Item DEBRIS_CHESTPLATE = wearableArmor("debris_chestplate", ModArmorMaterials.DEBRIS, ArmorType.CHESTPLATE, 760);
    public static final Item DEBRIS_LEGGINGS = wearableArmor("debris_leggings", ModArmorMaterials.DEBRIS, ArmorType.LEGGINGS, 710);
    public static final Item DEBRIS_BOOTS = wearableArmor("debris_boots", ModArmorMaterials.DEBRIS, ArmorType.BOOTS, 620);

    public static final Item DEBRIS_SWORD = register("debris_sword", new Item(new Item.Properties()));
    public static final Item DEBRIS_PICKAXE = register("debris_pickaxe", new Item(new Item.Properties()));
    public static final Item DEBRIS_AXE = register("debris_axe", new Item(new Item.Properties()));
    public static final Item DEBRIS_HOE = register("debris_hoe", new Item(new Item.Properties()));
    public static final Item DEBRIS_SHOVEL = register("debris_shovel", new Item(new Item.Properties()));
    public static final Item DEBRIS_SPEAR = register("debris_spear", new Item(new Item.Properties()));
    public static final Item DEBRIS_SHIELD = register("debris_shield", new Item(new Item.Properties()));
    public static final Item DEBRIS_MACE = register("debris_mace", new Item(new Item.Properties()));
    public static final Item DEBRIS_TOTEM = register("debris_totem", new Item(new Item.Properties()));
    public static final Item INFERNAL_WIND_CHARGE = register("infernal_wind_charge", new Item(new Item.Properties()));

    public static final Item MAGMA_CORE_AMBROSIA = register("magma_core_ambrosia",
            new Item(new Item.Properties().food(MAGMA_CORE_AMBROSIA_FOOD)));
    public static final Item DEBRIS_BONE = register("debris_bone", new Item(new Item.Properties()));

    public static final CreativeModeTab ORES_GIVES_OP_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "main"),
            FabricItemGroup.builder()
                    .title(Component.translatable("itemGroup.oresgivesop.main"))
                    .icon(() -> new ItemStack(COAL_SWORD))
                    .displayItems((parameters, output) -> {
                        output.accept(COAL_HELMET);
                        output.accept(COAL_CHESTPLATE);
                        output.accept(COAL_LEGGINGS);
                        output.accept(COAL_BOOTS);
                        output.accept(COAL_SWORD);
                        output.accept(COAL_PICKAXE);
                        output.accept(COAL_AXE);
                        output.accept(COAL_HOE);
                        output.accept(COAL_SHOVEL);
                        output.accept(COAL_SPEAR);
                        output.accept(COAL_SHIELD);
                        output.accept(COAL_MACE);
                        output.accept(COAL_TOTEM);
                        output.accept(COAL_WIND_CHARGE);
                        output.accept(SMOKED_COAL_STEAK);
                        output.accept(COAL_BONE);

                        output.accept(COPPER_HELMET);
                        output.accept(COPPER_CHESTPLATE);
                        output.accept(COPPER_LEGGINGS);
                        output.accept(COPPER_BOOTS);
                        output.accept(COPPER_SWORD);
                        output.accept(COPPER_PICKAXE);
                        output.accept(COPPER_AXE);
                        output.accept(COPPER_HOE);
                        output.accept(COPPER_SHOVEL);
                        output.accept(COPPER_SPEAR);
                        output.accept(COPPER_SHIELD);
                        output.accept(COPPER_MACE);
                        output.accept(COPPER_TOTEM);
                        output.accept(STORM_WIND_CHARGE);
                        output.accept(CHARGED_COPPER_APPLE);
                        output.accept(COPPER_BONE);

                        output.accept(IRON_HELMET);
                        output.accept(IRON_CHESTPLATE);
                        output.accept(IRON_LEGGINGS);
                        output.accept(IRON_BOOTS);
                        output.accept(IRON_SWORD);
                        output.accept(IRON_PICKAXE);
                        output.accept(IRON_AXE);
                        output.accept(IRON_HOE);
                        output.accept(IRON_SHOVEL);
                        output.accept(IRON_SPEAR);
                        output.accept(IRON_SHIELD);
                        output.accept(IRON_MACE);
                        output.accept(IRON_TOTEM);
                        output.accept(STEEL_WIND_CHARGE);
                        output.accept(IRONCLAD_BERRY);
                        output.accept(IRON_BONE);

                        output.accept(GOLD_HELMET);
                        output.accept(GOLD_CHESTPLATE);
                        output.accept(GOLD_LEGGINGS);
                        output.accept(GOLD_BOOTS);
                        output.accept(GOLD_SWORD);
                        output.accept(GOLD_PICKAXE);
                        output.accept(GOLD_AXE);
                        output.accept(GOLD_HOE);
                        output.accept(GOLD_SHOVEL);
                        output.accept(GOLD_SPEAR);
                        output.accept(GOLD_SHIELD);
                        output.accept(GOLD_MACE);
                        output.accept(GOLD_TOTEM);
                        output.accept(GILDED_WIND_CHARGE);
                        output.accept(GILDED_HONEY_BREAD);
                        output.accept(GOLD_BONE);

                        output.accept(REDSTONE_HELMET);
                        output.accept(REDSTONE_CHESTPLATE);
                        output.accept(REDSTONE_LEGGINGS);
                        output.accept(REDSTONE_BOOTS);
                        output.accept(REDSTONE_SWORD);
                        output.accept(REDSTONE_PICKAXE);
                        output.accept(REDSTONE_AXE);
                        output.accept(REDSTONE_HOE);
                        output.accept(REDSTONE_SHOVEL);
                        output.accept(REDSTONE_SPEAR);
                        output.accept(REDSTONE_SHIELD);
                        output.accept(REDSTONE_MACE);
                        output.accept(REDSTONE_TOTEM);
                        output.accept(PULSE_WIND_CHARGE);
                        output.accept(REDSTONE_ENERGY_CRYSTAL);
                        output.accept(REDSTONE_BONE);

                        output.accept(LAPIS_HELMET);
                        output.accept(LAPIS_CHESTPLATE);
                        output.accept(LAPIS_LEGGINGS);
                        output.accept(LAPIS_BOOTS);
                        output.accept(LAPIS_SWORD);
                        output.accept(LAPIS_PICKAXE);
                        output.accept(LAPIS_AXE);
                        output.accept(LAPIS_HOE);
                        output.accept(LAPIS_SHOVEL);
                        output.accept(LAPIS_SPEAR);
                        output.accept(LAPIS_SHIELD);
                        output.accept(LAPIS_MACE);
                        output.accept(LAPIS_TOTEM);
                        output.accept(ARCANE_WIND_CHARGE);
                        output.accept(ARCANE_LAPIS_TART);
                        output.accept(LAPIS_BONE);

                        output.accept(EMERALD_HELMET);
                        output.accept(EMERALD_CHESTPLATE);
                        output.accept(EMERALD_LEGGINGS);
                        output.accept(EMERALD_BOOTS);
                        output.accept(EMERALD_SWORD);
                        output.accept(EMERALD_PICKAXE);
                        output.accept(EMERALD_AXE);
                        output.accept(EMERALD_HOE);
                        output.accept(EMERALD_SHOVEL);
                        output.accept(EMERALD_SPEAR);
                        output.accept(EMERALD_SHIELD);
                        output.accept(EMERALD_MACE);
                        output.accept(EMERALD_TOTEM);
                        output.accept(VERDANT_WIND_CHARGE);
                        output.accept(EMERALD_BLESSING_FRUIT);
                        output.accept(EMERALD_BONE);

                        output.accept(DIAMOND_HELMET);
                        output.accept(DIAMOND_CHESTPLATE);
                        output.accept(DIAMOND_LEGGINGS);
                        output.accept(DIAMOND_BOOTS);
                        output.accept(DIAMOND_SWORD);
                        output.accept(DIAMOND_PICKAXE);
                        output.accept(DIAMOND_AXE);
                        output.accept(DIAMOND_HOE);
                        output.accept(DIAMOND_SHOVEL);
                        output.accept(DIAMOND_SPEAR);
                        output.accept(DIAMOND_SHIELD);
                        output.accept(DIAMOND_MACE);
                        output.accept(DIAMOND_TOTEM);
                        output.accept(DIAMOND_WIND_CHARGE);
                        output.accept(BRILLIANT_DIAMOND_FRUIT);
                        output.accept(DIAMOND_BONE);

                        output.accept(QUARTZ_HELMET);
                        output.accept(QUARTZ_CHESTPLATE);
                        output.accept(QUARTZ_LEGGINGS);
                        output.accept(QUARTZ_BOOTS);
                        output.accept(QUARTZ_SWORD);
                        output.accept(QUARTZ_PICKAXE);
                        output.accept(QUARTZ_AXE);
                        output.accept(QUARTZ_HOE);
                        output.accept(QUARTZ_SHOVEL);
                        output.accept(QUARTZ_SPEAR);
                        output.accept(QUARTZ_SHIELD);
                        output.accept(QUARTZ_MACE);
                        output.accept(QUARTZ_TOTEM);
                        output.accept(RIFT_WIND_CHARGE);
                        output.accept(QUARTZ_SOUL_CANDY);
                        output.accept(QUARTZ_BONE);

                        output.accept(DEBRIS_HELMET);
                        output.accept(DEBRIS_CHESTPLATE);
                        output.accept(DEBRIS_LEGGINGS);
                        output.accept(DEBRIS_BOOTS);
                        output.accept(DEBRIS_SWORD);
                        output.accept(DEBRIS_PICKAXE);
                        output.accept(DEBRIS_AXE);
                        output.accept(DEBRIS_HOE);
                        output.accept(DEBRIS_SHOVEL);
                        output.accept(DEBRIS_SPEAR);
                        output.accept(DEBRIS_SHIELD);
                        output.accept(DEBRIS_MACE);
                        output.accept(DEBRIS_TOTEM);
                        output.accept(INFERNAL_WIND_CHARGE);
                        output.accept(MAGMA_CORE_AMBROSIA);
                        output.accept(DEBRIS_BONE);
                    })
                    .build()
    );

    private static Item register(String name, Item item) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, name),
                item
        );
    }

    public static void registerModItems() {
        OresGivesOpMod.LOGGER.info("Registering Ores Gives OP items...");
    }
}
