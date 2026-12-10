package com.vecoo.movelearner.impl;

import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.MoveLearnerRuntime;
import lombok.val;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

public class CurrencyMessages {
    @NotNull
    public static Component lore(int price, @NotNull String currency) {
        return TextUtil.formatMessage(MoveLearnerRuntime.getRuntime().getGuiConfig().getPriceLore()
                .replace("%amount%", String.valueOf(price))
                .replace("%currency%", currency));
    }

    public static void insufficient(@NotNull ServerPlayer player, int price, @NotNull String currency) {
        player.sendSystemMessage(TextUtil.formatMessage(MoveLearnerRuntime.getRuntime().getLocaleConfig().getNotCurrency()
                .replace("%amount%", String.valueOf(price))
                .replace("%currency%", currency)));
    }

    public static void successful(@NotNull ServerPlayer player, @NotNull String pokemon, @NotNull String move,
                                  int price, @NotNull String currency) {
        val config = MoveLearnerRuntime.getRuntime().getLocaleConfig();
        val message = price > 0 ? config.getBuyMove() : config.getBuyMoveFree();
        val translated = message.replace("%move%", move).replace("%pokemon%", pokemon);

        player.sendSystemMessage(TextUtil.formatMessage(price > 0
                ? translated.replace("%amount%", String.valueOf(price)).replace("%currency%", currency)
                : translated));
    }
}
