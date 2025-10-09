package org.civlabs.core.Registry;

import org.civlabs.core.GUI.GUIOption.GUIPlaceOption;

public class GUIPlaceOptionRegistry extends Registry<GUIPlaceOption> {
    public static final GUIPlaceOptionRegistry INSTANCE = new GUIPlaceOptionRegistry();

    private GUIPlaceOptionRegistry() {}
}