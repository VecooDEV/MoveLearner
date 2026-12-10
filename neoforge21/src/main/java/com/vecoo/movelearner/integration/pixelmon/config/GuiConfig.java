package com.vecoo.movelearner.integration.pixelmon.config;

import com.vecoo.extralib.shade.spongepowered.configurate.objectmapping.ConfigSerializable;
import com.vecoo.movelearner.config.CommonGuiConfig;
import lombok.Getter;

@Getter
@ConfigSerializable
@SuppressWarnings("FieldMayBeFinal")
public class GuiConfig extends CommonGuiConfig {
    private String emptyPokemonItem = "pixelmon:poke_ball";
    private String searchItem = "minecraft:compass";
    private String searchName = "Search";
    private String searchLore = "Left click - search \\nRight click - reset";
    private String searchAcceptDialogue = "Accept";
    private String searchLoreDialogue = "Enter the first letters or the name of the move to search. Search does not support translatable names.";
    private String filterTMTR = "TM/TR";
    private String filterHM = "HM";
    private String filterTransfer = "Transfer";
    private String pixelmonCurrency = "pokedollars";
}
