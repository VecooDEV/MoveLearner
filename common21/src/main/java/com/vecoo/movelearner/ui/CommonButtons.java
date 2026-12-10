package com.vecoo.movelearner.ui;

import com.google.common.collect.Lists;
import com.vecoo.extralib.ui.api.elements.GuiElementBuilder;
import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.MoveLearnerRuntime;
import lombok.val;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

public abstract class CommonButtons {
    @NotNull
    public static GuiElementBuilder getFillerButton() {
        return new GuiElementBuilder(MoveLearnerRuntime.getRuntime().getGuiConfig().getFillerItem())
                .setName(Component.empty())
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getInformationButton() {
        val guiConfig = MoveLearnerRuntime.getRuntime().getGuiConfig();

        return new GuiElementBuilder(guiConfig.getInformationItem())
                .setFormattedName(guiConfig.getInformationName())
                .setLore(Lists.newArrayList(TextUtil.formatMessage(guiConfig.getInformationLore())))
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getEmptyPokemonButton() {
        val guiConfig = MoveLearnerRuntime.getRuntime().getGuiConfig();

        return new GuiElementBuilder(guiConfig.getEmptyPokemonItem())
                .setFormattedName(guiConfig.getEmptyPokemonName())
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getPreviousPageButton() {
        val guiConfig = MoveLearnerRuntime.getRuntime().getGuiConfig();

        return new GuiElementBuilder(guiConfig.getPreviousPageItem())
                .setFormattedName(guiConfig.getPreviousPageName())
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getNextPageButton() {
        val guiConfig = MoveLearnerRuntime.getRuntime().getGuiConfig();

        return new GuiElementBuilder(guiConfig.getNextPageItem())
                .setFormattedName(guiConfig.getNextPageName())
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getBackButton() {
        val guiConfig = MoveLearnerRuntime.getRuntime().getGuiConfig();

        return new GuiElementBuilder(guiConfig.getBackItem())
                .setFormattedName(guiConfig.getBackName())
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getCancelButton() {
        val guiConfig = MoveLearnerRuntime.getRuntime().getGuiConfig();

        return new GuiElementBuilder(guiConfig.getCancelItem())
                .setFormattedName(guiConfig.getCancelName())
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getComingButton() {
        return new GuiElementBuilder(MoveLearnerRuntime.getRuntime().getGuiConfig().getComingItem())
                .setName(Component.empty())
                .removeRarity();
    }

    @NotNull
    public static GuiElementBuilder getAcceptButton() {
        val guiConfig = MoveLearnerRuntime.getRuntime().getGuiConfig();

        return new GuiElementBuilder(guiConfig.getAcceptItem())
                .setFormattedName(guiConfig.getAcceptName())
                .removeRarity();
    }
}
