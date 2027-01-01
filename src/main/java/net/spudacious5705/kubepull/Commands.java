package net.spudacious5705.kubepull;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;

import net.minecraft.network.chat.Component;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;


@EventBusSubscriber(modid = KubePull.MODID)
public class Commands {


    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {

        event.getDispatcher().register(
                net.minecraft.commands.Commands.literal("spawn")
                        .executes(ToHub)
        );

        event.getDispatcher().register(
        net.minecraft.commands.Commands.literal("git")
                .requires(source -> source.hasPermission(4)) // Require OP level 4

                .then(net.minecraft.commands.Commands.literal("pull")
                        .then(net.minecraft.commands.Commands.literal("kubejs")
                                .executes(GitCommands::pullKubeJs))
                        /*.then(Commands.literal("config")
                                .executes(GitCommands::pullConfig))*/
                )

                .then(net.minecraft.commands.Commands.literal("hardReset")
                        .then(net.minecraft.commands.Commands.literal("kubejs")
                                .executes(GitCommands::resetKubeJs))
                        /*.then(Commands.literal("config")
                                .executes(GitCommands::resetConfig))*/
                )
        );

    }

    private static final Command<CommandSourceStack> ToHub = new Command<>() {
        @Override
        public int run(CommandContext<CommandSourceStack> context) {
            CommandSourceStack source = context.getSource();

            if (!(context.getSource().getEntity() instanceof ServerPlayer player)) {
                source.sendFailure(Component.literal("This command can only be used by a player."));
                return 0;
            }

            ServerLevel targetLevel = player.server.getLevel(Level.OVERWORLD);

            if (targetLevel == null) {
                source.sendFailure(Component.literal("Error"));
                return 0;
            }

            player.teleportTo(
                    targetLevel,
                    0, 185, -10,
                    player.getYRot(),
                    player.getXRot()
            );

            source.sendSuccess(() -> Component.literal("Welcome back!"), true);
            return 1;
        }
    };

}
