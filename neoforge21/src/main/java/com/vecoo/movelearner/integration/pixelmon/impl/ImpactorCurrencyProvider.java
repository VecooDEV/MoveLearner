package com.vecoo.movelearner.integration.pixelmon.impl;

import com.pixelmonmod.pixelmon.api.pokemon.Pokemon;
import com.pixelmonmod.pixelmon.battles.attacks.ImmutableAttack;
import com.vecoo.movelearner.integration.pixelmon.PixelmonRuntime;
import com.vecoo.movelearner.integration.pixelmon.api.currency.CurrencyProvider;
import com.vecoo.movelearner.integration.pixelmon.api.events.LearnEvent;
import com.vecoo.movelearner.impl.CurrencyMessages;
import lombok.val;
import net.impactdev.impactor.api.economy.EconomyService;
import net.impactdev.impactor.api.economy.accounts.Account;
import net.impactdev.impactor.api.economy.currency.Currency;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.common.NeoForge;
import org.jetbrains.annotations.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public class ImpactorCurrencyProvider implements CurrencyProvider {
    private static final EconomyService ECONOMY_SERVICE = EconomyService.instance();
    private static final Currency CURRENCY = ECONOMY_SERVICE.currencies().primary();

    @Override
    @NotNull
    public Component lore(int price) {
        return CurrencyMessages.lore(price, PixelmonRuntime.getPixelmonRuntime().getGuiConfig().getImpactorCurrency());
    }

    @Override
    public boolean buy(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull ImmutableAttack move, int price) {
        val localeConfig = PixelmonRuntime.getPixelmonRuntime().getLocaleConfig();
        val account = getAccount(player.getUUID());

        if (account.balance().intValue() < price) {
            CurrencyMessages.insufficient(player, price, localeConfig.getImpactorCurrency());
            return false;
        }

        if (NeoForge.EVENT_BUS.post(new LearnEvent.BuyCurrency(player, pokemon, move, price)).isCanceled()) {
            return false;
        }

        return account.withdraw(new BigDecimal(price)).successful();
    }

    @Override
    public void successfulBuyMessage(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull ImmutableAttack move, int price) {
        CurrencyMessages.successful(player, pokemon.getTranslatedName().getString(), move.getAttackName(),
                price, PixelmonRuntime.getPixelmonRuntime().getLocaleConfig().getImpactorCurrency());
    }

    @NotNull
    private Account getAccount(@NotNull UUID playerUUID) {
        if (!ECONOMY_SERVICE.hasAccount(playerUUID).join()) {
            return ECONOMY_SERVICE.account(playerUUID).join();
        }

        return ECONOMY_SERVICE.account(CURRENCY, playerUUID).join();
    }
}
