package org.civlabs.core.CustomPlayer;

import lombok.Getter;
import lombok.Setter;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.civlabs.core.Core;
import org.civlabs.core.CustomPlayer.Option.PlayerOption;

import java.util.*;

public class CustomPlayer {
    @Getter
    @Setter
    private UUID UUID;
    @Getter
    @Setter
    private UUID currentGUI;
    private String name;
//    @Getter
//    @Setter
//    private Map<NamespacedKey, Long> abilitiesCastHistory = new HashMap<>();
    private final Map<String, PlayerOption> playerOptions = new HashMap<>(0);

    public CustomPlayer(UUID UUID) {
        this.UUID = UUID;
        option(new NamespacedKey(Core.getInstance(), "defaultBackGroundMaterial"), new PlayerOption(Material.LIGHT_GRAY_STAINED_GLASS_PANE));
    }

    public PlayerOption option(NamespacedKey namespacedKey) {
        return playerOptions.get(namespacedKey.toString());
    }

    public void option(NamespacedKey namespacedKey, PlayerOption playerOption) {
        playerOptions.put(namespacedKey.toString(), playerOption);
    }

    public Component getName() {
        return GsonComponentSerializer.gson().deserialize(name);
    }

    public void setName(Component name) {
        this.name = GsonComponentSerializer.gson().serialize(name);
    }

}