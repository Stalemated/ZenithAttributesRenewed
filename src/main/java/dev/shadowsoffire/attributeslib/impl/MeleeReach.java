package dev.shadowsoffire.attributeslib.impl;

public final class MeleeReach {

    private static final double VANILLA_REACH = 3;
    private static final double CREATIVE_BONUS = 3;

    private MeleeReach() {}

    public static double forPlayer(double attackRangeBonus, boolean creative) {
        double reach = VANILLA_REACH + attackRangeBonus;
        if (reach <= 0) return 0;
        return creative ? reach + CREATIVE_BONUS : reach;
    }
}
