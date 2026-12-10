package com.vecoo.movelearner.impl;

import com.cobblemon.mod.common.api.moves.MoveTemplate;
import com.cobblemon.mod.common.pokemon.Pokemon;
import com.vecoo.movelearner.CobblemonRuntime;
import com.vecoo.movelearner.api.currency.CurrencyProvider;
import lombok.val;
import net.impactdev.impactor.api.economy.EconomyService;
import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public class ImpactorCurrencyProvider implements CurrencyProvider {
    private static final EconomyService ECONOMY_SERVICE = EconomyService.instance();
    private static final Currency CURRENCY = ECONOMY_SERVICE.currencies().primary();

    @Override
    @NotNull
    public Component lore(int price) {
        return CurrencyMessages.lore(price, CobblemonRuntime.getCobblemonRuntime().getGuiConfig().getImpactorCurrency());
    }

    @Override
    public boolean buy(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move, int price) {
        val localeConfig = CobblemonRuntime.getCobblemonRuntime().getLocaleConfig();
        val account = getAccount(player.getUUID());

        if (account.balance().intValue() < price) {
            CurrencyMessages.insufficient(player, price, localeConfig.getImpactorCurrency());
            return false;
        }

        if (!CobblemonRuntime.getCobblemonRuntime().canBuyCurrency(player, pokemon, move, price)) {
            return false;
        }

        return account.withdraw(new BigDecimal(price)).successful();
    }

    @Override
    public void successfulBuyMessage(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move, int price) {
        CurrencyMessages.successful(player, pokemon.getDisplayName(false).getString(), move.getDisplayName().getString(),
                price, CobblemonRuntime.getCobblemonRuntime().getLocaleConfig().getImpactorCurrency());
    }

    @NotNull
    private Account getAccount(@NotNull UUID playerUUID) {
        if (!ECONOMY_SERVICE.hasAccount(playerUUID).join()) {
            return ECONOMY_SERVICE.account(playerUUID).join();
        }

        return ECONOMY_SERVICE.account(CURRENCY, playerUUID).join();
    }
}
