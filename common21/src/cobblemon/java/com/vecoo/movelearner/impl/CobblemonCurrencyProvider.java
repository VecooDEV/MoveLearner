package com.vecoo.movelearner.impl;

import com.cobblemon.mod.common.api.moves.MoveTemplate;
import com.cobblemon.mod.common.pokemon.Pokemon;
import com.vecoo.movelearner.CobblemonRuntime;
import com.vecoo.movelearner.api.currency.CurrencyProvider;
import fr.harmex.cobbledollars.common.utils.extensions.PlayerExtensionKt;
import lombok.val;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;

public class CobblemonCurrencyProvider implements CurrencyProvider {
    @Override
    @NotNull
    public Component lore(int price) {
        return CurrencyMessages.lore(price, CobblemonRuntime.getCobblemonRuntime().getGuiConfig().getCobblemonCurrency());
    }

    @Override
    public boolean buy(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move, int price) {
        val localeConfig = CobblemonRuntime.getCobblemonRuntime().getLocaleConfig();
        val balance = PlayerExtensionKt.getCobbleDollars(player);

        if (balance.intValue() < price) {
            CurrencyMessages.insufficient(player, price, localeConfig.getCobblemonCurrency());
            return false;
        }

        if (!CobblemonRuntime.getCobblemonRuntime().canBuyCurrency(player, pokemon, move, price)) {
            return false;
        }

        PlayerExtensionKt.setCobbleDollars(player, balance.subtract(new BigDecimal(price).toBigInteger()));
        return true;
    }

    @Override
    public void successfulBuyMessage(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move, int price) {
        CurrencyMessages.successful(player, pokemon.getDisplayName(false).getString(), move.getDisplayName().getString(),
                price, CobblemonRuntime.getCobblemonRuntime().getLocaleConfig().getCobblemonCurrency());
    }
}
