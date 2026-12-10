package com.vecoo.movelearner.integration.pixelmon.config;

import com.vecoo.extralib.shade.spongepowered.configurate.objectmapping.ConfigSerializable;
import com.vecoo.extralib.shade.spongepowered.configurate.objectmapping.meta.Comment;
import com.vecoo.movelearner.config.CommonServerConfig;
import lombok.Getter;

@Getter
@ConfigSerializable
@SuppressWarnings("FieldCanBeLocal")
public class ServerConfig extends CommonServerConfig {
    @Comment("Currency type: item, pixelmon, impactor.")
    private String currencyType = "item";
    @Comment("The item that will be used as payment.")
    private String itemPriceMove = "pixelmon:rare_candy";
    @Comment("Will it be possible to set up this type of attack?")
    private boolean hmMove = true;
    @Comment("Number of currency per attack type.")
    private int tmTrMovePrice = 16;
    @Comment("Number of currency per attack type.")
    private int hmMovePrice = 32;
    @Comment("Number of currency per attack type.")
    private int transferMovePrice = 16;
}
