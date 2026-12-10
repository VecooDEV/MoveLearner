package com.vecoo.movelearner.integration.pixelmon.config;

import com.vecoo.extralib.shade.spongepowered.configurate.objectmapping.ConfigSerializable;
import com.vecoo.movelearner.config.CommonLocaleConfig;
import lombok.Getter;

@Getter
@ConfigSerializable
@SuppressWarnings("FieldMayBeFinal")
public class LocaleConfig extends CommonLocaleConfig {
    private String pixelmonCurrency = "pokedollars";
}
