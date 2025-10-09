package org.civlabs.core.GUI.GUIOption;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.civlabs.core.Core;
import org.civlabs.core.GUI.GUI.GUI;
import org.civlabs.core.GUI.GUIItem.GUIItem;
import org.civlabs.core.Registry.GUIPlaceOptionRegistry;
import org.civlabs.core.Util.ComponentUtils;

public class GUIPlaceOption {
    @Getter
    private final NamespacedKey key;
    @Getter
    @Setter
    private GUIPlacement guiPlacement;
    @Getter
    @Setter
    private GUIItem guiItem;

//    TODO: Load the placement functions by default, add the default state to check when opening inventory, making more stuff implicit

    private static String temp;

    public static final GUIPlaceOption SHOULD_PLACE_BACK = new GUIPlaceOption("should_place_back",
            GUIPlacement.of((gui) -> gui.getSize() - 9),
            new GUIItem(Material.ARROW, "Back")
                    .addOnClick((gui) -> gui.back((Player) gui.getInventory().getViewers().getFirst()))
            );
    public static final GUIPlaceOption SHOULD_PLACE_EXIT = new GUIPlaceOption("should_place_exit",
            GUIPlacement.of((gui) -> gui.getSize() - 5),
            new GUIItem(Material.ARROW, "Exit")
                    .addOnClick(GUI::closeGUI)
    );
    public static final GUIPlaceOption SHOULD_PLACE_NEXT = new GUIPlaceOption("should_place_next",
            GUIPlacement.of((gui) -> gui.getSize() - 1),
            new GUIItem(Material.ARROW, "Back")
                    .addOnClick((gui) -> gui.next((Player) gui.getInventory().getViewers().getFirst()))
    );
    public static final GUIPlaceOption SHOULD_PLACE_BACK_TO_DIFFERENT_MENU = new GUIPlaceOption("should_place_return",
            GUIPlacement.of((gui) ->  {
                GUI differentGUI = GUI.findFirstDifferentParent(gui);
                if (differentGUI != null) {
                    temp = ComponentUtils.serializeComponentAsString(GUI.findFirstDifferentParent(gui).getTitle());
                    return gui.getSize() - 5;
                }
                return -1;
            }),
            new GUIItem(Material.ARROW, "Return to " + temp)
                    .addOnClick((gui) -> gui.back((Player) gui.getInventory().getViewers().getFirst()))
    );
    public static final GUIPlaceOption SHOULD_PLACE_SEARCH = new GUIPlaceOption("should_place_search",
            GUIPlacement.of((gui) -> 4),
            new GUIItem(Material.OAK_SIGN, "Search")
                    .addOnClick((gui) -> gui.back((Player) gui.getInventory().getViewers().getFirst()))
    );

    public GUIPlaceOption(NamespacedKey namespacedKey, GUIPlacement placement, GUIItem guiItem) {
        GUIPlaceOptionRegistry.INSTANCE.register(namespacedKey, this);
        this.key = namespacedKey;
        this.guiPlacement = placement;
        this.guiItem = guiItem;
    }


    public GUIPlaceOption(String name, GUIPlacement placement, GUIItem guiItem) {
        GUIPlaceOptionRegistry.INSTANCE.register(new NamespacedKey(Core.getInstance(), name), this);
        this.key = new NamespacedKey(Core.getInstance(), name);
        this.guiPlacement = placement;
        this.guiItem = guiItem;
    }

}
