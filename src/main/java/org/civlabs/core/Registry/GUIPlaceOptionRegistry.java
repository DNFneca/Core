package org.civlabs.core.Registry;

import org.civlabs.core.GUI.GUIItem.GUIItem;
import org.civlabs.core.GUI.GUIOption.GUIPlaceOption;
import org.civlabs.core.GUI.GUIOption.GUIPlacement;
import org.civlabs.core.Options.Pair;

public class GUIPlaceOptionRegistry extends Registry<GUIPlaceOption> {
    public static final GUIPlaceOptionRegistry INSTANCE = new GUIPlaceOptionRegistry();

    private GUIPlaceOptionRegistry() {}
}