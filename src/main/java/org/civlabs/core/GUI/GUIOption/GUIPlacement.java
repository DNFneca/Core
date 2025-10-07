package org.civlabs.core.GUI.GUIOption;

import org.civlabs.core.GUI.GUI.GUI;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public record GUIPlacement(Function<GUI, Integer> slotFunction, Function<String, Void> searchFunction) {

    public static GUIPlacement of(Function<GUI, Integer> slotFunction, Function<String, Void> searchFunction) {
        return new GUIPlacement(slotFunction, searchFunction);
    }

    public static GUIPlacement of(Function<GUI, Integer> slotFunction) {
        return new GUIPlacement(slotFunction, null);
    }
}
