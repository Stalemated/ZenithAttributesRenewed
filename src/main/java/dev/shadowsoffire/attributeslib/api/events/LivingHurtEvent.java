package dev.shadowsoffire.attributeslib.api.events;

import dev.shadowsoffire.attributeslib.AttributesLib;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

public interface LivingHurtEvent {
    ResourceLocation HIGH = new ResourceLocation(AttributesLib.MODID, "high");
    ResourceLocation LOWEST = new ResourceLocation(AttributesLib.MODID, "lowest");

    Event<LivingHurtEvent> EVENT = createEvent();

    static Event<LivingHurtEvent> createEvent() {
        return EventFactory.createWithPhases(LivingHurtEvent.class, callbacks -> (source, damaged, amount) -> {
            float damage = amount;
            for (LivingHurtEvent callback : callbacks) {
                damage = callback.onLivingHurt(source, damaged, damage);
            }
            return damage;
        }, HIGH, Event.DEFAULT_PHASE, LOWEST);
    }

    float onLivingHurt(DamageSource source, LivingEntity damaged, float amount);
}
