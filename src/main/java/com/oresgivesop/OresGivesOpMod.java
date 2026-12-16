package com.oresgivesop;

import com.oresgivesop.item.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OresGivesOpMod implements ModInitializer {
    public static final String MOD_ID = "oresgivesop";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.registerModItems();
        LOGGER.info("Ores Gives OP Item initialized!");
    }
}
