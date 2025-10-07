package org.civlabs.core;

import com.google.gson.internal.LinkedTreeMap;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;
import org.civlabs.core.Serializer.MaterialDeserializer;
import org.civlabs.core.Serializer.MaterialSerializer;
import org.civlabs.core.Command.ReloadConfigExecutor;
import org.civlabs.core.Command.TestExecutor;
import org.civlabs.core.CustomPlayer.CustomPlayer;
import org.civlabs.core.Manager.CustomPlayerManager;
import org.civlabs.core.Manager.GUIManager;
import org.civlabs.core.Manager.PacketManager;
import org.civlabs.core.Registry.SerializerRegistry;
import org.civlabs.core.Serializer.PlayerOptionMaterialDeserializer;
import org.civlabs.core.Serializer.PlayerOptionMaterialSerializer;

import java.util.Map;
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
        GUIManager.init();

        PacketManager.init();

        var x = """
                {
                  "UUID": "44761f26-37d0-4521-92fb-ba309cbdaccd",
                  "playerOptions": {
                    "core:defaultbackgroundmaterial": {
                      "value": {
                        "material": "LIGHT_GRAY_STAINED_GLASS_PANE"
                      }
                    }
                  }
                }""";


//        String s = SerializerRegistry.getGson().toJson(Material.ARROW);
//        Core.logger.info(s);
//        Material material = SerializerRegistry.getGson().fromJson(s, Material.class);
//        Core.logger.info(material.name());

//        CustomPlayer customPlayer = SerializerRegistry.getGson().fromJson(x, CustomPlayer.class);
//        Core.logger.info(customPlayer.option(new NamespacedKey(Core.getInstance(), "defaultbackgroundmaterial")).getValue(CustomPlayer.class).toString());
//        Core.logger.info(material.option(new NamespacedKey(Core.getInstance(), "defaultbackgroundmaterial")).getValue().toString());
//        LinkedTreeMap<String, String> stringMaterialLinkedTreeMap =
//                material.option(new NamespacedKey(Core.getInstance(), "defaultbackgroundmaterial")).getValue();
//
//        Core.logger.info(stringMaterialLinkedTreeMap.toString());
//
//        for (Map.Entry<String, String> entry : stringMaterialLinkedTreeMap.entrySet()) {
//            Core.logger.info(entry.getKey() + " -> " + entry.getValue());
//        }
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
//        new MaterialSerializer();
        new PlayerOptionMaterialDeserializer();
        new PlayerOptionMaterialSerializer();
//        new MaterialDeserializer();
//        new NamespacedKeyAdapter();
    }

    private void registerCommand(String name, CommandExecutor commandExecutor) {
        PluginCommand command = getCommand(name);
        if (command == null) return;
        command.setExecutor(commandExecutor);
    }
}
