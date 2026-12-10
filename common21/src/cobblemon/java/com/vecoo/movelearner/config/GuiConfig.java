package com.vecoo.movelearner.config;

import com.vecoo.extralib.shade.spongepowered.configurate.objectmapping.ConfigSerializable;
import lombok.Getter;

@Getter
@ConfigSerializable
@SuppressWarnings("FieldMayBeFinal")
public class GuiConfig extends CommonGuiConfig {
    private String emptyPokemonItem = "cobblemon:poke_ball";
    private String filterTM = "TM";
    private String filterLegacy = "Legacy";
    private String filterSpecial = "Special";
    private String cobblemonCurrency = "cobbledollars";
}
