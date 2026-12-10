package com.vecoo.movelearner.impl;

import com.vecoo.extralib.ui.api.GuiHelpers;
import com.vecoo.extralib.util.ItemUtil;
import com.vecoo.extralib.util.PlayerUtil;
import com.vecoo.extralib.util.TextUtil;
import com.vecoo.movelearner.MoveLearnerRuntime;
import lombok.val;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class ItemPayment {
    public static boolean buy(@NotNull ServerPlayer player, int price, @NotNull Predicate<ItemStack> canBuy,
                              @NotNull Consumer<ItemStack> removeTagged) {
        val runtime = MoveLearnerRuntime.getRuntime();
        val serverConfig = runtime.getServerConfig();
        val localeConfig = runtime.getLocaleConfig();
        val itemStack = ItemUtil.parseItemCustomModel(serverConfig.getItemPriceMove());

        if (itemStack.isEmpty()) {
            player.sendSystemMessage(TextUtil.formatMessage(localeConfig.getNotValidItem()));
            GuiHelpers.close(player);
            return false;
        }

        val strongTags = serverConfig.isItemStrongTags();
        val amount = strongTags ? PlayerUtil.countItemStack(player, itemStack)
                : PlayerUtil.countItemStackTag(player, itemStack, DataComponents.CUSTOM_MODEL_DATA);

        if (amount < price) {
            CurrencyMessages.insufficient(player, price, localeConfig.getItemCurrency());
            return false;
        }

        if (!canBuy.test(itemStack)) {
            return false;
        }

        if (strongTags) {
            PlayerUtil.removeItemStack(player, itemStack, price);
        } else {
            removeTagged.accept(itemStack);
        }

        return true;
    }
}
