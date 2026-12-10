package com.vecoo.movelearner;

import com.cobblemon.mod.common.api.moves.MoveTemplate;
import com.cobblemon.mod.common.pokemon.Pokemon;
import com.vecoo.movelearner.api.currency.CurrencyProviderRegistry;
import com.vecoo.movelearner.config.GuiConfig;
import com.vecoo.movelearner.config.LocaleConfig;
import com.vecoo.movelearner.config.ServerConfig;
import com.vecoo.movelearner.impl.CobblemonCurrencyProvider;
import com.vecoo.movelearner.impl.ImpactorCurrencyProvider;
import com.vecoo.movelearner.impl.ItemCurrencyProvider;
import com.vecoo.movelearner.ui.pages.SelectPokemonPage;
import lombok.val;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.function.Predicate;

public abstract class CobblemonRuntime extends MoveLearnerRuntime<ServerConfig, LocaleConfig, GuiConfig> {
    protected CobblemonRuntime() {
        super(ServerConfig.class, LocaleConfig.class, GuiConfig.class);
    }

    protected void loadCurrencies(@NotNull Predicate<String> isModLoaded) {
        CurrencyProviderRegistry.register("item", ItemCurrencyProvider::new);

        if (isModLoaded.test("cobbledollars")) {
            CurrencyProviderRegistry.register("cobbledollars", CobblemonCurrencyProvider::new);
        }

        if (isModLoaded.test("impactor")) {
            CurrencyProviderRegistry.register("impactor", ImpactorCurrencyProvider::new);
        }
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

    @NotNull
    public static CobblemonRuntime getCobblemonRuntime() {
        return (CobblemonRuntime) getRuntime();
    }

    public abstract boolean canBuyItem(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move,
                                     @NotNull ItemStack itemStack, int price);

    public abstract boolean canBuyCurrency(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move, int price);

    public abstract void removeItemStackTag(@NotNull ServerPlayer player, @NotNull ItemStack itemStack, int price);

    @NotNull
    public abstract String getPlayerLanguage(@NotNull ServerPlayer player);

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
