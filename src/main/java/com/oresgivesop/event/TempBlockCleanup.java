package com.oresgivesop.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_5321;
import net.minecraft.class_1937;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

public class TempBlockCleanup {
    private static final class TrackedBlock {
        final class_5321<class_1937> dimensionKey;
        final UUID ownerId;
        final class_2680 originalState;
        final long expireTick;

        TrackedBlock(class_5321<class_1937> dimensionKey, UUID ownerId, class_2680 originalState, long expireTick) {
            this.dimensionKey = dimensionKey;
            this.ownerId = ownerId;
            this.originalState = originalState;
            this.expireTick = expireTick;
        }
    }

    private static final Map<Long, TrackedBlock> TRACKED = new HashMap<>();
    private static long worldTick = 0L;

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            worldTick++;
            if (TRACKED.isEmpty()) {
                return;
            }
            Iterator> it = TRACKED.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Long, TrackedBlock> entry = it.next();
                TrackedBlock tb = entry.getValue();
                if (worldTick >= tb.expireTick) {
                    class_3218 level = server.method_3847(tb.dimensionKey);
                    if (level != null) {
                        class_2338 pos = class_2338.method_10092(entry.getKey());
                        if (level.method_8320(pos).method_27852(class_2246.field_29032)) {
                            level.method_8501(pos, tb.originalState);
                        }
                    }
                    it.remove();
                }
            }
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            UUID playerId = handler.player.method_5667();
            cleanupForPlayer(server, playerId);
        });
    }

    public static void placeTempBasalt(class_3218 level, UUID ownerId, class_2338 pos, int durationTicks) {
        class_2680 currentState = level.method_8320(pos);
        if (currentState.method_27852(class_2246.field_10164) || currentState.method_27852(class_2246.field_10092)) {
            long key = pos.method_10063();
            TRACKED.putIfAbsent(key, new TrackedBlock(
                    level.method_27983(),
                    ownerId,
                    currentState,
                    worldTick + Math.max(20, durationTicks)
            ));
            level.method_8501(pos, class_2246.field_29032.method_9564());
            level.method_65096(
                    class_2398.field_11240,
                    pos.method_10263() + 0.5,
                    pos.method_10264() + 1.05,
                    pos.method_10260() + 0.5,
                    4, 0.25, 0.05, 0.25, 0.01
            );
        }
    }

    public static void cleanupForPlayer(net.minecraft.server.MinecraftServer server, UUID playerId) {
        if (playerId == null || TRACKED.isEmpty()) {
            return;
        }
        Iterator> it = TRACKED.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Long, TrackedBlock> entry = it.next();
            TrackedBlock tb = entry.getValue();
            if (playerId.equals(tb.ownerId)) {
                class_3218 level = server.method_3847(tb.dimensionKey);
                if (level != null) {
                    class_2338 pos = class_2338.method_10092(entry.getKey());
                    if (level.method_8320(pos).method_27852(class_2246.field_29032)) {
                        level.method_8501(pos, tb.originalState);
                    }
                }
                it.remove();
            }
        }
    }
}
