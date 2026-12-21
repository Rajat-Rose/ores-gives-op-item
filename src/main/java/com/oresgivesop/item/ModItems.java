package com.oresgivesop.item;

import com.oresgivesop.OresGivesOpMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipmenpackage com.oresgivesop.item;

import com.oresgivesop.OresGivesOpMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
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

    /*
     * Every Item receives its own Properties instance with its registry key
     * assigned before the Item constructor runs.
     */
    private static Item.Properties itemProperties(String name) {
        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, name)
        );

        return new Item.Properties().setId(itemKey);
    }

    private static Item tierTotem(String name) {
        return register(name, new Item(itemProperties(name).stacksTo(1)));
    }

    private static Item wearableArmor(
            String name,
            ArmorMaterial material,
            ArmorType slotType,
            int durability
    ) {
        Item.Properties props = itemProperties(name)
                .humanoidArmor(material, slotType)
                .durability(durability);

        return register(name, new Item(props));
    }

    // Tier 1: Coal Ore
    public static final Item COAL_HELMET = wearableArmor("coal_helmet", ModArmorMaterials.COAL, ArmorType.HELMET, 120);
    public static final Item COAL_CHESTPLATE = wearableArmor("coal_chestplate", ModArmorMaterials.COAL, ArmorType.CHESTPLATE, 170);
    public static final Item COAL_LEGGINGS = wearableArmor("coal_leggings", ModArmorMaterials.COAL, ArmorType.LEGGINGS, 160);
    public static final Item COAL_BOOTS = wearableArmor("coal_boots", ModArmorMaterials.COAL, ArmorType.BOOTS, 135);

    public static final Item COAL_SWORD = register("coal_sword", new Item(itemProperties("coal_sword")));
    public static final Item COAL_PICKAXE = register("coal_pickaxe", new Item(itemProperties("coal_pickaxe")));
    public static final Item COAL_AXE = register("coal_axe", new Item(itemProperties("coal_axe")));
    public static final Item COAL_HOE = register("coal_hoe", new Item(itemProperties("coal_hoe")));
    public static final Item COAL_SHOVEL = register("coal_shovel", new Item(itemProperties("coal_shovel")));
    public static final Item COAL_SPEAR = register("coal_spear", new Item(itemProperties("coal_spear")));
    public static final Item COAL_SHIELD = register("coal_shield", new Item(itemProperties("coal_shield")));
    public static final Item COAL_MACE = register("coal_mace", new Item(itemProperties("coal_mace")));
    public static final Item COAL_TOTEM = tierTotem("coal_totem");
    public static final Item COAL_WIND_CHARGE = register("coal_wind_charge", new Item(itemProperties("coal_wind_charge")));
    public static final Item SMOKED_COAL_STEAK = register("smoked_coal_steak",
            new Item(itemProperties("smoked_coal_steak").food(SMOKED_COAL_STEAK_FOOD)));
    public static final Item COAL_BONE = register("coal_bone", new Item(itemProperties("coal_bone")));

    // Tier 2: Copper Ore
    public static final Item COPPER_HELMET = wearableArmor("copper_helmet", ModArmorMaterials.COPPER, ArmorType.HELMET, 165);
    public static final Item COPPER_CHESTPLATE = wearableArmor("copper_chestplate", ModArmorMaterials.COPPER, ArmorType.CHESTPLATE, 240);
    public static final Item COPPER_LEGGINGS = wearableArmor("copper_leggings", ModArmorMaterials.COPPER, ArmorType.LEGGINGS, 225);
    public static final Item COPPER_BOOTS = wearableArmor("copper_boots", ModArmorMaterials.COPPER, ArmorType.BOOTS, 195);

    public static final Item COPPER_SWORD = register("copper_sword", new Item(itemProperties("copper_sword")));
    public static final Item COPPER_PICKAXE = register("copper_pickaxe", new Item(itemProperties("copper_pickaxe")));
    public static final Item COPPER_AXE = register("copper_axe", new Item(itemProperties("copper_axe")));
    public static final Item COPPER_HOE = register("copper_hoe", new Item(itemProperties("copper_hoe")));
    public static final Item COPPER_SHOVEL = register("copper_shovel", new Item(itemProperties("copper_shovel")));
    public static final Item COPPER_SPEAR = register("copper_spear", new Item(itemProperties("copper_spear")));
    public static final Item COPPER_SHIELD = register("copper_shield", new Item(itemProperties("copper_shield")));
    public static final Item COPPER_MACE = register("copper_mace", new Item(itemProperties("copper_mace")));
    public static final Item COPPER_TOTEM = tierTotem("copper_totem");
    public static final Item STORM_WIND_CHARGE = register("storm_wind_charge", new Item(itemProperties("storm_wind_charge")));
    public static final Item CHARGED_COPPER_APPLE = register("charged_copper_apple",
            new Item(itemProperties("charged_copper_apple").food(CHARGED_COPPER_APPLE_FOOD)));
    public static final Item COPPER_BONE = register("copper_bone", new Item(itemProperties("copper_bone")));

    // Tier 3: Iron Ore
    public static final Item IRON_HELMET = wearableArmor("iron_helmet", ModArmorMaterials.IRON, ArmorType.HELMET, 220);
    public static final Item IRON_CHESTPLATE = wearableArmor("iron_chestplate", ModArmorMaterials.IRON, ArmorType.CHESTPLATE, 320);
    public static final Item IRON_LEGGINGS = wearableArmor("iron_leggings", ModArmorMaterials.IRON, ArmorType.LEGGINGS, 300);
    public static final Item IRON_BOOTS = wearableArmor("iron_boots", ModArmorMaterials.IRON, ArmorType.BOOTS, 260);

    public static final Item IRON_SWORD = register("iron_sword", new Item(itemProperties("iron_sword")));
    public static final Item IRON_PICKAXE = register("iron_pickaxe", new Item(itemProperties("iron_pickaxe")));
    public static final Item IRON_AXE = register("iron_axe", new Item(itemProperties("iron_axe")));
    public static final Item IRON_HOE = register("iron_hoe", new Item(itemProperties("iron_hoe")));
    public static final Item IRON_SHOVEL = register("iron_shovel", new Item(itemProperties("iron_shovel")));
    public static final Item IRON_SPEAR = register("iron_spear", new Item(itemProperties("iron_spear")));
    public static final Item IRON_SHIELD = register("iron_shield", new Item(itemProperties("iron_shield")));
    public static final Item IRON_MACE = register("iron_mace", new Item(itemProperties("iron_mace")));
    public static final Item IRON_TOTEM = tierTotem("iron_totem");
    public static final Item STEEL_WIND_CHARGE = register("steel_wind_charge", new Item(itemProperties("steel_wind_charge")));
    public static final Item IRONCLAD_BERRY = register("ironclad_berry",
            new Item(itemProperties("ironclad_berry").food(IRONCLAD_BERRY_FOOD)));
    public static final Item IRON_BONE = register("iron_bone", new Item(itemProperties("iron_bone")));

    // Tier 4: Gold Ore
    public static final Item GOLD_HELMET = wearableArmor("gold_helmet", ModArmorMaterials.GOLD, ArmorType.HELMET, 140);
    public static final Item GOLD_CHESTPLATE = wearableArmor("gold_chestplate", ModArmorMaterials.GOLD, ArmorType.CHESTPLATE, 200);
    public static final Item GOLD_LEGGINGS = wearableArmor("gold_leggings", ModArmorMaterials.GOLD, ArmorType.LEGGINGS, 185);
    public static final Item GOLD_BOOTS = wearableArmor("gold_boots", ModArmorMaterials.GOLD, ArmorType.BOOTS, 160);

    public static final Item GOLD_SWORD = register("gold_sword", new Item(itemProperties("gold_sword")));
    public static final Item GOLD_PICKAXE = register("gold_pickaxe", new Item(itemProperties("gold_pickaxe")));
    public static final Item GOLD_AXE = register("gold_axe", new Item(itemProperties("gold_axe")));
    public static final Item GOLD_HOE = register("gold_hoe", new Item(itemProperties("gold_hoe")));
    public static final Item GOLD_SHOVEL = register("gold_shovel", new Item(itemProperties("gold_shovel")));
    public static final Item GOLD_SPEAR = register("gold_spear", new Item(itemProperties("gold_spear")));
    public static final Item GOLD_SHIELD = register("gold_shield", new Item(itemProperties("gold_shield")));
    public static final Item GOLD_MACE = register("gold_mace", new Item(itemProperties("gold_mace")));
    public static final Item GOLD_TOTEM = tierTotem("gold_totem");
    public static final Item GILDED_WIND_CHARGE = register("gilded_wind_charge", new Item(itemProperties("gilded_wind_charge")));
    public static final Item GILDED_HONEY_BREAD = register("gilded_honey_bread",
            new Item(itemProperties("gilded_honey_bread").food(GILDED_HONEY_BREAD_FOOD)));
    public static final Item GOLD_BONE = register("gold_bone", new Item(itemProperties("gold_bone")));

    // Tier 5: Redstone Ore
    public static final Item REDSTONE_HELMET = wearableArmor("redstone_helmet", ModArmorMaterials.REDSTONE, ArmorType.HELMET, 240);
    public static final Item REDSTONE_CHESTPLATE = wearableArmor("redstone_chestplate", ModArmorMaterials.REDSTONE, ArmorType.CHESTPLATE, 350);
    public static final Item REDSTONE_LEGGINGS = wearableArmor("redstone_leggings", ModArmorMaterials.REDSTONE, ArmorType.LEGGINGS, 325);
    public static final Item REDSTONE_BOOTS = wearableArmor("redstone_boots", ModArmorMaterials.REDSTONE, ArmorType.BOOTS, 285);

    public static final Item REDSTONE_SWORD = register("redstone_sword", new Item(itemProperties("redstone_sword")));
    public static final Item REDSTONE_PICKAXE = register("redstone_pickaxe", new Item(itemProperties("redstone_pickaxe")));
    public static final Item REDSTONE_AXE = register("redstone_axe", new Item(itemProperties("redstone_axe")));
    public static final Item REDSTONE_HOE = register("redstone_hoe", new Item(itemProperties("redstone_hoe")));
    public static final Item REDSTONE_SHOVEL = register("redstone_shovel", new Item(itemProperties("redstone_shovel")));
    public static final Item REDSTONE_SPEAR = register("redstone_spear", new Item(itemProperties("redstone_spear")));
    public static final Item REDSTONE_SHIELD = register("redstone_shield", new Item(itemProperties("redstone_shield")));
    public static final Item REDSTONE_MACE = register("redstone_mace", new Item(itemProperties("redstone_mace")));
    public static final Item REDSTONE_TOTEM = tierTotem("redstone_totem");
    public static final Item PULSE_WIND_CHARGE = register("pulse_wind_charge", new Item(itemProperties("pulse_wind_charge")));
    public static final Item REDSTONE_ENERGY_CRYSTAL = register("redstone_energy_crystal",
            new Item(itemProperties("redstone_energy_crystal").food(REDSTONE_ENERGY_CRYSTAL_FOOD)));
    public static final Item REDSTONE_BONE = register("redstone_bone", new Item(itemProperties("redstone_bone")));

    // Tier 6: Lapis Lazuli Ore
    public static final Item LAPIS_HELMET = wearableArmor("lapis_helmet", ModArmorMaterials.LAPIS, ArmorType.HELMET, 250);
    public static final Item LAPIS_CHESTPLATE = wearableArmor("lapis_chestplate", ModArmorMaterials.LAPIS, ArmorType.CHESTPLATE, 360);
    public static final Item LAPIS_LEGGINGS = wearableArmor("lapis_leggings", ModArmorMaterials.LAPIS, ArmorType.LEGGINGS, 340);
    public static final Item LAPIS_BOOTS = wearableArmor("lapis_boots", ModArmorMaterials.LAPIS, ArmorType.BOOTS, 295);

    public static final Item LAPIS_SWORD = register("lapis_sword", new Item(itemProperties("lapis_sword")));
    public static final Item LAPIS_PICKAXE = register("lapis_pickaxe", new Item(itemProperties("lapis_pickaxe")));
    public static final Item LAPIS_AXE = register("lapis_axe", new Item(itemProperties("lapis_axe")));
    public static final Item LAPIS_HOE = register("lapis_hoe", new Item(itemProperties("lapis_hoe")));
    public static final Item LAPIS_SHOVEL = register("lapis_shovel", new Item(itemProperties("lapis_shovel")));
    public static final Item LAPIS_SPEAR = register("lapis_spear", new Item(itemProperties("lapis_spear")));
    public static final Item LAPIS_SHIELD = register("lapis_shield", new Item(itemProperties("lapis_shield")));
    public static final Item LAPIS_MACE = register("lapis_mace", new Item(itemProperties("lapis_mace")));
    public static final Item LAPIS_TOTEM = tierTotem("lapis_totem");
    public static final Item ARCANE_WIND_CHARGE = register("arcane_wind_charge", new Item(itemProperties("arcane_wind_charge")));
    public static final Item ARCANE_LAPIS_TART = register("arcane_lapis_tart",
            new Item(itemProperties("arcane_lapis_tart").food(ARCANE_LAPIS_TART_FOOD)));
    public static final Item LAPIS_BONE = register("lapis_bone", new Item(itemProperties("lapis_bone")));

    // Tier 7: Emerald Ore
    public static final Item EMERALD_HELMET = wearableArmor("emerald_helmet", ModArmorMaterials.EMERALD, ArmorType.HELMET, 363);
    public static final Item EMERALD_CHESTPLATE = wearableArmor("emerald_chestplate", ModArmorMaterials.EMERALD, ArmorType.CHESTPLATE, 528);
    public static final Item EMERALD_LEGGINGS = wearableArmor("emerald_leggings", ModArmorMaterials.EMERALD, ArmorType.LEGGINGS, 495);
    public static final Item EMERALD_BOOTS = wearableArmor("emerald_boots", ModArmorMaterials.EMERALD, ArmorType.BOOTS, 429);

    public static final Item EMERALD_SWORD = register("emerald_sword", new Item(itemProperties("emerald_sword")));
    public static final Item EMERALD_PICKAXE = register("emerald_pickaxe", new Item(itemProperties("emerald_pickaxe")));
    public static final Item EMERALD_AXE = register("emerald_axe", new Item(itemProperties("emerald_axe")));
    public static final Item EMERALD_HOE = register("emerald_hoe", new Item(itemProperties("emerald_hoe")));
    public static final Item EMERALD_SHOVEL = register("emerald_shovel", new Item(itemProperties("emerald_shovel")));
    public static final Item EMERALD_SPEAR = register("emerald_spear", new Item(itemProperties("emerald_spear")));
    public static final Item EMERALD_SHIELD = register("emerald_shield", new Item(itemProperties("emerald_shield")));
    public static final Item EMERALD_MACE = register("emerald_mace", new Item(itemProperties("emerald_mace")));
    public static final Item EMERALD_TOTEM = tierTotem("emerald_totem");
    public static final Item VERDANT_WIND_CHARGE = register("verdant_wind_charge", new Item(itemProperties("verdant_wind_charge")));
    public static final Item EMERALD_BLESSING_FRUIT = register("emerald_blessing_fruit",
            new Item(itemProperties("emerald_blessing_fruit").food(EMERALD_BLESSING_FRUIT_FOOD)));
    public static final Item EMERALD_BONE = register("emerald_bone", new Item(itemProperties("emerald_bone")));

    // Tier 8: Diamond Ore
    public static final Item DIAMOND_HELMET = wearableArmor("diamond_helmet", ModArmorMaterials.DIAMOND, ArmorType.HELMET, 400);
    public static final Item DIAMOND_CHESTPLATE = wearableArmor("diamond_chestplate", ModArmorMaterials.DIAMOND, ArmorType.CHESTPLATE, 580);
    public static final Item DIAMOND_LEGGINGS = wearableArmor("diamond_leggings", ModArmorMaterials.DIAMOND, ArmorType.LEGGINGS, 540);
    public static final Item DIAMOND_BOOTS = wearableArmor("diamond_boots", ModArmorMaterials.DIAMOND, ArmorType.BOOTS, 470);

    public static final Item DIAMOND_SWORD = register("diamond_sword", new Item(itemProperties("diamond_sword")));
    public static final Item DIAMOND_PICKAXE = register("diamond_pickaxe", new Item(itemProperties("diamond_pickaxe")));
    public static final Item DIAMOND_AXE = register("diamond_axe", new Item(itemProperties("diamond_axe")));
    public static final Item DIAMOND_HOE = register("diamond_hoe", new Item(itemProperties("diamond_hoe")));
    public static final Item DIAMOND_SHOVEL = register("diamond_shovel", new Item(itemProperties("diamond_shovel")));
    public static final Item DIAMOND_SPEAR = register("diamond_spear", new Item(itemProperties("diamond_spear")));
    public static final Item DIAMOND_SHIELD = register("diamond_shield", new Item(itemProperties("diamond_shield")));
    public static final Item DIAMOND_MACE = register("diamond_mace", new Item(itemProperties("diamond_mace")));
    public static final Item DIAMOND_TOTEM = tierTotem("diamond_totem");
    public static final Item DIAMOND_WIND_CHARGE = register("diamond_wind_charge", new Item(itemProperties("diamond_wind_charge")));
    public static final Item BRILLIANT_DIAMOND_FRUIT = register("brilliant_diamond_fruit",
            new Item(itemProperties("brilliant_diamond_fruit").food(BRILLIANT_DIAMOND_FRUIT_FOOD)));
    public static final Item DIAMOND_BONE = register("diamond_bone", new Item(itemProperties("diamond_bone")));

    // Tier 9: Nether Quartz Ore
    public static final Item QUARTZ_HELMET = wearableArmor("quartz_helmet", ModArmorMaterials.QUARTZ, ArmorType.HELMET, 430);
    public static final Item QUARTZ_CHESTPLATE = wearableArmor("quartz_chestplate", ModArmorMaterials.QUARTZ, ArmorType.CHESTPLATE, 620);
    public static final Item QUARTZ_LEGGINGS = wearableArmor("quartz_leggings", ModArmorMaterials.QUARTZ, ArmorType.LEGGINGS, 580);
    public static final Item QUARTZ_BOOTS = wearableArmor("quartz_boots", ModArmorMaterials.QUARTZ, ArmorType.BOOTS, 510);

    public static final Item QUARTZ_SWORD = register("quartz_sword", new Item(itemProperties("quartz_sword")));
    public static final Item QUARTZ_PICKAXE = register("quartz_pickaxe", new Item(itemProperties("quartz_pickaxe")));
    public static final Item QUARTZ_AXE = register("quartz_axe", new Item(itemProperties("quartz_axe")));
    public static final Item QUARTZ_HOE = register("quartz_hoe", new Item(itemProperties("quartz_hoe")));
    public static final Item QUARTZ_SHOVEL = register("quartz_shovel", new Item(itemProperties("quartz_shovel")));
    public static final Item QUARTZ_SPEAR = register("quartz_spear", new Item(itemProperties("quartz_spear")));
    public static final Item QUARTZ_SHIELD = register("quartz_shield", new Item(itemProperties("quartz_shield")));
    public static final Item QUARTZ_MACE = register("quartz_mace", new Item(itemProperties("quartz_mace")));
    public static final Item QUARTZ_TOTEM = tierTotem("quartz_totem");
    public static final Item RIFT_WIND_CHARGE = register("rift_wind_charge", new Item(itemProperties("rift_wind_charge")));
    public static final Item QUARTZ_SOUL_CANDY = register("quartz_soul_candy",
            new Item(itemProperties("quartz_soul_candy").food(QUARTZ_SOUL_CANDY_FOOD)));
    public static final Item QUARTZ_BONE = register("quartz_bone", new Item(itemProperties("quartz_bone")));

    // Tier 10: Ancient Debris
    public static final Item DEBRIS_HELMET = wearableArmor("debris_helmet", ModArmorMaterials.DEBRIS, ArmorType.HELMET, 520);
    public static final Item DEBRIS_CHESTPLATE = wearableArmor("debris_chestplate", ModArmorMaterials.DEBRIS, ArmorType.CHESTPLATE, 760);
    public static final Item DEBRIS_LEGGINGS = wearableArmor("debris_leggings", ModArmorMaterials.DEBRIS, ArmorType.LEGGINGS, 710);
    public static final Item DEBRIS_BOOTS = wearableArmor("debris_boots", ModArmorMaterials.DEBRIS, ArmorType.BOOTS, 620);

    public static final Item DEBRIS_SWORD = register("debris_sword", new Item(itemProperties("debris_sword")));
    public static final Item DEBRIS_PICKAXE = register("debris_pickaxe", new Item(itemProperties("debris_pickaxe")));
    public static final Item DEBRIS_AXE = register("debris_axe", new Item(itemProperties("debris_axe")));
    public static final Item DEBRIS_HOE = register("debris_hoe", new Item(itemProperties("debris_hoe")));
    public static final Item DEBRIS_SHOVEL = register("debris_shovel", new Item(itemProperties("debris_shovel")));
    public static final Item DEBRIS_SPEAR = register("debris_spear", new Item(itemProperties("debris_spear")));
    public static final Item DEBRIS_SHIELD = register("debris_shield", new Item(itemProperties("debris_shield")));
    public static final Item DEBRIS_MACE = register("debris_mace", new Item(itemProperties("debris_mace")));
    public static final Item DEBRIS_TOTEM = tierTotem("debris_totem");
    public static final Item INFERNAL_WIND_CHARGE = register("infernal_wind_charge", new Item(itemProperties("infernal_wind_charge")));
    public static final Item MAGMA_CORE_AMBROSIA = register("magma_core_ambrosia",
            new Item(itemProperties("magma_core_ambrosia").food(MAGMA_CORE_AMBROSIA_FOOD)));
    public static final Item DEBRIS_BONE = register("debris_bone", new Item(itemProperties("debris_bone")));

    public static final CreativeModeTab ORES_GIVES_OP_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "main"),
            CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemGroup.oresgivesop.main"))
                    .icon(() -> new ItemStack(COAL_SWORD))
                    .displayItems((parameters, output) -> {
                        Item[] items = {
                                COAL_HELMET, COAL_CHESTPLATE, COAL_LEGGINGS, COAL_BOOTS,
                                COAL_SWORD, COAL_PICKAXE, COAL_AXE, COAL_HOE, COAL_SHOVEL,
                                COAL_SPEAR, COAL_SHIELD, COAL_MACE, COAL_TOTEM, COAL_WIND_CHARGE,
                                SMOKED_COAL_STEAK, COAL_BONE,
                                COPPER_HELMET, COPPER_CHESTPLATE, COPPER_LEGGINGS, COPPER_BOOTS,
                                COPPER_SWORD, COPPER_PICKAXE, COPPER_AXE, COPPER_HOE, COPPER_SHOVEL,
                                COPPER_SPEAR, COPPER_SHIELD, COPPER_MACE, COPPER_TOTEM, STORM_WIND_CHARGE,
                                CHARGED_COPPER_APPLE, COPPER_BONE,
                                IRON_HELMET, IRON_CHESTPLATE, IRON_LEGGINGS, IRON_BOOTS,
                                IRON_SWORD, IRON_PICKAXE, IRON_AXE, IRON_HOE, IRON_SHOVEL,
                                IRON_SPEAR, IRON_SHIELD, IRON_MACE, IRON_TOTEM, STEEL_WIND_CHARGE,
                                IRONCLAD_BERRY, IRON_BONE,
                                GOLD_HELMET, GOLD_CHESTPLATE, GOLD_LEGGINGS, GOLD_BOOTS,
                                GOLD_SWORD, GOLD_PICKAXE, GOLD_AXE, GOLD_HOE, GOLD_SHOVEL,
                                GOLD_SPEAR, GOLD_SHIELD, GOLD_MACE, GOLD_TOTEM, GILDED_WIND_CHARGE,
                                GILDED_HONEY_BREAD, GOLD_BONE,
                                REDSTONE_HELMET, REDSTONE_CHESTPLATE, REDSTONE_LEGGINGS, REDSTONE_BOOTS,
                                REDSTONE_SWORD, REDSTONE_PICKAXE, REDSTONE_AXE, REDSTONE_HOE, REDSTONE_SHOVEL,
                                REDSTONE_SPEAR, REDSTONE_SHIELD, REDSTONE_MACE, REDSTONE_TOTEM, PULSE_WIND_CHARGE,
                                REDSTONE_ENERGY_CRYSTAL, REDSTONE_BONE,
                                LAPIS_HELMET, LAPIS_CHESTPLATE, LAPIS_LEGGINGS, LAPIS_BOOTS,
                                LAPIS_SWORD, LAPIS_PICKAXE, LAPIS_AXE, LAPIS_HOE, LAPIS_SHOVEL,
                                LAPIS_SPEAR, LAPIS_SHIELD, LAPIS_MACE, LAPIS_TOTEM, ARCANE_WIND_CHARGE,
                                ARCANE_LAPIS_TART, LAPIS_BONE,
                                EMERALD_HELMET, EMERALD_CHESTPLATE, EMERALD_LEGGINGS, EMERALD_BOOTS,
                                EMERALD_SWORD, EMERALD_PICKAXE, EMERALD_AXE, EMERALD_HOE, EMERALD_SHOVEL,
                                EMERALD_SPEAR, EMERALD_SHIELD, EMERALD_MACE, EMERALD_TOTEM, VERDANT_WIND_CHARGE,
                                EMERALD_BLESSING_FRUIT, EMERALD_BONE,
                                DIAMOND_HELMET, DIAMOND_CHESTPLATE, DIAMOND_LEGGINGS, DIAMOND_BOOTS,
                                DIAMOND_SWORD, DIAMOND_PICKAXE, DIAMOND_AXE, DIAMOND_HOE, DIAMOND_SHOVEL,
                                DIAMOND_SPEAR, DIAMOND_SHIELD, DIAMOND_MACE, DIAMOND_TOTEM, DIAMOND_WIND_CHARGE,
                                BRILLIANT_DIAMOND_FRUIT, DIAMOND_BONE,
                                QUARTZ_HELMET, QUARTZ_CHESTPLATE, QUARTZ_LEGGINGS, QUARTZ_BOOTS,
                                QUARTZ_SWORD, QUARTZ_PICKAXE, QUARTZ_AXE, QUARTZ_HOE, QUARTZ_SHOVEL,
                                QUARTZ_SPEAR, QUARTZ_SHIELD, QUARTZ_MACE, QUARTZ_TOTEM, RIFT_WIND_CHARGE,
                                QUARTZ_SOUL_CANDY, QUARTZ_BONE,
                                DEBRIS_HELMET, DEBRIS_CHESTPLATE, DEBRIS_LEGGINGS, DEBRIS_BOOTS,
                                DEBRIS_SWORD, DEBRIS_PICKAXE, DEBRIS_AXE, DEBRIS_HOE, DEBRIS_SHOVEL,
                                DEBRIS_SPEAR, DEBRIS_SHIELD, DEBRIS_MACE, DEBRIS_TOTEM, INFERNAL_WIND_CHARGE,
                                MAGMA_CORE_AMBROSIA, DEBRIS_BONE
                        };

                        for (Item item : items) {
                            output.accept(item);
                        }
                    })
                    .build()
    );

    private static Item register(String name, Item item) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, name),
                item
        );
    }

    public static void registerModItems() {
        OresGivesOpMod.LOGGER.info("Registering Ores Gives OP items...");
    }
}t.ArmorMaterial;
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

    /*
     * Every Item receives its own Properties instance with its registry key
     * assigned before the Item constructor runs.
     */
    private static Item.Properties itemProperties(String name) {
        ResourceKey<Item> itemKey = ResourceKey.create(
                Registries.ITEM,
                Identifier.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, name)
        );

        return new Item.Properties().setId(itemKey);
    }

    private static Item wearableArmor(
            String name,
            ArmorMaterial material,
            ArmorType slotType,
            int durability
    ) {
        Item.Properties props = itemProperties(name)
                .humanoidArmor(material, slotType)
                .durability(durability);

        return register(name, new Item(props));
    }

    // Tier 1: Coal Ore
    public static final Item COAL_HELMET = wearableArmor("coal_helmet", ModArmorMaterials.COAL, ArmorType.HELMET, 120);
    public static final Item COAL_CHESTPLATE = wearableArmor("coal_chestplate", ModArmorMaterials.COAL, ArmorType.CHESTPLATE, 170);
    public static final Item COAL_LEGGINGS = wearableArmor("coal_leggings", ModArmorMaterials.COAL, ArmorType.LEGGINGS, 160);
    public static final Item COAL_BOOTS = wearableArmor("coal_boots", ModArmorMaterials.COAL, ArmorType.BOOTS, 135);

    public static final Item COAL_SWORD = register("coal_sword", new Item(itemProperties("coal_sword")));
    public static final Item COAL_PICKAXE = register("coal_pickaxe", new Item(itemProperties("coal_pickaxe")));
    public static final Item COAL_AXE = register("coal_axe", new Item(itemProperties("coal_axe")));
    public static final Item COAL_HOE = register("coal_hoe", new Item(itemProperties("coal_hoe")));
    public static final Item COAL_SHOVEL = register("coal_shovel", new Item(itemProperties("coal_shovel")));
    public static final Item COAL_SPEAR = register("coal_spear", new Item(itemProperties("coal_spear")));
    public static final Item COAL_SHIELD = register("coal_shield", new Item(itemProperties("coal_shield")));
    public static final Item COAL_MACE = register("coal_mace", new Item(itemProperties("coal_mace")));
    public static final Item COAL_TOTEM = register("coal_totem", new Item(itemProperties("coal_totem")));
    public static final Item COAL_WIND_CHARGE = register("coal_wind_charge", new Item(itemProperties("coal_wind_charge")));
    public static final Item SMOKED_COAL_STEAK = register("smoked_coal_steak",
            new Item(itemProperties("smoked_coal_steak").food(SMOKED_COAL_STEAK_FOOD)));
    public static final Item COAL_BONE = register("coal_bone", new Item(itemProperties("coal_bone")));

    // Tier 2: Copper Ore
    public static final Item COPPER_HELMET = wearableArmor("copper_helmet", ModArmorMaterials.COPPER, ArmorType.HELMET, 165);
    public static final Item COPPER_CHESTPLATE = wearableArmor("copper_chestplate", ModArmorMaterials.COPPER, ArmorType.CHESTPLATE, 240);
    public static final Item COPPER_LEGGINGS = wearableArmor("copper_leggings", ModArmorMaterials.COPPER, ArmorType.LEGGINGS, 225);
    public static final Item COPPER_BOOTS = wearableArmor("copper_boots", ModArmorMaterials.COPPER, ArmorType.BOOTS, 195);

    public static final Item COPPER_SWORD = register("copper_sword", new Item(itemProperties("copper_sword")));
    public static final Item COPPER_PICKAXE = register("copper_pickaxe", new Item(itemProperties("copper_pickaxe")));
    public static final Item COPPER_AXE = register("copper_axe", new Item(itemProperties("copper_axe")));
    public static final Item COPPER_HOE = register("copper_hoe", new Item(itemProperties("copper_hoe")));
    public static final Item COPPER_SHOVEL = register("copper_shovel", new Item(itemProperties("copper_shovel")));
    public static final Item COPPER_SPEAR = register("copper_spear", new Item(itemProperties("copper_spear")));
    public static final Item COPPER_SHIELD = register("copper_shield", new Item(itemProperties("copper_shield")));
    public static final Item COPPER_MACE = register("copper_mace", new Item(itemProperties("copper_mace")));
    public static final Item COPPER_TOTEM = register("copper_totem", new Item(itemProperties("copper_totem")));
    public static final Item STORM_WIND_CHARGE = register("storm_wind_charge", new Item(itemProperties("storm_wind_charge")));
    public static final Item CHARGED_COPPER_APPLE = register("charged_copper_apple",
            new Item(itemProperties("charged_copper_apple").food(CHARGED_COPPER_APPLE_FOOD)));
    public static final Item COPPER_BONE = register("copper_bone", new Item(itemProperties("copper_bone")));

    // Tier 3: Iron Ore
    public static final Item IRON_HELMET = wearableArmor("iron_helmet", ModArmorMaterials.IRON, ArmorType.HELMET, 220);
    public static final Item IRON_CHESTPLATE = wearableArmor("iron_chestplate", ModArmorMaterials.IRON, ArmorType.CHESTPLATE, 320);
    public static final Item IRON_LEGGINGS = wearableArmor("iron_leggings", ModArmorMaterials.IRON, ArmorType.LEGGINGS, 300);
    public static final Item IRON_BOOTS = wearableArmor("iron_boots", ModArmorMaterials.IRON, ArmorType.BOOTS, 260);

    public static final Item IRON_SWORD = register("iron_sword", new Item(itemProperties("iron_sword")));
    public static final Item IRON_PICKAXE = register("iron_pickaxe", new Item(itemProperties("iron_pickaxe")));
    public static final Item IRON_AXE = register("iron_axe", new Item(itemProperties("iron_axe")));
    public static final Item IRON_HOE = register("iron_hoe", new Item(itemProperties("iron_hoe")));
    public static final Item IRON_SHOVEL = register("iron_shovel", new Item(itemProperties("iron_shovel")));
    public static final Item IRON_SPEAR = register("iron_spear", new Item(itemProperties("iron_spear")));
    public static final Item IRON_SHIELD = register("iron_shield", new Item(itemProperties("iron_shield")));
    public static final Item IRON_MACE = register("iron_mace", new Item(itemProperties("iron_mace")));
    public static final Item IRON_TOTEM = register("iron_totem", new Item(itemProperties("iron_totem")));
    public static final Item STEEL_WIND_CHARGE = register("steel_wind_charge", new Item(itemProperties("steel_wind_charge")));
    public static final Item IRONCLAD_BERRY = register("ironclad_berry",
            new Item(itemProperties("ironclad_berry").food(IRONCLAD_BERRY_FOOD)));
    public static final Item IRON_BONE = register("iron_bone", new Item(itemProperties("iron_bone")));

    // Tier 4: Gold Ore
    public static final Item GOLD_HELMET = wearableArmor("gold_helmet", ModArmorMaterials.GOLD, ArmorType.HELMET, 140);
    public static final Item GOLD_CHESTPLATE = wearableArmor("gold_chestplate", ModArmorMaterials.GOLD, ArmorType.CHESTPLATE, 200);
    public static final Item GOLD_LEGGINGS = wearableArmor("gold_leggings", ModArmorMaterials.GOLD, ArmorType.LEGGINGS, 185);
    public static final Item GOLD_BOOTS = wearableArmor("gold_boots", ModArmorMaterials.GOLD, ArmorType.BOOTS, 160);

    public static final Item GOLD_SWORD = register("gold_sword", new Item(itemProperties("gold_sword")));
    public static final Item GOLD_PICKAXE = register("gold_pickaxe", new Item(itemProperties("gold_pickaxe")));
    public static final Item GOLD_AXE = register("gold_axe", new Item(itemProperties("gold_axe")));
    public static final Item GOLD_HOE = register("gold_hoe", new Item(itemProperties("gold_hoe")));
    public static final Item GOLD_SHOVEL = register("gold_shovel", new Item(itemProperties("gold_shovel")));
    public static final Item GOLD_SPEAR = register("gold_spear", new Item(itemProperties("gold_spear")));
    public static final Item GOLD_SHIELD = register("gold_shield", new Item(itemProperties("gold_shield")));
    public static final Item GOLD_MACE = register("gold_mace", new Item(itemProperties("gold_mace")));
    public static final Item GOLD_TOTEM = register("gold_totem", new Item(itemProperties("gold_totem")));
    public static final Item GILDED_WIND_CHARGE = register("gilded_wind_charge", new Item(itemProperties("gilded_wind_charge")));
    public static final Item GILDED_HONEY_BREAD = register("gilded_honey_bread",
            new Item(itemProperties("gilded_honey_bread").food(GILDED_HONEY_BREAD_FOOD)));
    public static final Item GOLD_BONE = register("gold_bone", new Item(itemProperties("gold_bone")));

    // Tier 5: Redstone Ore
    public static final Item REDSTONE_HELMET = wearableArmor("redstone_helmet", ModArmorMaterials.REDSTONE, ArmorType.HELMET, 240);
    public static final Item REDSTONE_CHESTPLATE = wearableArmor("redstone_chestplate", ModArmorMaterials.REDSTONE, ArmorType.CHESTPLATE, 350);
    public static final Item REDSTONE_LEGGINGS = wearableArmor("redstone_leggings", ModArmorMaterials.REDSTONE, ArmorType.LEGGINGS, 325);
    public static final Item REDSTONE_BOOTS = wearableArmor("redstone_boots", ModArmorMaterials.REDSTONE, ArmorType.BOOTS, 285);

    public static final Item REDSTONE_SWORD = register("redstone_sword", new Item(itemProperties("redstone_sword")));
    public static final Item REDSTONE_PICKAXE = register("redstone_pickaxe", new Item(itemProperties("redstone_pickaxe")));
    public static final Item REDSTONE_AXE = register("redstone_axe", new Item(itemProperties("redstone_axe")));
    public static final Item REDSTONE_HOE = register("redstone_hoe", new Item(itemProperties("redstone_hoe")));
    public static final Item REDSTONE_SHOVEL = register("redstone_shovel", new Item(itemProperties("redstone_shovel")));
    public static final Item REDSTONE_SPEAR = register("redstone_spear", new Item(itemProperties("redstone_spear")));
    public static final Item REDSTONE_SHIELD = register("redstone_shield", new Item(itemProperties("redstone_shield")));
    public static final Item REDSTONE_MACE = register("redstone_mace", new Item(itemProperties("redstone_mace")));
    public static final Item REDSTONE_TOTEM = register("redstone_totem", new Item(itemProperties("redstone_totem")));
    public static final Item PULSE_WIND_CHARGE = register("pulse_wind_charge", new Item(itemProperties("pulse_wind_charge")));
    public static final Item REDSTONE_ENERGY_CRYSTAL = register("redstone_energy_crystal",
            new Item(itemProperties("redstone_energy_crystal").food(REDSTONE_ENERGY_CRYSTAL_FOOD)));
    public static final Item REDSTONE_BONE = register("redstone_bone", new Item(itemProperties("redstone_bone")));

    // Tier 6: Lapis Lazuli Ore
    public static final Item LAPIS_HELMET = wearableArmor("lapis_helmet", ModArmorMaterials.LAPIS, ArmorType.HELMET, 250);
    public static final Item LAPIS_CHESTPLATE = wearableArmor("lapis_chestplate", ModArmorMaterials.LAPIS, ArmorType.CHESTPLATE, 360);
    public static final Item LAPIS_LEGGINGS = wearableArmor("lapis_leggings", ModArmorMaterials.LAPIS, ArmorType.LEGGINGS, 340);
    public static final Item LAPIS_BOOTS = wearableArmor("lapis_boots", ModArmorMaterials.LAPIS, ArmorType.BOOTS, 295);

    public static final Item LAPIS_SWORD = register("lapis_sword", new Item(itemProperties("lapis_sword")));
    public static final Item LAPIS_PICKAXE = register("lapis_pickaxe", new Item(itemProperties("lapis_pickaxe")));
    public static final Item LAPIS_AXE = register("lapis_axe", new Item(itemProperties("lapis_axe")));
    public static final Item LAPIS_HOE = register("lapis_hoe", new Item(itemProperties("lapis_hoe")));
    public static final Item LAPIS_SHOVEL = register("lapis_shovel", new Item(itemProperties("lapis_shovel")));
    public static final Item LAPIS_SPEAR = register("lapis_spear", new Item(itemProperties("lapis_spear")));
    public static final Item LAPIS_SHIELD = register("lapis_shield", new Item(itemProperties("lapis_shield")));
    public static final Item LAPIS_MACE = register("lapis_mace", new Item(itemProperties("lapis_mace")));
    public static final Item LAPIS_TOTEM = register("lapis_totem", new Item(itemProperties("lapis_totem")));
    public static final Item ARCANE_WIND_CHARGE = register("arcane_wind_charge", new Item(itemProperties("arcane_wind_charge")));
    public static final Item ARCANE_LAPIS_TART = register("arcane_lapis_tart",
            new Item(itemProperties("arcane_lapis_tart").food(ARCANE_LAPIS_TART_FOOD)));
    public static final Item LAPIS_BONE = register("lapis_bone", new Item(itemProperties("lapis_bone")));

    // Tier 7: Emerald Ore
    public static final Item EMERALD_HELMET = wearableArmor("emerald_helmet", ModArmorMaterials.EMERALD, ArmorType.HELMET, 363);
    public static final Item EMERALD_CHESTPLATE = wearableArmor("emerald_chestplate", ModArmorMaterials.EMERALD, ArmorType.CHESTPLATE, 528);
    public static final Item EMERALD_LEGGINGS = wearableArmor("emerald_leggings", ModArmorMaterials.EMERALD, ArmorType.LEGGINGS, 495);
    public static final Item EMERALD_BOOTS = wearableArmor("emerald_boots", ModArmorMaterials.EMERALD, ArmorType.BOOTS, 429);

    public static final Item EMERALD_SWORD = register("emerald_sword", new Item(itemProperties("emerald_sword")));
    public static final Item EMERALD_PICKAXE = register("emerald_pickaxe", new Item(itemProperties("emerald_pickaxe")));
    public static final Item EMERALD_AXE = register("emerald_axe", new Item(itemProperties("emerald_axe")));
    public static final Item EMERALD_HOE = register("emerald_hoe", new Item(itemProperties("emerald_hoe")));
    public static final Item EMERALD_SHOVEL = register("emerald_shovel", new Item(itemProperties("emerald_shovel")));
    public static final Item EMERALD_SPEAR = register("emerald_spear", new Item(itemProperties("emerald_spear")));
    public static final Item EMERALD_SHIELD = register("emerald_shield", new Item(itemProperties("emerald_shield")));
    public static final Item EMERALD_MACE = register("emerald_mace", new Item(itemProperties("emerald_mace")));
    public static final Item EMERALD_TOTEM = register("emerald_totem", new Item(itemProperties("emerald_totem")));
    public static final Item VERDANT_WIND_CHARGE = register("verdant_wind_charge", new Item(itemProperties("verdant_wind_charge")));
    public static final Item EMERALD_BLESSING_FRUIT = register("emerald_blessing_fruit",
            new Item(itemProperties("emerald_blessing_fruit").food(EMERALD_BLESSING_FRUIT_FOOD)));
    public static final Item EMERALD_BONE = register("emerald_bone", new Item(itemProperties("emerald_bone")));

    // Tier 8: Diamond Ore
    public static final Item DIAMOND_HELMET = wearableArmor("diamond_helmet", ModArmorMaterials.DIAMOND, ArmorType.HELMET, 400);
    public static final Item DIAMOND_CHESTPLATE = wearableArmor("diamond_chestplate", ModArmorMaterials.DIAMOND, ArmorType.CHESTPLATE, 580);
    public static final Item DIAMOND_LEGGINGS = wearableArmor("diamond_leggings", ModArmorMaterials.DIAMOND, ArmorType.LEGGINGS, 540);
    public static final Item DIAMOND_BOOTS = wearableArmor("diamond_boots", ModArmorMaterials.DIAMOND, ArmorType.BOOTS, 470);

    public static final Item DIAMOND_SWORD = register("diamond_sword", new Item(itemProperties("diamond_sword")));
    public static final Item DIAMOND_PICKAXE = register("diamond_pickaxe", new Item(itemProperties("diamond_pickaxe")));
    public static final Item DIAMOND_AXE = register("diamond_axe", new Item(itemProperties("diamond_axe")));
    public static final Item DIAMOND_HOE = register("diamond_hoe", new Item(itemProperties("diamond_hoe")));
    public static final Item DIAMOND_SHOVEL = register("diamond_shovel", new Item(itemProperties("diamond_shovel")));
    public static final Item DIAMOND_SPEAR = register("diamond_spear", new Item(itemProperties("diamond_spear")));
    public static final Item DIAMOND_SHIELD = register("diamond_shield", new Item(itemProperties("diamond_shield")));
    public static final Item DIAMOND_MACE = register("diamond_mace", new Item(itemProperties("diamond_mace")));
    public static final Item DIAMOND_TOTEM = register("diamond_totem", new Item(itemProperties("diamond_totem")));
    public static final Item DIAMOND_WIND_CHARGE = register("diamond_wind_charge", new Item(itemProperties("diamond_wind_charge")));
    public static final Item BRILLIANT_DIAMOND_FRUIT = register("brilliant_diamond_fruit",
            new Item(itemProperties("brilliant_diamond_fruit").food(BRILLIANT_DIAMOND_FRUIT_FOOD)));
    public static final Item DIAMOND_BONE = register("diamond_bone", new Item(itemProperties("diamond_bone")));

    // Tier 9: Nether Quartz Ore
    public static final Item QUARTZ_HELMET = wearableArmor("quartz_helmet", ModArmorMaterials.QUARTZ, ArmorType.HELMET, 430);
    public static final Item QUARTZ_CHESTPLATE = wearableArmor("quartz_chestplate", ModArmorMaterials.QUARTZ, ArmorType.CHESTPLATE, 620);
    public static final Item QUARTZ_LEGGINGS = wearableArmor("quartz_leggings", ModArmorMaterials.QUARTZ, ArmorType.LEGGINGS, 580);
    public static final Item QUARTZ_BOOTS = wearableArmor("quartz_boots", ModArmorMaterials.QUARTZ, ArmorType.BOOTS, 510);

    public static final Item QUARTZ_SWORD = register("quartz_sword", new Item(itemProperties("quartz_sword")));
    public static final Item QUARTZ_PICKAXE = register("quartz_pickaxe", new Item(itemProperties("quartz_pickaxe")));
    public static final Item QUARTZ_AXE = register("quartz_axe", new Item(itemProperties("quartz_axe")));
    public static final Item QUARTZ_HOE = register("quartz_hoe", new Item(itemProperties("quartz_hoe")));
    public static final Item QUARTZ_SHOVEL = register("quartz_shovel", new Item(itemProperties("quartz_shovel")));
    public static final Item QUARTZ_SPEAR = register("quartz_spear", new Item(itemProperties("quartz_spear")));
    public static final Item QUARTZ_SHIELD = register("quartz_shield", new Item(itemProperties("quartz_shield")));
    public static final Item QUARTZ_MACE = register("quartz_mace", new Item(itemProperties("quartz_mace")));
    public static final Item QUARTZ_TOTEM = register("quartz_totem", new Item(itemProperties("quartz_totem")));
    public static final Item RIFT_WIND_CHARGE = register("rift_wind_charge", new Item(itemProperties("rift_wind_charge")));
    public static final Item QUARTZ_SOUL_CANDY = register("quartz_soul_candy",
            new Item(itemProperties("quartz_soul_candy").food(QUARTZ_SOUL_CANDY_FOOD)));
    public static final Item QUARTZ_BONE = register("quartz_bone", new Item(itemProperties("quartz_bone")));

    // Tier 10: Ancient Debris
    public static final Item DEBRIS_HELMET = wearableArmor("debris_helmet", ModArmorMaterials.DEBRIS, ArmorType.HELMET, 520);
    public static final Item DEBRIS_CHESTPLATE = wearableArmor("debris_chestplate", ModArmorMaterials.DEBRIS, ArmorType.CHESTPLATE, 760);
    public static final Item DEBRIS_LEGGINGS = wearableArmor("debris_leggings", ModArmorMaterials.DEBRIS, ArmorType.LEGGINGS, 710);
    public static final Item DEBRIS_BOOTS = wearableArmor("debris_boots", ModArmorMaterials.DEBRIS, ArmorType.BOOTS, 620);

    public static final Item DEBRIS_SWORD = register("debris_sword", new Item(itemProperties("debris_sword")));
    public static final Item DEBRIS_PICKAXE = register("debris_pickaxe", new Item(itemProperties("debris_pickaxe")));
    public static final Item DEBRIS_AXE = register("debris_axe", new Item(itemProperties("debris_axe")));
    public static final Item DEBRIS_HOE = register("debris_hoe", new Item(itemProperties("debris_hoe")));
    public static final Item DEBRIS_SHOVEL = register("debris_shovel", new Item(itemProperties("debris_shovel")));
    public static final Item DEBRIS_SPEAR = register("debris_spear", new Item(itemProperties("debris_spear")));
    public static final Item DEBRIS_SHIELD = register("debris_shield", new Item(itemProperties("debris_shield")));
    public static final Item DEBRIS_MACE = register("debris_mace", new Item(itemProperties("debris_mace")));
    public static final Item DEBRIS_TOTEM = register("debris_totem", new Item(itemProperties("debris_totem")));
    public static final Item INFERNAL_WIND_CHARGE = register("infernal_wind_charge", new Item(itemProperties("infernal_wind_charge")));
    public static final Item MAGMA_CORE_AMBROSIA = register("magma_core_ambrosia",
            new Item(itemProperties("magma_core_ambrosia").food(MAGMA_CORE_AMBROSIA_FOOD)));
    public static final Item DEBRIS_BONE = register("debris_bone", new Item(itemProperties("debris_bone")));

    public static final CreativeModeTab ORES_GIVES_OP_TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, "main"),
            CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .title(Component.translatable("itemGroup.oresgivesop.main"))
                    .icon(() -> new ItemStack(COAL_SWORD))
                    .displayItems((parameters, output) -> {
                        Item[] items = {
                                COAL_HELMET, COAL_CHESTPLATE, COAL_LEGGINGS, COAL_BOOTS,
                                COAL_SWORD, COAL_PICKAXE, COAL_AXE, COAL_HOE, COAL_SHOVEL,
                                COAL_SPEAR, COAL_SHIELD, COAL_MACE, COAL_TOTEM, COAL_WIND_CHARGE,
                                SMOKED_COAL_STEAK, COAL_BONE,
                                COPPER_HELMET, COPPER_CHESTPLATE, COPPER_LEGGINGS, COPPER_BOOTS,
                                COPPER_SWORD, COPPER_PICKAXE, COPPER_AXE, COPPER_HOE, COPPER_SHOVEL,
                                COPPER_SPEAR, COPPER_SHIELD, COPPER_MACE, COPPER_TOTEM, STORM_WIND_CHARGE,
                                CHARGED_COPPER_APPLE, COPPER_BONE,
                                IRON_HELMET, IRON_CHESTPLATE, IRON_LEGGINGS, IRON_BOOTS,
                                IRON_SWORD, IRON_PICKAXE, IRON_AXE, IRON_HOE, IRON_SHOVEL,
                                IRON_SPEAR, IRON_SHIELD, IRON_MACE, IRON_TOTEM, STEEL_WIND_CHARGE,
                                IRONCLAD_BERRY, IRON_BONE,
                                GOLD_HELMET, GOLD_CHESTPLATE, GOLD_LEGGINGS, GOLD_BOOTS,
                                GOLD_SWORD, GOLD_PICKAXE, GOLD_AXE, GOLD_HOE, GOLD_SHOVEL,
                                GOLD_SPEAR, GOLD_SHIELD, GOLD_MACE, GOLD_TOTEM, GILDED_WIND_CHARGE,
                                GILDED_HONEY_BREAD, GOLD_BONE,
                                REDSTONE_HELMET, REDSTONE_CHESTPLATE, REDSTONE_LEGGINGS, REDSTONE_BOOTS,
                                REDSTONE_SWORD, REDSTONE_PICKAXE, REDSTONE_AXE, REDSTONE_HOE, REDSTONE_SHOVEL,
                                REDSTONE_SPEAR, REDSTONE_SHIELD, REDSTONE_MACE, REDSTONE_TOTEM, PULSE_WIND_CHARGE,
                                REDSTONE_ENERGY_CRYSTAL, REDSTONE_BONE,
                                LAPIS_HELMET, LAPIS_CHESTPLATE, LAPIS_LEGGINGS, LAPIS_BOOTS,
                                LAPIS_SWORD, LAPIS_PICKAXE, LAPIS_AXE, LAPIS_HOE, LAPIS_SHOVEL,
                                LAPIS_SPEAR, LAPIS_SHIELD, LAPIS_MACE, LAPIS_TOTEM, ARCANE_WIND_CHARGE,
                                ARCANE_LAPIS_TART, LAPIS_BONE,
                                EMERALD_HELMET, EMERALD_CHESTPLATE, EMERALD_LEGGINGS, EMERALD_BOOTS,
                                EMERALD_SWORD, EMERALD_PICKAXE, EMERALD_AXE, EMERALD_HOE, EMERALD_SHOVEL,
                                EMERALD_SPEAR, EMERALD_SHIELD, EMERALD_MACE, EMERALD_TOTEM, VERDANT_WIND_CHARGE,
                                EMERALD_BLESSING_FRUIT, EMERALD_BONE,
                                DIAMOND_HELMET, DIAMOND_CHESTPLATE, DIAMOND_LEGGINGS, DIAMOND_BOOTS,
                                DIAMOND_SWORD, DIAMOND_PICKAXE, DIAMOND_AXE, DIAMOND_HOE, DIAMOND_SHOVEL,
                                DIAMOND_SPEAR, DIAMOND_SHIELD, DIAMOND_MACE, DIAMOND_TOTEM, DIAMOND_WIND_CHARGE,
                                BRILLIANT_DIAMOND_FRUIT, DIAMOND_BONE,
                                QUARTZ_HELMET, QUARTZ_CHESTPLATE, QUARTZ_LEGGINGS, QUARTZ_BOOTS,
                                QUARTZ_SWORD, QUARTZ_PICKAXE, QUARTZ_AXE, QUARTZ_HOE, QUARTZ_SHOVEL,
                                QUARTZ_SPEAR, QUARTZ_SHIELD, QUARTZ_MACE, QUARTZ_TOTEM, RIFT_WIND_CHARGE,
                                QUARTZ_SOUL_CANDY, QUARTZ_BONE,
                                DEBRIS_HELMET, DEBRIS_CHESTPLATE, DEBRIS_LEGGINGS, DEBRIS_BOOTS,
                                DEBRIS_SWORD, DEBRIS_PICKAXE, DEBRIS_AXE, DEBRIS_HOE, DEBRIS_SHOVEL,
                                DEBRIS_SPEAR, DEBRIS_SHIELD, DEBRIS_MACE, DEBRIS_TOTEM, INFERNAL_WIND_CHARGE,
                                MAGMA_CORE_AMBROSIA, DEBRIS_BONE
                        };

                        for (Item item : items) {
                            output.accept(item);
                        }
                    })
                    .build()
    );

    private static Item register(String name, Item item) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(OresGivesOpMod.MOD_ID, name),
                item
        );
    }

    public static void registerModItems() {
        OresGivesOpMod.LOGGER.info("Registering Ores Gives OP items...");
    }
}
