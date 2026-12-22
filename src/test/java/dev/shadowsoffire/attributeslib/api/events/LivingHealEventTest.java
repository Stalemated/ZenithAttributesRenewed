package dev.shadowsoffire.attributeslib.api.events;

import net.fabricmc.fabric.api.event.Event;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LivingHealEventTest {

    @Test
    void healListenersChainInRegistrationOrder() {
        Event<LivingHealEvent> event = LivingHealEvent.createEvent();
        event.register((entity, amount) -> amount + 1);
        event.register((entity, amount) -> amount * 2);

        assertEquals(10f, event.invoker().onLivingHeal(null, 4f));
    }

    @Test
    void highPhaseScalesHealingBeforeListenersRegisteredEarlier() {
        Event<LivingHealEvent> event = LivingHealEvent.createEvent();
        event.register((entity, amount) -> Math.max(amount - 2, 0));
        event.register(LivingHealEvent.HIGH, (entity, amount) -> amount * 1.5f);

        assertEquals(4f, event.invoker().onLivingHeal(null, 4f));
    }
}
