package org.civlabs.core;

import org.bukkit.plugin.java.JavaPlugin;
import org.civlabs.core.CustomPlayer.Option.PlayerOptions;
import org.civlabs.core.Command.ReloadConfigExecutor;
import org.civlabs.core.Command.TestExecutor;
import org.civlabs.core.Manager.CustomPlayerManager;
import org.civlabs.core.Manager.GUIManager;
import org.civlabs.core.Manager.PacketManager;
import org.civlabs.core.Serializer.NamespacedKeyDeserializer;
import org.civlabs.core.Serializer.NamespacedKeySerializer;
import org.civlabs.core.Serializer.PlayerOptionDeserializer;
import org.civlabs.core.Serializer.PlayerOptionSerializer;

import java.util.logging.Logger;

public final class Core extends JavaPlugin {

    public static Logger logger;

    @Override
    public void onEnable() {
        // Plugin startup logic
        logger = getLogger();

        setupAdapters();
        setupCommands();

        this.getDataFolder().mkdirs();

        CustomPlayerManager.init();
        PlayerOptions.init();
        GUIManager.init();

        PacketManager.init();

    }

    @Override
    public void onDisable() {
        CustomPlayerManager.saveAll();
        // Plugin shutdown logic
    }

    public static Core getInstance() {
        return getPlugin(Core.class);
    }

    private void setupCommands() {
        registerCommand("reloadconfig", new ReloadConfigExecutor());
        registerCommand("test", new TestExecutor());
    }

    private void setupAdapters() {
        new PlayerOptionDeserializer();
        new PlayerOptionSerializer();
        new NamespacedKeyDeserializer();
        new NamespacedKeySerializer();
    }
}
