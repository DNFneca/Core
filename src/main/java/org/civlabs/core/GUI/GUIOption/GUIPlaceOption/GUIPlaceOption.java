package org.civlabs.core.GUI.GUIOption.GUIPlaceOption;

import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.civlabs.core.GUI.GUI.GUI;
import org.civlabs.core.GUI.GUIItem.GUIItem;
import org.civlabs.core.GUI.GUIOption.GUIPlacement;
import org.civlabs.core.Util.ComponentUtils;

public class GUIPlaceOption {
    @Getter
    private boolean isVisible = true;
    @Getter
    private boolean isVisibleIfNotStated = false;
    @Getter
    private boolean isEditable = true;
    @Getter
    private GUIPlacement guiPlacement;
    @Getter
    private GUIItem guiItem;

//    TODO: Load the placement functions by default, add the default state to check when opening inventory, making more stuff implicit

    public GUIPlaceOption setGuiItem(GUIItem guiItem) {
        this.guiItem = guiItem;
        return this;
    }

    public GUIPlaceOption setGuiPlacement(GUIPlacement guiPlacement) {
        this.guiPlacement = guiPlacement;
        return this;
    }

    public GUIPlaceOption setVisibleIfNotStated(boolean visibleIfNotStated) {
        isVisibleIfNotStated = visibleIfNotStated;
        return this;
    }

    public GUIPlaceOption setVisible(boolean visible) {
        isVisible = visible;
        return this;
    }

    public GUIPlaceOption build() {
        isEditable = false;
        return this;
    }

}
