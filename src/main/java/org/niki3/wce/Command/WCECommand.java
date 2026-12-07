package org.niki3.wce.Command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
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
                        .then(Commands.literal("testBoolean")
                                .then(Commands.argument("value", BoolArgumentType.bool())
                                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                                        .executes(context -> {
                                            boolean value = BoolArgumentType.getBool(context, "value");

                                            context.getSource().sendSuccess(
                                                    () -> Component.literal("Boolean: " + value),
                                                    false
                                            );

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        )
                        .then(Commands.literal("testInt")
                                .then(Commands.argument("value", IntegerArgumentType.integer(0,100))
                                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                                        .executes(context -> {
                                            int value = IntegerArgumentType.getInteger(context, "value");

                                            context.getSource().sendSuccess(
                                                    () -> Component.literal("Integer: " + value),
                                                    false
                                            );

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        )
        );
    }
}
