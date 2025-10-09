package org.civlabs.core.CustomPlayer.Option;

import org.bukkit.*;
import org.civlabs.core.Core;
import org.civlabs.core.Registry.PlayerOptionRegistry;
import org.civlabs.core.Util.Pair;
import org.civlabs.core.Util.Triplet;
import org.jetbrains.annotations.NotNull;

public class PlayerOptions {
    private PlayerOptions() { }

    public static void init() {
        PlayerOptionRegistry.INSTANCE.register(
                new NamespacedKey(Core.getInstance(), "material"),
                Triplet.of(
                        Material.class,
                        Material::valueOf,
                        Object::toString
                )
        );
        PlayerOptionRegistry.INSTANCE.register(
                new NamespacedKey(Core.getInstance(), "sound"),
                Triplet.of(
                        NamespacedKey.class,
                        NamespacedKey::fromString,
                        Object::toString
                )
        );
    }
}
