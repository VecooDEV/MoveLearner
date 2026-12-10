package com.vecoo.movelearner.integration.pixelmon.manager;

import com.pixelmonmod.pixelmon.api.pokemon.LearnMoveController;
import com.pixelmonmod.pixelmon.api.pokemon.Pokemon;
import com.pixelmonmod.pixelmon.api.storage.StorageProxy;
import com.pixelmonmod.pixelmon.api.util.helpers.NetworkHelper;
import com.pixelmonmod.pixelmon.battles.attacks.Attack;
import com.pixelmonmod.pixelmon.battles.attacks.ImmutableAttack;
import com.pixelmonmod.pixelmon.comm.packetHandlers.OpenReplaceMoveScreenPacket;
import com.vecoo.extralib.ui.api.GuiHelpers;
import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.integration.pixelmon.PixelmonRuntime;
import com.vecoo.movelearner.integration.pixelmon.api.currency.CurrencyProvider;
import com.vecoo.movelearner.integration.pixelmon.api.currency.CurrencyProviderRegistry;
import com.vecoo.movelearner.integration.pixelmon.ui.pages.AcceptPage;
import com.vecoo.movelearner.integration.pixelmon.ui.pages.SelectMovePage;
import com.vecoo.movelearner.integration.pixelmon.util.Utils;
import lombok.val;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;

public class MoveLearnerManagerUI {
    private static final Map<ServerPlayer, Map<ReplacementKey, Replacement>> REPLACEMENTS = new WeakHashMap<>();

    public static boolean validatePokemon(@NotNull Pokemon oldPokemon, @NotNull ServerPlayer player) {
        val localeConfig = PixelmonRuntime.getPixelmonRuntime().getLocaleConfig();
        val partyStorage = StorageProxy.getPartyNow(player);

        if (partyStorage == null || partyStorage.get(oldPokemon.getUUID()) == null) {
            player.sendSystemMessage(TextUtil.formatMessage(localeConfig.getNotPokemon()));
            GuiHelpers.close(player);
            return false;
        }

        return true;
    }

    public static void learnMove(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull AcceptPage acceptPage) {
        val serverConfig = PixelmonRuntime.getPixelmonRuntime().getServerConfig();
        val localeConfig = PixelmonRuntime.getPixelmonRuntime().getLocaleConfig();

        if (!validatePokemon(pokemon, player)) {
            return;
        }

        val moveset = pokemon.getMoveset();
        val move = acceptPage.getMove();

        if (moveset.hasAttack(move)) {
            player.sendSystemMessage(TextUtil.formatMessage(localeConfig.getAlreadyMove()
                    .replace("%pokemon%", pokemon.getTranslatedName().getString())
                    .replace("%move%", move.getAttackName())));
            new SelectMovePage(acceptPage.getSelectMovePage()).openForce();
            return;
        }

        val currencyProvider = CurrencyProviderRegistry.get(serverConfig.getCurrencyType());

        if (currencyProvider == null) {
            player.sendSystemMessage(TextUtil.formatMessage(localeConfig.getNotValidCurrency()
                    .replace("%currency%", PixelmonRuntime.getPixelmonRuntime().getServerConfig().getCurrencyType())));
            return;
        }

        val price = Utils.getMovePrice(pokemon, move);

        if (moveset.size() >= 4) {
            openReplacement(player, pokemon.getUUID(), move, currencyProvider, price);
            new SelectMovePage(acceptPage.getSelectMovePage()).safeOpen(player);
            return;
        }

        if (!currencyProvider.buy(player, pokemon, move, price)) {
            return;
        }

        moveset.add(new Attack(move));
        new SelectMovePage(acceptPage.getSelectMovePage()).openForce();
        currencyProvider.successfulBuyMessage(player, pokemon, move, price);
    }

    private static void openReplacement(@NotNull ServerPlayer player, @NotNull UUID pokemonId, @NotNull ImmutableAttack move,
                                        @NotNull CurrencyProvider currencyProvider, int price) {
        val replacements = REPLACEMENTS.computeIfAbsent(player, ignored -> new HashMap<>());
        val key = new ReplacementKey(pokemonId, move);
        val replacement = replacements.computeIfAbsent(key, ignored -> new Replacement());

        replacement.currencyProvider = currencyProvider;
        replacement.price = price;

        // Pixelmon keeps the request queued when the player cancels the replacement.
        if (LearnMoveController.getLearnMove(player).stream().anyMatch(request -> request == replacement.request)) {
            NetworkHelper.sendPacket(player, new OpenReplaceMoveScreenPacket(pokemonId, move));
            return;
        }

        replacement.request = LearnMoveController.sendLearnMove(player, pokemonId, move, buyer -> {
            val purchase = replacements.remove(key);
            return purchase != null && purchase(buyer, key, purchase.currencyProvider, purchase.price);
        });
    }

    private static boolean purchase(@NotNull ServerPlayer player, @NotNull ReplacementKey key,
                                    @NotNull CurrencyProvider currencyProvider, int price) {
        val party = StorageProxy.getPartyNow(player);
        val pokemon = party == null ? null : party.get(key.pokemonId());

        if (pokemon == null) {
            player.sendSystemMessage(TextUtil.formatMessage(PixelmonRuntime.getPixelmonRuntime().getLocaleConfig().getNotPokemon()));
            GuiHelpers.close(player);
            return false;
        }

        if (pokemon.getMoveset().hasAttack(key.move()) || !currencyProvider.buy(player, pokemon, key.move(), price)) {
            return false;
        }

        currencyProvider.successfulBuyMessage(player, pokemon, key.move(), price);
        return true;
    }

    private record ReplacementKey(@NotNull UUID pokemonId, @NotNull ImmutableAttack move) {
    }

    private static class Replacement {
        @Nullable
        private LearnMoveController.LearnMove request;
        private CurrencyProvider currencyProvider;
        private int price;
    }
}
