package com.vecoo.movelearner.command;

import com.mojang.brigadier.CommandDispatcher;
import com.vecoo.extralib.util.PermissionUtil;
import com.vecoo.movelearner.MoveLearnerRuntime;
import com.vecoo.movelearner.util.PermissionNodes;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class LearnCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        LearnCommands.register(dispatcher, MoveLearnerRuntime.getRuntime()::openLearnPage,
                source -> PermissionUtil.hasPermission(source, PermissionNodes.LEARN_COMMAND),
                source -> PermissionUtil.hasPermission(source, PermissionNodes.LEARN_OPEN_COMMAND),
                source -> PermissionUtil.hasPermission(source, PermissionNodes.LEARN_RELOAD_COMMAND));
    }
}
