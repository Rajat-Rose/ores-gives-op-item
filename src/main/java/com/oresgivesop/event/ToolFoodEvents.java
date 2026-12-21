package com.oresgivesop.event;

import com.oresgivesop.item.ModItems;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ToolFoodEvents {
    private static final Map<UUID, ItemStack> ACTIVE_FOOD = new ConcurrentHashMap<>();
    private static final ThreadLocal<Boolean> AREA_BREAK_ACTIVE = ThreadLocal.withInitial(() -> false);

    public static void register() {
        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, blockEntity) -> {
            if (level.isClientSide() || AREA_BREAK_ACTIVE.get()
                    || !(player instanceof ServerPlayer serverPlayer)) {
                return;
            }

            Item item = serverPlayer.getMainHandItem().getItem();
            if (isTierPickaxe(item)) {
                handlePickaxeBreak((ServerLevel) level, serverPlayer, pos, state, item);
            } else if (isTierShovel(item)) {
                handleShovelBreak(serverPlayer, item);
            } else if (isTierHoe(item)) {
                handleHoeBreak((ServerLevel) level, pos, item);
            }
        });

        registerFoodCompletionHook();
    }

    private static void registerFoodCompletionHook() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                UUID id = player.getUUID();
                ItemStack previous = ACTIVE_FOOD.get(id);

                if (player.isUsingItem() && isCustomFood(player.getUseItem())) {
                    ACTIVE_FOOD.put(id, player.getUseItem().copy());
                    continue;
                }

                if (previous != null) {
                    ACTIVE_FOOD.remove(id);
                    if (player.getUseItemRemainingTicks() <= 0 && !player.isUsingItem()) {
                        ItemStack currentMain = player.getMainHandItem();
                        ItemStack currentOff = player.getOffhandItem();
                        boolean consumed =
                                (ItemStack.isSameItem(previous, currentMain) && currentMain.getCount() < previous.getCount())
                                        || (ItemStack.isSameItem(previous, currentOff) && currentOff.getCount() < previous.getCount())
                                        || (!currentMain.is(previous.getItem()) && !currentOff.is(previous.getItem()));

                        if (consumed) {
                            applyFoodBuffs(player, previous);
                        }
                    }
                }
            }
        });
    }

    private static void handlePickaxeBreak(ServerLevel level, ServerPlayer player, BlockPos pos, BlockState state, Item item) {
        if (item == ModItems.REDSTONE_PICKAXE || item == ModItems.DIAMOND_PICKAXE || item == ModItems.DEBRIS_PICKAXE) {
            player.addEffect(new MobEffectInstance(MobEffects.HASTE, 20 * 4, item == ModItems.DEBRIS_PICKAXE ? 2 : 1, true, false));
        }

        if (item == ModItems.DEBRIS_PICKAXE && state.is(Blocks.OBSIDIAN)) {
            player.giveExperiencePoints(3);
        } else if (item == ModItems.LAPIS_PICKAXE && state.is(Blocks.STONE)) {
            player.giveExperiencePoints(1);
        }

        if (item == ModItems.QUARTZ_PICKAXE) {
            TempBlockCleanup.placeTempBasalt(level, player.getUUID(), pos.below(), 80);
        }

        autoSmeltNearbyDrops(level, pos);
        excavateMatchingBlocks(level, player, pos, state, item);
    }

    private static void autoSmeltNearbyDrops(ServerLevel level, BlockPos pos) {
        AABB area = new AABB(pos).inflate(0.75);

        for (ItemEntity drop : level.getEntitiesOfClass(ItemEntity.class, area)) {
            ItemStack stack = drop.getItem();
            ItemStack smelted = getSmeltedDrop(stack);

            if (!smelted.isEmpty()) {
                drop.setItem(smelted);
            }
        }
    }

    private static ItemStack getSmeltedDrop(ItemStack stack) {
        Item result = null;

        if (stack.is(Items.RAW_IRON)) {
            result = Items.IRON_INGOT;
        } else if (stack.is(Items.RAW_COPPER)) {
            result = Items.COPPER_INGOT;
        } else if (stack.is(Items.RAW_GOLD)) {
            result = Items.GOLD_INGOT;
        } else if (stack.is(Items.ANCIENT_DEBRIS)) {
            result = Items.NETHERITE_SCRAP;
        }

        return result == null ? ItemStack.EMPTY : new ItemStack(result, stack.getCount());
    }

    private static void excavateMatchingBlocks(
            ServerLevel level,
            ServerPlayer player,
            BlockPos origin,
            BlockState originState,
            Item pickaxe
    ) {
        int radius = pickaxe == ModItems.DEBRIS_PICKAXE ? 3 : 1;

        AREA_BREAK_ACTIVE.set(true);
        try {
            for (BlockPos candidate : BlockPos.betweenClosed(
                    origin.getX() - radius,
                    origin.getY() - radius,
                    origin.getZ() - radius,
                    origin.getX() + radius,
                    origin.getY() + radius,
                    origin.getZ() + radius
            )) {
                BlockPos targetPos = candidate.immutable();

                if (targetPos.equals(origin)) {
                    continue;
                }

                BlockState targetState = level.getBlockState(targetPos);
                if (targetState.isAir()
                        || targetState.getBlock() != originState.getBlock()
                        || !targetState.is(BlockTags.MINEABLE_WITH_PICKAXE)
                        || targetState.getDestroySpeed(level, targetPos) < 0
                        || level.getBlockEntity(targetPos) != null) {
                    continue;
                }

                if (player.gameMode.destroyBlock(targetPos)) {
                    autoSmeltNearbyDrops(level, targetPos);
                }
            }
        } finally {
            AREA_BREAK_ACTIVE.set(false);
        }
    }

    public static boolean isAreaBreakInProgress() {
        return AREA_BREAK_ACTIVE.get();
    }

    private static void handleShovelBreak(ServerPlayer player, Item item) {
        if (item == ModItems.COPPER_SHOVEL || item == ModItems.GOLD_SHOVEL || item == ModItems.DEBRIS_SHOVEL) {
            player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 3, item == ModItems.DEBRIS_SHOVEL ? 1 : 0, true, false));
        }
    }

    private static void handleHoeBreak(ServerLevel level, BlockPos pos, Item item) {
        if (item == ModItems.EMERALD_HOE || item == ModItems.DEBRIS_HOE) {
            BlockPos below = pos.below();
            BlockState belowState = level.getBlockState(below);
            if (belowState.is(Blocks.DIRT) || belowState.is(Blocks.GRASS_BLOCK)) {
                level.setBlockAndUpdate(below, Blocks.FARMLAND.defaultBlockState());
            }
        }
    }

    public static void applyFoodBuffs(ServerPlayer player, ItemStack foodStack) {
        Item item = foodStack.getItem();
        if (item == ModItems.SMOKED_COAL_STEAK) {
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 20, 0));
        } else if (item == ModItems.CHARGED_COPPER_APPLE) {
            player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 25, 1));
        } else if (item == ModItems.IRONCLAD_BERRY) {
            player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 25, 0));
        } else if (item == ModItems.GILDED_HONEY_BREAD) {
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 40, 1));
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 10, 1));
        } else if (item == ModItems.REDSTONE_ENERGY_CRYSTAL) {
            player.addEffect(new MobEffectInstance(MobEffects.HASTE, 20 * 30, 2));
        } else if (item == ModItems.ARCANE_LAPIS_TART) {
            player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 20 * 60, 0));
            player.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 20 * 30, 0));
        } else if (item == ModItems.EMERALD_BLESSING_FRUIT) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 20, 2));
            player.addEffect(new MobEffectInstance(MobEffects.HERO_OF_THE_VILLAGE, 20 * 45, 1));
        } else if (item == ModItems.BRILLIANT_DIAMOND_FRUIT) {
            player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 20 * 35, 1));
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 45, 2));
        } else if (item == ModItems.QUARTZ_SOUL_CANDY) {
            player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 20 * 35, 1));
            player.addEffect(new MobEffectInstance(MobEffects.SPEED, 20 * 35, 1));
        } else if (item == ModItems.MAGMA_CORE_AMBROSIA) {
            player.clearFire();
            player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 20 * 180, 4));
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 20 * 60, 3));
            player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 20 * 90, 3));
            player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 20 * 360, 0));
            player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 20 * 60, 2));
            player.addEffect(new MobEffectInstance(MobEffects.HASTE, 20 * 60, 2));
        }
    }

    private static boolean isCustomFood(ItemStack stack) {
        Item item = stack.getItem();
        return item == ModItems.SMOKED_COAL_STEAK
                || item == ModItems.CHARGED_COPPER_APPLE
                || item == ModItems.IRONCLAD_BERRY
                || item == ModItems.GILDED_HONEY_BREAD
                || item == ModItems.REDSTONE_ENERGY_CRYSTAL
                || item == ModItems.ARCANE_LAPIS_TART
                || item == ModItems.EMERALD_BLESSING_FRUIT
                || item == ModItems.BRILLIANT_DIAMOND_FRUIT
                || item == ModItems.QUARTZ_SOUL_CANDY
                || item == ModItems.MAGMA_CORE_AMBROSIA;
    }

    private static boolean isTierPickaxe(Item item) {
        return item == ModItems.COAL_PICKAXE || item == ModItems.COPPER_PICKAXE || item == ModItems.IRON_PICKAXE
                || item == ModItems.GOLD_PICKAXE || item == ModItems.REDSTONE_PICKAXE || item == ModItems.LAPIS_PICKAXE
                || item == ModItems.EMERALD_PICKAXE || item == ModItems.DIAMOND_PICKAXE || item == ModItems.QUARTZ_PICKAXE
                || item == ModItems.DEBRIS_PICKAXE;
    }

    private static boolean isTierShovel(Item item) {
        return item == ModItems.COAL_SHOVEL || item == ModItems.COPPER_SHOVEL || item == ModItems.IRON_SHOVEL
                || item == ModItems.GOLD_SHOVEL || item == ModItems.REDSTONE_SHOVEL || item == ModItems.LAPIS_SHOVEL
                || item == ModItems.EMERALD_SHOVEL || item == ModItems.DIAMOND_SHOVEL || item == ModItems.QUARTZ_SHOVEL
                || item == ModItems.DEBRIS_SHOVEL;
    }

    private static boolean isTierHoe(Item item) {
        return item == ModItems.COAL_HOE || item == ModItems.COPPER_HOE || item == ModItems.IRON_HOE
                || item == ModItems.GOLD_HOE || item == ModItems.REDSTONE_HOE || item == ModItems.LAPIS_HOE
                || item == ModItems.EMERALD_HOE || item == ModItems.DIAMOND_HOE || item == ModItems.QUARTZ_HOE
                || item == ModItems.DEBRIS_HOE;
    }
}
