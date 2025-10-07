package org.civlabs.core.GUI.GUIItem;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.civlabs.core.GUI.GUI.GUI;
import org.civlabs.core.Lore.Lore;

import java.util.function.Consumer;

@AllArgsConstructor
@Getter
public class GUIItemClickEvent {
    private Consumer<GUI> consumer;
    private Lore shortDescriptionOfEvent;
    private GUIItemClickOptions options;

    public static GUIItemClickEvent of(Consumer<GUI> consumer, Lore lore, GUIItemClickOptions options) {
        return new GUIItemClickEvent(consumer, lore, options);
    }

    public static GUIItemClickEvent of(Consumer<GUI> consumer, Lore lore) {
        return new GUIItemClickEvent(consumer, lore, GUIItemClickOptions.of(true, true));
    }

    public static GUIItemClickEvent of(Consumer<GUI> consumer) {
        return new GUIItemClickEvent(consumer, null, GUIItemClickOptions.of(false, false));
    }
}
