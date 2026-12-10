package com.vecoo.movelearner.integration.pixelmon.ui.pages;

import com.pixelmonmod.pixelmon.api.pokemon.Pokemon;
import com.pixelmonmod.pixelmon.api.storage.StorageProxy;
import com.vecoo.extralib.ui.api.elements.GuiElementBuilder;
import com.vecoo.extralib.ui.api.gui.SimpleGui;
import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.integration.pixelmon.PixelmonRuntime;
import com.vecoo.movelearner.integration.pixelmon.ui.Buttons;
import com.vecoo.movelearner.integration.pixelmon.ui.settings.MoveFilter;
import lombok.val;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.MenuType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.stream.IntStream;

public class SelectPokemonPage extends SimpleGui {
    public SelectPokemonPage(@NotNull ServerPlayer player) {
        super(MenuType.GENERIC_9x3, player, false);

        setTitle(TextUtil.formatMessage(PixelmonRuntime.getPixelmonRuntime().getGuiConfig().getSelectPokemonTitle()));
        setLockPlayerInventory(true);

        fillAllSlotsWithFiller();
        fillPokemonSlots();
        addInformationButton();
    }

    private void fillPokemonSlots() {
        val partyStorage = StorageProxy.getPartyNow(player);

        if (partyStorage == null) {
            return;
        }

        int startSlot = 10;

        for (Pokemon pokemon : partyStorage.getAll()) {
            if (startSlot == 13) {
                startSlot++;
            }

            setSlot(startSlot++, getPokemonSlotButton(pokemon));
        }
    }

    private void fillAllSlotsWithFiller() {
        if (PixelmonRuntime.getPixelmonRuntime().getGuiConfig().isFillerChoicePokemonUI()) {
            IntStream.rangeClosed(0, 26)
                    .forEach(slot -> setSlot(slot, Buttons.getFillerButton()));
        }
    }

    private void addInformationButton() {
        if (PixelmonRuntime.getPixelmonRuntime().getGuiConfig().isInformationUI()) {
            setSlot(13, Buttons.getInformationButton());
        }
    }

    @NotNull
    private GuiElementBuilder getPokemonSlotButton(@Nullable Pokemon pokemon) {
        if (pokemon == null || pokemon.isEgg()) {
            return Buttons.getEmptyPokemonButton();
        }

        return Buttons.getPokemonButton(pokemon, player)
                .setCallback(() -> new SelectMovePage(player, pokemon, MoveFilter.ALL, "", 1).openForce());
    }
}
