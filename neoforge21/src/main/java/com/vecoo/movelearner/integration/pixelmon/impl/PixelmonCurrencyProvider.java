package com.vecoo.movelearner.integration.pixelmon.impl;

import com.pixelmonmod.pixelmon.api.economy.BankAccountProxy;
import com.pixelmonmod.pixelmon.api.pokemon.Pokemon;
import com.pixelmonmod.pixelmon.battles.attacks.ImmutableAttack;
import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.integration.pixelmon.PixelmonRuntime;
import com.vecoo.movelearner.integration.pixelmon.api.currency.CurrencyProvider;
import com.vecoo.movelearner.integration.pixelmon.api.events.LearnEvent;
import com.vecoo.movelearner.impl.CurrencyMessages;
import lombok.val;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.common.NeoForge;
import org.jetbrains.annotations.NotNull;

public class PixelmonCurrencyProvider implements CurrencyProvider {
    @Override
    @NotNull
    public Component lore(int price) {
        return CurrencyMessages.lore(price, PixelmonRuntime.getPixelmonRuntime().getGuiConfig().getPixelmonCurrency());
    }

    @Override
    public boolean buy(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull ImmutableAttack move, int price) {
        val localeConfig = PixelmonRuntime.getPixelmonRuntime().getLocaleConfig();
        val bankAccount = BankAccountProxy.getBankAccountNow(player.getUUID());

        if (bankAccount == null) {
            player.sendSystemMessage(TextUtil.formatMessage(localeConfig.getError()));
            return false;
        }

        if (bankAccount.getBalance().intValue() < price) {
            CurrencyMessages.insufficient(player, price, localeConfig.getPixelmonCurrency());
            return false;
        }

        if (NeoForge.EVENT_BUS.post(new LearnEvent.BuyCurrency(player, pokemon, move, price)).isCanceled()) {
            return false;
        }

        return bankAccount.take(price);
    }

    @Override
    public void successfulBuyMessage(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull ImmutableAttack move, int price) {
        CurrencyMessages.successful(player, pokemon.getTranslatedName().getString(), move.getAttackName(),
                price, PixelmonRuntime.getPixelmonRuntime().getLocaleConfig().getPixelmonCurrency());
    }
}
