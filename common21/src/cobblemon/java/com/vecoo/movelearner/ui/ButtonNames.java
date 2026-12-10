package com.vecoo.movelearner.ui;

import com.cobblemon.mod.common.api.moves.MoveTemplate;
import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.CobblemonRuntime;
import lombok.val;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

public class ButtonNames {
    @NotNull
    public static Component getMoveName(@NotNull MoveTemplate move, @NotNull ServerPlayer player) {
        val guiConfig = CobblemonRuntime.getCobblemonRuntime().getGuiConfig();
        val moveName = move.getDisplayName();

        if (guiConfig.isLocalizedNameMoves() && !CobblemonRuntime.getCobblemonRuntime().getPlayerLanguage(player).equals("en_us")) {
            moveName.append(TextUtil.formatMessage(guiConfig.getLocalizedMoveName()
                    .replace("%move%", move.getName())));
        }

        return moveName;
    }
}
