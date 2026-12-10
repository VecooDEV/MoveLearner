package com.vecoo.movelearner.integration.cobblemon;

import com.cobblemon.mod.common.api.moves.MoveTemplate;
import com.cobblemon.mod.common.pokemon.Pokemon;
import com.vecoo.extralib.util.PlayerUtil;
import com.vecoo.movelearner.api.events.LearnEvent;
import com.vecoo.movelearner.CobblemonRuntime;
import lombok.val;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.NeoForge;
import org.jetbrains.annotations.NotNull;

public class CobblemonNeoForgeRuntime extends CobblemonRuntime {
    private CobblemonNeoForgeRuntime() {
    }

    public static void start() {
        val runtime = new CobblemonNeoForgeRuntime();

        runtime.initialize();
        runtime.loadCurrencies(ModList.get()::isLoaded);
    }

    @Override
    public boolean canBuyItem(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move,
                              @NotNull ItemStack itemStack, int price) {
        return !NeoForge.EVENT_BUS.post(new LearnEvent.BuyItem(player, pokemon, move, itemStack, price)).isCanceled();
    }

    @Override
    public boolean canBuyCurrency(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move, int price) {
        return !NeoForge.EVENT_BUS.post(new LearnEvent.BuyCurrency(player, pokemon, move, price)).isCanceled();
    }

    @Override
    public void removeItemStackTag(@NotNull ServerPlayer player, @NotNull ItemStack itemStack, int price) {
        PlayerUtil.removeItemStackTag(player, itemStack, DataComponents.CUSTOM_MODEL_DATA, price);
    }

    @Override
    @NotNull
    public String getPlayerLanguage(@NotNull ServerPlayer player) {
        return player.getLanguage();
    }
}
