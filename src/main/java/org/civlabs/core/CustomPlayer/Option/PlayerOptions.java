package org.civlabs.core.CustomPlayer.Option;

import org.bukkit.*;
import org.civlabs.core.Registry.CustomRegistry;
import org.civlabs.core.Registry.Registry;
import org.civlabs.core.Registry.RegistryReference;
import org.civlabs.core.Util.Triplet;

import java.lang.reflect.Type;
import java.util.function.Function;

public class PlayerOptions {
    public static final Registry<Triplet<Type, Function<String, Object>, Function<Object, String>>> PlayerOptions = new CustomRegistry<>("PlayerOptions");

    public static final RegistryReference<Triplet<Type, Function<String, Object>, Function<Object, String>>> MATERIAL =
            PlayerOptions.register("material",
                    Triplet.of(
                            Material.class,
                            Material::valueOf,
                            Object::toString
                    ));
    public static final RegistryReference<Triplet<Type, Function<String, Object>, Function<Object, String>>> SOUND =
            PlayerOptions.register("sound",
                    Triplet.of(
                            NamespacedKey.class,
                            NamespacedKey::fromString,
                            Object::toString
                    ));
}
