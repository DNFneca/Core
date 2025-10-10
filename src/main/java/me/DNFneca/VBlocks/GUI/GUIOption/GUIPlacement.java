package me.DNFneca.VBlocks.GUI.GUIOption;

import lombok.AllArgsConstructor;
import lombok.Getter;
import me.DNFneca.VBlocks.GUI.GUI.GUI;

import java.util.function.Function;

@AllArgsConstructor
@Getter
public class GUIPlacement {
    private final Function<GUI, Integer> slotFunction;
    private final Function<String, Void> searchFunction;

    public static GUIPlacement of(Function<GUI, Integer> slotFunction, Function<String, Void> searchFunction) {
        return new GUIPlacement(slotFunction, searchFunction);
    }

    public static GUIPlacement of(Function<GUI, Integer> slotFunction) {
        return new GUIPlacement(slotFunction, null);
    }
}
