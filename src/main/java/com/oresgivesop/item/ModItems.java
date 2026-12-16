package com.oresgivesop.item;

import com.oresgivesop.OresGivesOpMod;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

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

    // Tier 1: Coal Ore
    public static final Item COAL_HELMET = register("coal_helmet", new Item(new Item.Properties()));
    public static final Item COAL_CHESTPLATE = register("coal_chestplate", new Item(new Item.Properties()));
    public static final Item COAL_LEGGINGS = register("coal_leggings", new Item(new Item.Properties()));
    public static final Item COAL_BOOTS = register("coal_boots", new Item(new Item.Properties()));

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

    // Tier 2: Copper Ore
    public static final Item COPPER_HELMET = register("copper_helmet", new Item(new Item.Properties()));
    public static final Item COPPER_CHESTPLATE = register("copper_chestplate", new Item(new Item.Properties()));
    public static final Item COPPER_LEGGINGS = register("copper_leggings", new Item(new Item.Properties()));
    public static final Item COPPER_BOOTS = register("copper_boots", new Item(new Item.Properties()));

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
