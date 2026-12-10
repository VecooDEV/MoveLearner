package com.vecoo.movelearner.integration.pixelmon.ui;

import com.pixelmonmod.pixelmon.api.pokemon.Pokemon;
import com.pixelmonmod.pixelmon.battles.attacks.Attack;
import com.pixelmonmod.pixelmon.battles.attacks.ImmutableAttack;
import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.integration.pixelmon.PixelmonRuntime;
import com.vecoo.movelearner.integration.pixelmon.api.currency.CurrencyProviderRegistry;
import com.vecoo.movelearner.integration.pixelmon.ui.settings.MoveFilter;
import com.vecoo.movelearner.integration.pixelmon.util.Utils;
import lombok.val;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class ButtonLore {
    @NotNull
    public static List<Component> getPokemonMovesLore(@NotNull Pokemon pokemon, @NotNull ServerPlayer player) {
        val guiConfig = PixelmonRuntime.getPixelmonRuntime().getGuiConfig();
        List<Component> lore = new ArrayList<>();

        lore.add(TextUtil.formatMessage(guiConfig.getMovesLore()));

        for (Attack move : pokemon.getMoveset()) {
            val moveLore = TextUtil.formatMessage(guiConfig.getMoveSymbol())
                    .copy()
                    .append(move.getMove().getTranslatedName());

            if (guiConfig.isLocalizedNameMoves() && !player.getLanguage().equals("en_us")) {
                moveLore.append(TextUtil.formatMessage(guiConfig.getLocalizedMoveLore()
                        .replace("%move%", move.getMove().getAttackName())));
            }

            lore.add(moveLore);
        }

        return lore;
    }

    @NotNull
    public static List<Component> getMoveLore(@NotNull Pokemon pokemon, @NotNull ImmutableAttack move) {
        val guiConfig = PixelmonRuntime.getPixelmonRuntime().getGuiConfig();
        List<Component> lore = new ArrayList<>();

        val type = move.getAttackType().value().name().copy()
                .withColor(move.getAttackType().value().color().getRGB());

        val typeLine = TextUtil.formatMessage(guiConfig.getTypeLore())
                .copy()
                .append(type)
                .append(getCategoryIcon(move));

        lore.add(typeLine);
        lore.add(TextUtil.formatMessage(guiConfig.getPowerLore()
                .replace("%amount%", Utils.formatStatMove(move.getBasePower()))));
        lore.add(TextUtil.formatMessage(guiConfig.getAccuracyLore()
                .replace("%amount%", Utils.formatStatMove(move.getAccuracy()))));
        lore.add(TextUtil.formatMessage(guiConfig.getPpLore()
                .replace("%amount%", String.valueOf(move.getPPBase()))
                .replace("%maxAmount%", String.valueOf(move.getPPMax()))));

        val price = Utils.getMovePrice(pokemon, move);

        if (price > 0) {
            val serverConfig = PixelmonRuntime.getPixelmonRuntime().getServerConfig();
            val currencyProvider = CurrencyProviderRegistry.get(serverConfig.getCurrencyType());

            if (currencyProvider == null) {
                lore.add(TextUtil.formatMessage(guiConfig.getNotValidCurrency()
                        .replace("%currency%", serverConfig.getCurrencyType())));
            } else {
                lore.add(currencyProvider.lore(price));
            }
        } else {
            lore.add(TextUtil.formatMessage(guiConfig.getPriceFreeLore()));
        }

        return lore;
    }

    @NotNull
    public static List<Component> getFilterLore(@NotNull MoveFilter filter) {
        val guiConfig = PixelmonRuntime.getPixelmonRuntime().getGuiConfig();
        val serverConfig = PixelmonRuntime.getPixelmonRuntime().getServerConfig();
        List<Component> lore = new ArrayList<>();

        lore.add(createFilterLine(guiConfig.getFilterAll(), filter == MoveFilter.ALL));
        lore.add(createFilterLine(guiConfig.getFilterLevel(), filter == MoveFilter.LEVEL));
        lore.add(createFilterLine(guiConfig.getFilterTMTR(), filter == MoveFilter.TM_TR));

        if (serverConfig.isHmMove()) {
            lore.add(createFilterLine(guiConfig.getFilterHM(), filter == MoveFilter.HM));
        }

        lore.add(createFilterLine(guiConfig.getFilterTutor(), filter == MoveFilter.TUTOR));
        lore.add(createFilterLine(guiConfig.getFilterTransfer(), filter == MoveFilter.TRANSFER));

        if (serverConfig.isEggMove()) {
            lore.add(createFilterLine(guiConfig.getFilterEgg(), filter == MoveFilter.EGG));
        }

        return lore;
    }

    @NotNull
    private static String getCategoryIcon(@NotNull ImmutableAttack move) {
        return switch (move.getAttackCategory()) {
            case PHYSICAL -> " ⚔";
            case SPECIAL -> " ⚡";
            default -> " 🧪";
        };
    }

    @NotNull
    private static Component createFilterLine(@NotNull String text, boolean isActive) {
        return TextUtil.formatMessage(PixelmonRuntime.getPixelmonRuntime().getGuiConfig().getFilterSymbol() + (isActive ? "&f" : "&7") + text);
    }
}
