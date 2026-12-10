package com.vecoo.movelearner.ui.pages;

import com.cobblemon.mod.common.api.moves.MoveTemplate;
import com.vecoo.extralib.ui.api.gui.SimpleGui;
import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.CobblemonRuntime;
import com.vecoo.movelearner.manager.MoveLearnerManagerUI;
import com.vecoo.movelearner.ui.Buttons;
import lombok.Getter;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.MenuType;
import org.jetbrains.annotations.NotNull;

import java.util.stream.IntStream;

@Getter
public class AcceptPage extends SimpleGui {
    @NotNull
    private final MoveTemplate move;
    @NotNull
    private final SelectMovePage selectMovePage;

    public AcceptPage(@NotNull ServerPlayer player, @NotNull MoveTemplate move, @NotNull SelectMovePage selectMovePage) {
        super(MenuType.GENERIC_9x3, player, false);
        this.move = move;
        this.selectMovePage = selectMovePage;

        setTitle(TextUtil.formatMessage(CobblemonRuntime.getCobblemonRuntime().getGuiConfig().getAcceptTitle()));
        setLockPlayerInventory(true);

        fillAllSlotsWithFiller();
        addCancelButton();
        addMoveButton();
        addComingButton();
        addPokemonButton();
        addAcceptButton();
    }

    @Override
    public void openForce() {
        if (MoveLearnerManagerUI.validatePokemon(this.selectMovePage.getPokemon(), player)) {
            super.openForce();
        }
    }

    private void fillAllSlotsWithFiller() {
        if (CobblemonRuntime.getCobblemonRuntime().getGuiConfig().isFillerSureUI()) {
            IntStream.rangeClosed(0, 26)
                    .forEach(i -> setSlot(i, Buttons.getFillerButton()));
        }
    }

    private void addCancelButton() {
        setSlot(10, Buttons.getCancelButton()
                .setCallback(() -> new SelectMovePage(this.selectMovePage).openForce()));
    }

    private void addMoveButton() {
        setSlot(12, Buttons.getMoveButton(this.selectMovePage.getPokemon(), this.move, player));
    }

    private void addComingButton() {
        setSlot(13, Buttons.getComingButton());
    }

    private void addPokemonButton() {
        setSlot(14, Buttons.getPokemonButton(this.selectMovePage.getPokemon(), player));
    }

    private void addAcceptButton() {
        setSlot(16, Buttons.getAcceptButton()
                .setCallback(() -> MoveLearnerManagerUI.learnMove(player, this.selectMovePage.getPokemon(), this)));
    }
}
