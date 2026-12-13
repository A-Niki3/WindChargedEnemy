package org.niki3.wce.Command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.niki3.wce.Config.CommonConfig;

public class WCECommand {
    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event){
        event.getDispatcher().register(
                Commands.literal("wce")
                        .then(Commands.literal("config")
                                .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                                .then(Commands.literal("enabled")
                                        .then(Commands.argument("enable", BoolArgumentType.bool())
                                                .executes(ctx -> {
                                                    boolean enable = BoolArgumentType.getBool(ctx, "enable");

                                                    CommonConfig.ENABLED.set(enable);
                                                    CommonConfig.SPEC.save();

                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("enabled: " + enable),
                                                            false
                                                    );

                                                    return Command.SINGLE_SUCCESS;
                                                })
                                        )
                                )
                                .then(Commands.literal("defaultChance")
                                        .then(Commands.argument("defaultChance", IntegerArgumentType.integer(0,100))
                                                .executes(ctx -> {
                                                    int defaultChance = IntegerArgumentType.getInteger(ctx,"defaultChance");

                                                    CommonConfig.DEFAULT_CHANCE.set(defaultChance);
                                                    CommonConfig.SPEC.save();

                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("defaultChance: " + defaultChance),
                                                            false
                                                    );

                                                    return Command.SINGLE_SUCCESS;
                                                })
                                        )
                                )
                                .then(Commands.literal("pvp")
                                        .then(Commands.argument("pvp", BoolArgumentType.bool())
                                                .executes(ctx -> {
                                                    boolean pvp = BoolArgumentType.getBool(ctx, "pvp");

                                                    CommonConfig.PVP.set(pvp);
                                                    CommonConfig.SPEC.save();

                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("pvp: " + pvp),
                                                            false
                                                    );

                                                    return Command.SINGLE_SUCCESS;
                                                })
                                        )
                                )
                                .then(Commands.literal("pvpChance")
                                        .then(Commands.argument("pvpChance", IntegerArgumentType.integer(0,100))
                                                .executes(ctx -> {
                                                    int pvpChance = IntegerArgumentType.getInteger(ctx,"pvp");

                                                    CommonConfig.PVP_CHANCE.set(pvpChance);
                                                    CommonConfig.SPEC.save();

                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("pvpChance: " + pvpChance),
                                                            false
                                                    );

                                                    return Command.SINGLE_SUCCESS;
                                                })
                                        )
                                )
                                .then(Commands.literal("easter")
                                        .then(Commands.argument("easter", BoolArgumentType.bool())
                                                .executes(ctx -> {
                                                    boolean easter = BoolArgumentType.getBool(ctx, "easter");

                                                    CommonConfig.EASTER.set(easter);
                                                    CommonConfig.SPEC.save();

                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("easter: " + easter),
                                                            false
                                                    );

                                                    return Command.SINGLE_SUCCESS;
                                                })
                                        )
                                )
                                .then(Commands.literal("easterChance")
                                        .then(Commands.argument("easterChance", IntegerArgumentType.integer(0,100))
                                                .executes(ctx -> {
                                                    int easterChance = IntegerArgumentType.getInteger(ctx,"easterChance");

                                                    CommonConfig.EASTER_CHANCE.set(easterChance);
                                                    CommonConfig.SPEC.save();

                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("easterChance: " + easterChance),
                                                            false
                                                    );

                                                    return Command.SINGLE_SUCCESS;
                                                })
                                        )
                                )
                                .then(Commands.literal("launchRag")
                                        .then(Commands.argument("launchRag", IntegerArgumentType.integer(0,20))
                                                .executes(ctx -> {
                                                    int launchRag = IntegerArgumentType.getInteger(ctx,"launchRag");

                                                    CommonConfig.LAUNCH_RAG.set(launchRag);
                                                    CommonConfig.SPEC.save();

                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("launchRag: " + launchRag),
                                                            false
                                                    );

                                                    return Command.SINGLE_SUCCESS;
                                                })
                                        )
                                )
                                .then(Commands.literal("hardCraft")
                                        .then(Commands.argument("hardCraft", BoolArgumentType.bool())
                                                .executes(ctx -> {
                                                    boolean hardCraft = BoolArgumentType.getBool(ctx,"hardCraft");

                                                    CommonConfig.HARD_CRAFT.set(hardCraft);
                                                    CommonConfig.SPEC.save();

                                                    ctx.getSource().sendSuccess(
                                                            () -> Component.literal("hardCraft: " + hardCraft),
                                                            false
                                                    );

                                                    return Command.SINGLE_SUCCESS;
                                                })
                                        )
                                )
                        )
        );
    }
}
