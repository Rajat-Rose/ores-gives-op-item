package com.oresgivesop.event;

/**
 * Combat callbacks are owned and registered centrally by {@link ModEvents}.
 * This compatibility entry point intentionally registers no callbacks,
 * preventing duplicate AttackEntityCallback and UseItemCallback handling.
 */
public final class CombatGearEvents {
    private CombatGearEvents() {
    }

    public static void register() {
        // Intentionally empty: ModEvents is the single callback owner.
    }
}
