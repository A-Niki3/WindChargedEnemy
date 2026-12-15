package org.niki3.wce.Damage;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageEffects;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DeathMessageType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class WCEDamageTypeGen {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event){
        event.createDatapackRegistryObjects(
                new RegistrySetBuilder()
                        .add(Registries.DAMAGE_TYPE, bootstrapContext -> {
                            for(ResourceKey<DamageType> key : WCEDamageTypes.EASTER_DAMAGE_TYPES){
                                bootstrapContext.register(
                                        key,
                                        new DamageType(
                                                key.identifier().getPath(),
                                                DamageScaling.NEVER,
                                                0.0F,
                                                DamageEffects.HURT,
                                                DeathMessageType.DEFAULT
                                        )
                                );
                            }
                        })
        );
    }
}
