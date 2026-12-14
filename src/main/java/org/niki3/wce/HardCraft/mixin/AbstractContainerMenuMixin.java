package org.niki3.wce.HardCraft.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import org.niki3.wce.Config.CommonConfig;
import org.niki3.wce.HardCraft.HardCraftItemManager;
import org.niki3.wce.WindChargedEnemy;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractContainerMenu.class)
public class AbstractContainerMenuMixin {
    @Inject(
            method = "doClick",
            at = @At("HEAD"),
            cancellable = true
    )
    private void wce$checkCrafting(
            int slotIndex,
            int buttonNum,
            ContainerInput containerInput,
            Player player,
            CallbackInfo ci
    ){
        if(!(CommonConfig.EASTER.get() && CommonConfig.HARD_CRAFT.get())) return;

        AbstractContainerMenu menu = (AbstractContainerMenu) (Object) this;
        if(slotIndex < 0 || slotIndex >= menu.slots.size()) return;

        Slot slot = menu.slots.get(slotIndex);

        boolean isResultSlot =
                slot instanceof ResultSlot
                ||(menu instanceof StonecutterMenu && slotIndex == StonecutterMenu.RESULT_SLOT);

        if(!isResultSlot) return;

        boolean targetOperation =
                (containerInput == ContainerInput.PICKUP || containerInput == ContainerInput.QUICK_MOVE)
                    && (buttonNum == 0 || buttonNum == 1)
                || (containerInput == ContainerInput.SWAP && buttonNum >= 0 && buttonNum < 9 || buttonNum == 40)
                || (containerInput == ContainerInput.THROW && menu.getCarried().isEmpty() && slotIndex >= 0);

        if(!targetOperation) return;

        if(HardCraftItemManager.isBlocked(slot.getItem())){
            ci.cancel();
            //WindChargedEnemy.LOGGER.info("Craft Canceled: {}",slot.getItem());
        }
    }
}
