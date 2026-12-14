package org.niki3.wce.HardCraft.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.CrafterBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.CrafterBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.niki3.wce.Config.CommonConfig;
import org.niki3.wce.HardCraft.HardCraftItemManager;
import org.niki3.wce.WindChargedEnemy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;

@Mixin(CrafterBlock.class)
public abstract class CrafterBlockMixin {
    @Inject(
            method = "dispenseFrom",
            at = @At("HEAD"),
            cancellable = true
    )

    private void wce$checkCrafting(
            BlockState state,
            ServerLevel level,
            BlockPos pos,
            CallbackInfo ci
    ){
        if(!(CommonConfig.EASTER.get() && CommonConfig.HARD_CRAFT.get())) return;
        //WindChargedEnemy.LOGGER.info("dispenseFrom発動");

        BlockEntity blockEntity = level.getBlockEntity(pos);

        if(!(blockEntity instanceof CrafterBlockEntity crafter)) return;

        CraftingInput input = crafter.asCraftInput();

        Optional<RecipeHolder<@org.jetbrains.annotations.NotNull CraftingRecipe>> recipe =
                CrafterBlock.getPotentialResults(level, input);

        if(recipe.isEmpty()) return;

        ItemStack result = recipe.get().value().assemble(input);

        if(result.isEmpty()) return;

        if(HardCraftItemManager.isBlocked(result)){
            level.levelEvent(1050, pos, 0);
            ci.cancel();

            //WindChargedEnemy.LOGGER.info("クラフト禁止を実行しました: Item = {}",result.getItem());
        }
    }
}
