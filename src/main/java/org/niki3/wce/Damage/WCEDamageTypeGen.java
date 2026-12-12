package org.niki3.wce.Damage;

import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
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
                            // for文で圧縮したい
                            bootstrapContext.register(
                                    WCEDamageTypes.EASTER_01,
                                    new DamageType(
                                            WCEDamageTypes.EASTER_01.identifier().getPath(),
                                            DamageScaling.NEVER,
                                            0.0F,
                                            DamageEffects.HURT,
                                            DeathMessageType.DEFAULT
                                    )
                            );
                            bootstrapContext.register(
                                    WCEDamageTypes.EASTER_02,
                                    new DamageType(
                                            WCEDamageTypes.EASTER_02.identifier().getPath(),
                                            DamageScaling.NEVER,
                                            0.0F,
                                            DamageEffects.HURT,
                                            DeathMessageType.DEFAULT
                                    )
                            );
                            bootstrapContext.register(
                                    WCEDamageTypes.EASTER_03,
                                    new DamageType(
                                            WCEDamageTypes.EASTER_03.identifier().getPath(),
                                            DamageScaling.NEVER,
                                            0.0F,
                                            DamageEffects.HURT,
                                            DeathMessageType.DEFAULT
                                    )
                            );
                            bootstrapContext.register(
                                    WCEDamageTypes.EASTER_04,
                                    new DamageType(
                                            WCEDamageTypes.EASTER_04.identifier().getPath(),
                                            DamageScaling.NEVER,
                                            0.0F,
                                            DamageEffects.HURT,
                                            DeathMessageType.DEFAULT
                                    )
                            );
                            bootstrapContext.register(
                                    WCEDamageTypes.EASTER_05,
                                    new DamageType(
                                            WCEDamageTypes.EASTER_05.identifier().getPath(),
                                            DamageScaling.NEVER,
                                            0.0F,
                                            DamageEffects.HURT,
                                            DeathMessageType.DEFAULT
                                    )
                            );
                            bootstrapContext.register(
                                    WCEDamageTypes.EASTER_06,
                                    new DamageType(
                                            WCEDamageTypes.EASTER_06.identifier().getPath(),
                                            DamageScaling.NEVER,
                                            0.0F,
                                            DamageEffects.HURT,
                                            DeathMessageType.DEFAULT
                                    )
                            );
                            bootstrapContext.register(
                                    WCEDamageTypes.EASTER_07,
                                    new DamageType(
                                            WCEDamageTypes.EASTER_07.identifier().getPath(),
                                            DamageScaling.NEVER,
                                            0.0F,
                                            DamageEffects.HURT,
                                            DeathMessageType.DEFAULT
                                    )
                            );
                            bootstrapContext.register(
                                    WCEDamageTypes.EASTER_08,
                                    new DamageType(
                                            WCEDamageTypes.EASTER_08.identifier().getPath(),
                                            DamageScaling.NEVER,
                                            0.0F,
                                            DamageEffects.HURT,
                                            DeathMessageType.DEFAULT
                                    )
                            );
                        })
        );
    }
}
