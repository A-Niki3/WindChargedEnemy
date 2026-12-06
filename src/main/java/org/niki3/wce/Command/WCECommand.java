package org.niki3.wce.Command;

import com.mojang.brigadier.Command;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

public class WCECommand {
    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event){
        event.getDispatcher().register(
                Commands.literal("wce")
                        .then(Commands.literal("test")
                            .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                            .executes(context -> {
                                context.getSource().sendSuccess(
                                        () -> Component.literal("WCE Test Command"),
                                        false
                                );
                                return Command.SINGLE_SUCCESS;
                            })
                        )
        );
    }
}
