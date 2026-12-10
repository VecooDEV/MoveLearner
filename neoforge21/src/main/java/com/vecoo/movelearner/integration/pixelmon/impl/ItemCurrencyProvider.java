package com.vecoo.movelearner.integration.pixelmon.impl;

import com.pixelmonmod.pixelmon.api.pokemon.Pokemon;
import com.pixelmonmod.pixelmon.battles.attacks.ImmutableAttack;
import com.vecoo.extralib.util.PlayerUtil;
import com.vecoo.movelearner.integration.pixelmon.PixelmonRuntime;
import com.vecoo.movelearner.integration.pixelmon.api.currency.CurrencyProvider;
import com.vecoo.movelearner.integration.pixelmon.api.events.LearnEvent;
import com.vecoo.movelearner.impl.CurrencyMessages;
import com.vecoo.movelearner.impl.ItemPayment;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.common.NeoForge;
import org.jetbrains.annotations.NotNull;

public class ItemCurrencyProvider implements CurrencyProvider {
    @Override
    @NotNull
    public Component lore(int price) {
        return CurrencyMessages.lore(price, PixelmonRuntime.getPixelmonRuntime().getGuiConfig().getItemCurrency());
    }

    @Override
    public boolean buy(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull ImmutableAttack move, int price) {
        return ItemPayment.buy(player, price,
                itemStack -> !NeoForge.EVENT_BUS.post(new LearnEvent.BuyItem(player, pokemon, move, itemStack, price)).isCanceled(),
                itemStack -> PlayerUtil.removeItemStackTag(player, itemStack, DataComponents.CUSTOM_MODEL_DATA, price));
    }

    @Override
    public void successfulBuyMessage(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull ImmutableAttack move, int price) {
        CurrencyMessages.successful(player, pokemon.getTranslatedName().getString(), move.getAttackName(),
                price, PixelmonRuntime.getPixelmonRuntime().getLocaleConfig().getItemCurrency());
    }
}
