package org.civlabs.core.Registry;

import org.civlabs.core.CustomPlayer.Option.PlayerOption;
import org.civlabs.core.Util.Pair;
import org.civlabs.core.Util.Triplet;

import java.lang.reflect.Type;
import java.util.function.Consumer;
import java.util.function.Function;

public class PlayerOptionRegistry extends Registry<Triplet<Type, Function<String, Object>, Function<Object, String>>> {
    public static final PlayerOptionRegistry INSTANCE = new PlayerOptionRegistry();

    private PlayerOptionRegistry() {}
}
