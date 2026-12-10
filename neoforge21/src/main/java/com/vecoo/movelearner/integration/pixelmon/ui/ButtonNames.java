package com.vecoo.movelearner.integration.pixelmon.ui;

import com.pixelmonmod.pixelmon.battles.attacks.ImmutableAttack;
import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.integration.pixelmon.PixelmonRuntime;
import lombok.val;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

public class ButtonNames {
    @NotNull
    public static Component getMoveName(@NotNull ImmutableAttack move, @NotNull ServerPlayer player) {
        val guiConfig = PixelmonRuntime.getPixelmonRuntime().getGuiConfig();
        val moveName = move.getTranslatedName();

        if (guiConfig.isLocalizedNameMoves() && !player.getLanguage().equals("en_us")) {
            moveName.append(TextUtil.formatMessage(guiConfig.getLocalizedMoveName()
                    .replace("%move%", move.getAttackName())));
        }

        return moveName;
    }
}
