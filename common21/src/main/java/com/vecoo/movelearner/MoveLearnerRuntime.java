package com.vecoo.movelearner;

import com.vecoo.extralib.loader.YamlLoader;
import com.vecoo.movelearner.config.CommonGuiConfig;
import com.vecoo.movelearner.config.CommonLocaleConfig;
import com.vecoo.movelearner.config.CommonServerConfig;
import lombok.Getter;
import lombok.Setter;
import lombok.val;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public abstract class MoveLearnerRuntime<S extends CommonServerConfig, L extends CommonLocaleConfig, G extends CommonGuiConfig> {
    public static final String MOD_ID = "movelearner";

    private static final Logger LOGGER = LoggerFactory.getLogger("com.vecoo.movelearner.MoveLearner");
    @Getter
    private static MoveLearnerRuntime<?, ?, ?> runtime;

    private final Class<S> serverConfigType;
    private final Class<L> localeConfigType;
    private final Class<G> guiConfigType;

    @Getter
    private S serverConfig;
    @Getter
    private L localeConfig;
    @Getter
    private G guiConfig;
    @Getter
    @Setter
    private MinecraftServer server;

    protected MoveLearnerRuntime(@NotNull Class<S> serverConfigType, @NotNull Class<L> localeConfigType, @NotNull Class<G> guiConfigType) {
        this.serverConfigType = serverConfigType;
        this.localeConfigType = localeConfigType;
        this.guiConfigType = guiConfigType;
    }

    protected void initialize() {
        loadConfig();
        runtime = this;
    }

    public abstract void openLearnPage(@NotNull ServerPlayer player, boolean force);

    public static Logger getLogger() {
        return LOGGER;
    }

    public void loadConfig() {
        try {
            val serverConfig = YamlLoader.load(this.serverConfigType, "config/movelearner/config.yml", false);
            val localeConfig = YamlLoader.load(this.localeConfigType, "config/movelearner/locale.yml", false);
            val guiConfig = YamlLoader.load(this.guiConfigType, "config/movelearner/gui.yml", false);

            if (serverConfig == null || localeConfig == null || guiConfig == null) {
                throw new IOException("Failed to load all MoveLearner configurations.");
            }

            this.serverConfig = serverConfig;
            this.localeConfig = localeConfig;
            this.guiConfig = guiConfig;
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}
