package dev.shadowsoffire.attributeslib.api.events;

import net.fabricmc.fabric.api.event.Event;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LivingHurtEventTest {

    @Test
    void hurtListenersAllRunAfterOneChangesAmount() {
        Event<LivingHurtEvent> event = LivingHurtEvent.createEvent();
        event.register((source, damaged, amount) -> amount * 2);
        event.register((source, damaged, amount) -> amount + 1);

        assertEquals(11f, event.invoker().onLivingHurt(null, null, 5f));
    }

    @Test
    void hurtPhasesRunHighThenDefaultThenLowest() {
        Event<LivingHurtEvent> event = LivingHurtEvent.createEvent();
        List<String> seen = new ArrayList<>();
        event.register(LivingHurtEvent.LOWEST, (source, damaged, amount) -> {
            seen.add("lowest " + amount);
            return amount;
        });
        event.register((source, damaged, amount) -> {
            seen.add("default " + amount);
            return amount;
        });
        event.register(LivingHurtEvent.HIGH, (source, damaged, amount) -> {
            seen.add("high " + amount);
            return amount * 2;
        });

        event.invoker().onLivingHurt(null, null, 5f);

        assertEquals(List.of("high 5.0", "default 10.0", "lowest 10.0"), seen);
    }
}
