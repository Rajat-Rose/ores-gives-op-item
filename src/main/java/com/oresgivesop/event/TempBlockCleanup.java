package com.oresgivesop.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

public class TempBlockCleanup {
    private static final class TrackedBlock {
        final ResourceKey<Level> dimensionKey;
        final UUID ownerId;
        final BlockState originalState;
        final long expireTick;

        TrackedBlock(ResourceKey<Level> dimensionKey, UUID ownerId, BlockState originalState, long expireTick) {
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
                    ServerLevel level = server.getLevel(tb.dimensionKey);
                    if (level != null) {
                        BlockPos pos = BlockPos.of(entry.getKey());
                        if (level.getBlockState(pos).is(Blocks.SMOOTH_BASALT)) {
                            level.setBlockAndUpdate(pos, tb.originalState);
                        }
                    }
                    it.remove();
                }
            }
        });

        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> {
            cleanupForPlayer(server, handler.player.getUUID());
        });
    }

    public static void placeTempBasalt(ServerLevel level, UUID ownerId, BlockPos pos, int durationTicks) {
        BlockState currentState = level.getBlockState(pos);
        if (currentState.is(Blocks.LAVA) || currentState.is(Blocks.MAGMA_BLOCK)) {
            long key = pos.asLong();
            TRACKED.putIfAbsent(key, new TrackedBlock(
                    level.dimension(),
                    ownerId,
                    currentState,
                    worldTick + Math.max(20, durationTicks)
            ));
            level.setBlockAndUpdate(pos, Blocks.SMOOTH_BASALT.defaultBlockState());
            level.sendParticles(
                    ParticleTypes.FLAME,
                    pos.getX() + 0.5,
                    pos.getY() + 1.05,
                    pos.getZ() + 0.5,
                    4, 0.25, 0.05, 0.25, 0.01
            );
        }
    }

    public static void cleanupForPlayer(MinecraftServer server, UUID playerId) {
        if (playerId == null || TRACKED.isEmpty()) {
            return;
        }
        Iterator> it = TRACKED.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Long, TrackedBlock> entry = it.next();
            TrackedBlock tb = entry.getValue();
            if (playerId.equals(tb.ownerId)) {
                ServerLevel level = server.getLevel(tb.dimensionKey);
                if (level != null) {
                    BlockPos pos = BlockPos.of(entry.getKey());
                    if (level.getBlockState(pos).is(Blocks.SMOOTH_BASALT)) {
                        level.setBlockAndUpdate(pos, tb.originalState);
                    }
                }
                it.remove();
            }
        }
    }
}
