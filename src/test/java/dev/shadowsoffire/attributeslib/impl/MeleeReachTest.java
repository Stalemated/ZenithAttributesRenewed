package dev.shadowsoffire.attributeslib.impl;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MeleeReachTest {

    @Test
    void survivalPlayerWithoutReachBonusReachesThreeBlocks() {
        assertEquals(3.0, MeleeReach.forPlayer(0, false));
    }

    @Test
    void creativePlayerWithReachBonusReachesSixBlocksPlusBonus() {
        assertEquals(7.5, MeleeReach.forPlayer(1.5, true));
    }

    @Test
    void reachBonusThatCancelsVanillaReachLeavesNoReachEvenInCreative() {
        assertEquals(0.0, MeleeReach.forPlayer(-3, true));
    }
}
