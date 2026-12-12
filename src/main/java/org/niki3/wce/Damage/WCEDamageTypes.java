package org.niki3.wce.Damage;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

import java.util.List;

public class WCEDamageTypes {
    public static final ResourceKey<DamageType> EASTER_01 = create("easter_01");
    public static final ResourceKey<DamageType> EASTER_02 = create("easter_02");
    public static final ResourceKey<DamageType> EASTER_03 = create("easter_03");
    public static final ResourceKey<DamageType> EASTER_04 = create("easter_04");
    public static final ResourceKey<DamageType> EASTER_05 = create("easter_05");
    public static final ResourceKey<DamageType> EASTER_06 = create("easter_06");
    public static final ResourceKey<DamageType> EASTER_07 = create("easter_07");
    public static final ResourceKey<DamageType> EASTER_08 = create("easter_08");

    public static final List<ResourceKey<DamageType>> EASTER_DAMAGE_TYPES = List.of(
            EASTER_01,
            EASTER_02,
            EASTER_03,
            EASTER_04,
            EASTER_05,
            EASTER_06,
            EASTER_07,
            EASTER_08
    );

    private static ResourceKey<DamageType> create(String name){
        return ResourceKey.create(
                Registries.DAMAGE_TYPE,
                Identifier.fromNamespaceAndPath("wce", name)
        );
    }
}
