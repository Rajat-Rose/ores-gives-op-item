
package com.oresgivesop;

import com.oresgivesop.client.ModEntityRenderers;

import net.fabricmc.api.ClientModInitializer;

public class OresGivesOpClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ModEntityRenderers.register();

        OresGivesOpMod.LOGGER.info(
                "Ores Gives OP Item client initialized!"
        );
    }
}
