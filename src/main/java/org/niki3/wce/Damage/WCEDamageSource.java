package org.niki3.wce.Damage;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;

import java.util.List;

public class WCEDamageSource {
    public static DamageSource create(ServerLevel level){
        Registry<DamageType> registry = level.registryAccess().lookupOrThrow(Registries.DAMAGE_TYPE);
        List<ResourceKey<DamageType>> typeList = WCEDamageTypes.EASTER_DAMAGE_TYPES;
        ResourceKey<DamageType> key = typeList.get(level.getRandom().nextInt(typeList.size()));

        return new DamageSource(registry.getOrThrow(key));
    }
}
