package com.vecoo.movelearner.command;

import com.mojang.brigadier.CommandDispatcher;
import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.MoveLearnerRuntime;
import lombok.val;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

import java.util.function.BiConsumer;
import java.util.function.Predicate;

public class LearnCommands {
    public static void register(@NotNull CommandDispatcher<CommandSourceStack> dispatcher, @NotNull BiConsumer<ServerPlayer, Boolean> openPage,
                                @NotNull Predicate<CommandSourceStack> canLearn, @NotNull Predicate<CommandSourceStack> canOpen,
                                @NotNull Predicate<CommandSourceStack> canReload) {
        dispatcher.register(Commands.literal("learn")
                .requires(canLearn)
                .executes(e -> executeLearn(e.getSource().getPlayerOrException(), openPage))

                .then(Commands.literal("open")
                        .requires(canOpen)
                        .then(Commands.argument("player", EntityArgument.player())
                                .executes(e -> executeLearnPlayer(e.getSource(), EntityArgument.getPlayer(e, "player"), openPage))))

                .then(Commands.literal("reload")
                        .requires(canReload)
                        .executes(e -> executeReload(e.getSource()))));
    }

    private static int executeLearn(@NotNull ServerPlayer player, @NotNull BiConsumer<ServerPlayer, Boolean> openPage) {
        openPage.accept(player, false);
        return 1;
    }

    private static int executeLearnPlayer(@NotNull CommandSourceStack source, @NotNull ServerPlayer player,
                                          @NotNull BiConsumer<ServerPlayer, Boolean> openPage) {
        openPage.accept(player, true);

        source.sendSystemMessage(TextUtil.formatMessage(MoveLearnerRuntime.getRuntime().getLocaleConfig().getOpenLearn()
                .replace("%player%", player.getName().getString())));
        return 1;
    }

    private static int executeReload(@NotNull CommandSourceStack source) {
        val localeConfig = MoveLearnerRuntime.getRuntime().getLocaleConfig();

        try {
            MoveLearnerRuntime.getRuntime().loadConfig();
        } catch (Exception e) {
            source.sendSystemMessage(TextUtil.formatMessage(localeConfig.getErrorReload()));
            MoveLearnerRuntime.getLogger().error(e.getMessage());
            return 0;
        }

        source.sendSystemMessage(TextUtil.formatMessage(localeConfig.getReload()));
        return 1;
    }
}
