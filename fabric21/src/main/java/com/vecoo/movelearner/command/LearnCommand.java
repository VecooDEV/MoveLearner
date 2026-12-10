package com.vecoo.movelearner.command;

import com.mojang.brigadier.CommandDispatcher;
import com.vecoo.extralib.util.PermissionUtil;
import com.vecoo.movelearner.MoveLearner;
import com.vecoo.movelearner.util.PermissionNodes;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class LearnCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext context, Commands.CommandSelection commandSelection) {
        LearnCommands.register(dispatcher, MoveLearner.getInstance()::openLearnPage, source -> true,
                source -> PermissionUtil.hasPermission(source, PermissionNodes.LEARN_OPEN_COMMAND),
                source -> PermissionUtil.hasPermission(source, PermissionNodes.LEARN_RELOAD_COMMAND));
    }
}
