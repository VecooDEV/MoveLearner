package com.vecoo.movelearner.impl;

import com.cobblemon.mod.common.api.moves.MoveTemplate;
import com.cobblemon.mod.common.pokemon.Pokemon;
import com.vecoo.movelearner.CobblemonRuntime;
import com.vecoo.movelearner.api.currency.CurrencyProvider;
import lombok.val;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

public class ItemCurrencyProvider implements CurrencyProvider {
    @Override
    @NotNull
    public Component lore(int price) {
        return CurrencyMessages.lore(price, CobblemonRuntime.getCobblemonRuntime().getGuiConfig().getItemCurrency());
    }

    @Override
    public boolean buy(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move, int price) {
        val runtime = CobblemonRuntime.getCobblemonRuntime();

        return ItemPayment.buy(player, price,
                itemStack -> runtime.canBuyItem(player, pokemon, move, itemStack, price),
                itemStack -> runtime.removeItemStackTag(player, itemStack, price));
    }

    @Override
    public void successfulBuyMessage(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move, int price) {
        CurrencyMessages.successful(player, pokemon.getDisplayName(false).getString(), move.getDisplayName().getString(),
                price, CobblemonRuntime.getCobblemonRuntime().getLocaleConfig().getItemCurrency());
    }
}
