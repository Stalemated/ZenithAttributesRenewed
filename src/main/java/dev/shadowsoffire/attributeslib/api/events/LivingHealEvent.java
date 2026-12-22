package dev.shadowsoffire.attributeslib.api.events;

import dev.shadowsoffire.attributeslib.AttributesLib;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public interface LivingHealEvent {
    ResourceLocation HIGH = new ResourceLocation(AttributesLib.MODID, "high");

    Event<LivingHealEvent> EVENT = createEvent();

    static Event<LivingHealEvent> createEvent() {
        return EventFactory.createWithPhases(LivingHealEvent.class,
                (listeners) -> (entity, amount) -> {
                    float healed = amount;
                    for (LivingHealEvent listener : listeners) {
                        healed = listener.onLivingHeal(entity, healed);
                    }
                    return healed;
                }, HIGH, Event.DEFAULT_PHASE);
    }

    float onLivingHeal(Entity entity, float amount);
}
