package com.vecoo.movelearner;

import com.vecoo.movelearner.command.LearnCommand;
import com.vecoo.movelearner.integration.cobblemon.CobblemonNeoForgeRuntime;
import com.vecoo.movelearner.integration.pixelmon.PixelmonRuntime;
import com.vecoo.movelearner.util.PermissionNodes;
import lombok.val;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.server.permission.events.PermissionGatherEvent;
import org.jetbrains.annotations.NotNull;

@Mod(MoveLearnerRuntime.MOD_ID)
public class MoveLearner {
    public MoveLearner() {
        val mods = ModList.get();

        if (mods.isLoaded("pixelmon")) {
            PixelmonRuntime.start();
            MoveLearnerRuntime.getLogger().info("Enabled the Pixelmon integration.");
        } else if (mods.isLoaded("cobblemon")) {
            CobblemonNeoForgeRuntime.start();
            MoveLearnerRuntime.getLogger().info("Enabled the Cobblemon integration.");
        } else {
            MoveLearnerRuntime.getLogger().warn("Install Pixelmon or Cobblemon to use MoveLearner.");
            return;
        }

        NeoForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onPermissionGather(@NotNull PermissionGatherEvent.Nodes event) {
        PermissionNodes.registerPermission(event);
    }

    @SubscribeEvent
    public void onRegisterCommands(@NotNull RegisterCommandsEvent event) {
        LearnCommand.register(event.getDispatcher());
    }

    @SubscribeEvent
    public void onServerStarting(@NotNull ServerStartingEvent event) {
        MoveLearnerRuntime.getRuntime().setServer(event.getServer());
    }
}
