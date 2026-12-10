package com.vecoo.movelearner.integration.pixelmon.ui;

import com.pixelmonmod.pixelmon.api.dialogue.DialogueButton;
import com.pixelmonmod.pixelmon.api.pokemon.Pokemon;
import com.pixelmonmod.pixelmon.api.util.helpers.SpriteItemHelper;
import com.pixelmonmod.pixelmon.battles.attacks.ImmutableAttack;
import com.vecoo.extralib.ui.api.elements.GuiElementBuilder;
import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.integration.pixelmon.PixelmonRuntime;
import com.vecoo.movelearner.integration.pixelmon.ui.settings.MoveFilter;
import com.vecoo.movelearner.integration.pixelmon.util.Utils;
import com.vecoo.movelearner.ui.CommonButtons;
import lombok.val;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;

public class Buttons extends CommonButtons {
    @NotNull
    public static GuiElementBuilder getPokemonButton(@NotNull Pokemon pokemon, @NotNull ServerPlayer player) {
        return new GuiElementBuilder(SpriteItemHelper.getPhoto(pokemon))
                .setName(pokemon.getTranslatedName())
                .setLore(ButtonLore.getPokemonMovesLore(pokemon, player))
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getMoveButton(@NotNull Pokemon pokemon, @NotNull ImmutableAttack move, @NotNull ServerPlayer player) {
        return new GuiElementBuilder(Utils.getItemTM(move))
                .setName(ButtonNames.getMoveName(move, player))
                .setLore(ButtonLore.getMoveLore(pokemon, move))
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getSearchButton() {
        val guiConfig = PixelmonRuntime.getPixelmonRuntime().getGuiConfig();
        List<Component> lore = Arrays.stream(guiConfig.getSearchLore().split("\\\\n"))
                .map(TextUtil::formatMessage)
                .toList();

        return new GuiElementBuilder(guiConfig.getSearchItem())
                .setFormattedName(guiConfig.getSearchName())
                .setLore(lore)
                .removeRarity();
    }

    @NotNull
    public static DialogueButton.Builder getDialogueAcceptButton() {
        return DialogueButton.builder()
                .text(TextUtil.formatMessage(PixelmonRuntime.getPixelmonRuntime().getGuiConfig().getSearchAcceptDialogue()));
    }

    @NotNull
    public static GuiElementBuilder getFilterButton(@NotNull MoveFilter filter) {
        val guiConfig = PixelmonRuntime.getPixelmonRuntime().getGuiConfig();

        return new GuiElementBuilder(guiConfig.getFilterItem())
                .setFormattedName(guiConfig.getFilterName())
                .setLore(ButtonLore.getFilterLore(filter))
                .removeRarity();
    }
}
