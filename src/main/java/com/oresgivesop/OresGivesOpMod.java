
package com.oresgivesop;

import com.oresgivesop.entity.ModEntities;
import com.oresgivesop.event.ArmorPassiveEvents;
import com.oresgivesop.event.BoneSummonEvents;
import com.oresgivesop.event.CombatGearEvents;
import com.oresgivesop.event.ModEvents;
import com.oresgivesop.event.MobDeathDrops;
import com.oresgivesop.event.OreDropEvents;
import com.oresgivesop.event.TempBlockCleanup;
import com.oresgivesop.event.ToolFoodEvents;
import com.oresgivesop.event.TotemEvents;
import com.oresgivesop.item.ModItems;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OresGivesOpMod implements ModInitializer {

    public static final String MOD_ID = "oresgivesop";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {

        ModItems.registerModItems();

        ModEntities.registerEntities();

        ModEvents.registerEvents();

        ArmorPassiveEvents.register();

        TempBlockCleanup.register();

        BoneSummonEvents.register();

        TotemEvents.register();

        CombatGearEvents.register();

        ToolFoodEvents.register();

        OreDropEvents.register();

        MobDeathDrops.register();

        LOGGER.info("Ores Gives OP Item initialized!");
    }
}
