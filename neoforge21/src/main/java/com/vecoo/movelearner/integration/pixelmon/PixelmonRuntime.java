package com.vecoo.movelearner.integration.pixelmon;

import com.vecoo.movelearner.integration.pixelmon.api.currency.CurrencyProviderRegistry;
import com.vecoo.movelearner.integration.pixelmon.config.GuiConfig;
import com.vecoo.movelearner.integration.pixelmon.config.LocaleConfig;
import com.vecoo.movelearner.integration.pixelmon.config.ServerConfig;
import com.vecoo.movelearner.integration.pixelmon.impl.ImpactorCurrencyProvider;
import com.vecoo.movelearner.integration.pixelmon.impl.ItemCurrencyProvider;
import com.vecoo.movelearner.integration.pixelmon.impl.PixelmonCurrencyProvider;
import com.vecoo.movelearner.MoveLearnerRuntime;
import com.vecoo.movelearner.integration.pixelmon.ui.pages.SelectPokemonPage;
import lombok.val;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.fml.ModList;
import org.jetbrains.annotations.NotNull;

public class PixelmonRuntime extends MoveLearnerRuntime<ServerConfig, LocaleConfig, GuiConfig> {
    private PixelmonRuntime() {
        super(ServerConfig.class, LocaleConfig.class, GuiConfig.class);
    }

    public static void start() {
        val runtime = new PixelmonRuntime();

        runtime.initialize();
        runtime.loadCurrencies();
    }

    @NotNull
    public static PixelmonRuntime getPixelmonRuntime() {
        return (PixelmonRuntime) getRuntime();
    }

    @Override
    public void openLearnPage(@NotNull ServerPlayer player, boolean force) {
        val page = new SelectPokemonPage(player);

        if (force) {
            page.openForce();
        } else {
            page.open();
        }
    }

    private void loadCurrencies() {
        CurrencyProviderRegistry.register("item", ItemCurrencyProvider::new);
        CurrencyProviderRegistry.register("pixelmon", PixelmonCurrencyProvider::new);

        if (ModList.get().isLoaded("impactor")) {
            CurrencyProviderRegistry.register("impactor", ImpactorCurrencyProvider::new);
        }
    }

    @Override
    public ServerConfig getServerConfig() {
        return super.getServerConfig();
    }

    @Override
    public LocaleConfig getLocaleConfig() {
        return super.getLocaleConfig();
    }

    @Override
    public GuiConfig getGuiConfig() {
        return super.getGuiConfig();
    }
}
