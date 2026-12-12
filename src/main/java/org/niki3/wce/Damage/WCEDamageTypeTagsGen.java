package org.niki3.wce.Damage;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageType;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.NotNull;
import org.niki3.wce.WindChargedEnemy;

import java.util.concurrent.CompletableFuture;

public class WCEDamageTypeTagsGen extends DamageTypeTagsProvider {
    public WCEDamageTypeTagsGen(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> provider
    ){
        super(output, provider, WindChargedEnemy.MODID);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider){
        for (ResourceKey<DamageType> key : WCEDamageTypes.EASTER_DAMAGE_TYPES){
            this.tag(DamageTypeTags.BYPASSES_ARMOR).add(key);
            this.tag(DamageTypeTags.BYPASSES_INVULNERABILITY).add(key);
            this.tag(DamageTypeTags.BYPASSES_RESISTANCE).add(key);
        }
    }

    public static void gatherData(GatherDataEvent.Client event) {
        event.createProvider(
                output -> new WCEDamageTypeTagsGen(
                        output,
                        event.getLookupProvider()
                )
        );
    }
}
