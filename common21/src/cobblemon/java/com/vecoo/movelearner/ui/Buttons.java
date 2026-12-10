package com.vecoo.movelearner.ui;

import com.cobblemon.mod.common.api.moves.MoveTemplate;
import com.cobblemon.mod.common.item.PokemonItem;
import com.cobblemon.mod.common.pokemon.Pokemon;
import com.vecoo.extralib.ui.api.elements.GuiElementBuilder;
import com.vecoo.movelearner.CobblemonRuntime;
import com.vecoo.movelearner.ui.settings.MoveFilter;
import com.vecoo.movelearner.util.Utils;
import lombok.val;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

public class Buttons extends CommonButtons {
    @NotNull
    public static GuiElementBuilder getPokemonButton(@NotNull Pokemon pokemon, @NotNull ServerPlayer player) {
        return new GuiElementBuilder(PokemonItem.from(pokemon))
                .setName(pokemon.getDisplayName(false))
                .setLore(ButtonLore.getPokemonMovesLore(pokemon, player))
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getMoveButton(@NotNull Pokemon pokemon, @NotNull MoveTemplate move, @NotNull ServerPlayer player) {
        return new GuiElementBuilder(Utils.getItemTM(move))
                .setName(ButtonNames.getMoveName(move, player))
                .setLore(ButtonLore.getMoveLore(pokemon, move))
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getFilterButton(@NotNull MoveFilter filter) {
        val guiConfig = CobblemonRuntime.getCobblemonRuntime().getGuiConfig();

        return new GuiElementBuilder(guiConfig.getFilterItem())
                .setFormattedName(guiConfig.getFilterName())
                .setLore(ButtonLore.getFilterLore(filter))
                .removeRarity();
    }
}
