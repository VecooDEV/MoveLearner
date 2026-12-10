package com.vecoo.movelearner;

import com.cobblemon.mod.common.api.moves.MoveTemplate;
import com.cobblemon.mod.common.pokemon.Pokemon;
import com.vecoo.movelearner.command.LearnCommand;
import com.vecoo.movelearner.util.Utils;
import lombok.Getter;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class MoveLearner extends CobblemonRuntime implements ModInitializer {
    @Getter
    private static MoveLearner instance;

    @Override
    public void onInitialize() {
        instance = this;

        initialize();
        loadCurrencies(FabricLoader.getInstance()::isModLoaded);

        CommandRegistrationCallback.EVENT.register(LearnCommand::register);
        ServerLifecycleEvents.SERVER_STARTING.register(this::setServer);
    }

    @Override
    public boolean canBuyItem(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move,
                              @NotNull ItemStack itemStack, int price) {
        return true;
    }

    @Override
    public boolean canBuyCurrency(@NotNull ServerPlayer player, @NotNull Pokemon pokemon, @NotNull MoveTemplate move, int price) {
        return true;
    }

    @Override
    public void removeItemStackTag(@NotNull ServerPlayer player, @NotNull ItemStack itemStack, int price) {
        Utils.removeItemStackTag(player, itemStack, DataComponents.CUSTOM_MODEL_DATA, price);
    }

    @Override
    @NotNull
    public String getPlayerLanguage(@NotNull ServerPlayer player) {
        return player.clientInformation().language();
    }
}
