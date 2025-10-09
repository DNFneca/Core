package org.civlabs.core.GUI.GUIOption.GUIPlaceOption;

import lombok.Getter;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.civlabs.core.GUI.GUI.GUI;
import org.civlabs.core.GUI.GUI.ListGUI;
import org.civlabs.core.GUI.GUI.ScrollableHorizontalGUI;
import org.civlabs.core.GUI.GUI.ScrollableVerticalGUI;
import org.civlabs.core.GUI.GUIField.GUIPlacementOptions;
import org.civlabs.core.GUI.GUIItem.GUIItem;
import org.civlabs.core.GUI.GUIOption.GUIPlacement;
import org.civlabs.core.Manager.RegistryManager;
import org.civlabs.core.Registry.CustomRegistry;
import org.civlabs.core.Registry.Registry;
import org.civlabs.core.Registry.RegistryReference;
import org.civlabs.core.Util.ComponentUtils;

public class GUIPlaceOptions {
    public static final Registry<GUIPlaceOption> GUIPlaceOptions = RegistryManager.createRegistry("GUIPlaceOptions");

    private static String temp;

    public static final RegistryReference<GUIPlaceOption> SHOULD_PLACE_BACK =
            GUIPlaceOptions.register("should_place_back",
                    new GUIPlaceOption()
                            .setGuiPlacement(GUIPlacement.of((gui) -> gui.getSize() - 9))
                            .setGuiItem(new GUIItem(Material.ARROW, "Back")
                                    .addOnClick((gui) -> gui.back((Player) gui.getInventory().getViewers().getFirst()))
                            )
                            .setVisible(true)
                            .build()
            );

    public static final RegistryReference<GUIPlaceOption> SHOULD_PLACE_EXIT =
            GUIPlaceOptions.register("should_place_exit",
                    new GUIPlaceOption()
                            .setGuiPlacement(GUIPlacement.of((gui) -> gui.getSize() - 5))
                            .setGuiItem(new GUIItem(Material.ARROW, "Exit")
                                    .addOnClick(GUI::closeGUI)
                            )
                            .setVisible(true)
                            .build()
            );

    public static final RegistryReference<GUIPlaceOption> SHOULD_PLACE_NEXT =
            GUIPlaceOptions.register("should_place_next",
                    new GUIPlaceOption()
                            .setGuiPlacement(GUIPlacement.of((gui) -> gui.getSize() - 1))
                            .setGuiItem(new GUIItem(Material.ARROW, "Back")
                                    .addOnClick((gui) -> gui.next((Player) gui.getInventory().getViewers().getFirst()))
                            )
                            .setVisible(true)
                            .build()
            );

    public static final RegistryReference<GUIPlaceOption> SHOULD_PLACE_BACK_TO_DIFFERENT_MENU =
            GUIPlaceOptions.register("should_place_return",
                    new GUIPlaceOption()
                            .setGuiPlacement(GUIPlacement.of((gui) -> {
                                GUI differentGUI = GUI.findFirstDifferentParent(gui);
                                if (differentGUI != null) {
                                    temp = ComponentUtils.serializeComponentAsString(GUI.findFirstDifferentParent(gui).getTitle());
                                    return gui.getSize() - 5;
                                }
                                return -1;
                            }))
                            .setGuiItem(new GUIItem(Material.ARROW, "Return to " + temp)
                                    .addOnClick((gui) -> gui.back((Player) gui.getInventory().getViewers().getFirst()))
                            )
                            .setVisible(true)
                            .build()
            );

    public static final RegistryReference<GUIPlaceOption> SHOULD_PLACE_SEARCH =
            GUIPlaceOptions.register("should_place_return",
                    new GUIPlaceOption()
                            .setGuiPlacement(GUIPlacement.of((gui) -> 4))
                            .setGuiItem(new GUIItem(Material.OAK_SIGN, "Search")
                                    .addOnClick((gui) -> gui.back((Player) gui.getInventory().getViewers().getFirst()))
                            )
                            .setVisible(true)
                            .build()
            );

    public static final RegistryReference<GUIPlaceOption> SCROLLABLE_HORIZONTAL_BACK =
            GUIPlaceOptions.register("scrollable_horizontal_back",
                    new GUIPlaceOption()
                            .setGuiPlacement(GUIPlacement.of((gui) -> gui.getSize() - 8))
                            .setGuiItem(new GUIItem(Material.ARROW, "Back")
                                    .addOnClick((gui) -> gui.back((Player) gui.getInventory().getViewers().getFirst()), ClickType.UNKNOWN)
                                    .addOnClick((gui) -> {
                                        if (!(gui instanceof ScrollableHorizontalGUI scrollableHorizontalGUI)) return;
                                        scrollableHorizontalGUI.back((Player) scrollableHorizontalGUI.getInventory().getViewers().getFirst(), 7);
                                    }, ClickType.SHIFT_LEFT))
                            .setVisible(true)
                            .build()
            );

    public static final RegistryReference<GUIPlaceOption> SCROLLABLE_HORIZONTAL_NEXT =
            GUIPlaceOptions.register("scrollable_horizontal_next",
                    new GUIPlaceOption()
                            .setGuiPlacement(GUIPlacement.of(gui -> gui.getSize() - 1))
                            .setGuiItem(new GUIItem(Material.ARROW, "Next")
                                    .addOnClick((gui) -> gui.next((Player) gui.getInventory().getViewers().getFirst()), ClickType.UNKNOWN)
                                    .addOnClick((gui) -> {
                                        if (!(gui instanceof ScrollableHorizontalGUI scrollableHorizontalGUI)) return;
                                        scrollableHorizontalGUI.next((Player) scrollableHorizontalGUI.getInventory().getViewers().getFirst(), 7);
                                    }, ClickType.SHIFT_LEFT))
                            .setVisible(true)
                            .build()
            );

    public static final RegistryReference<GUIPlaceOption> SCROLLABLE_VERTICAL_BACK =
            GUIPlaceOptions.register("scrollable_vertical_back",
                    new GUIPlaceOption()
                            .setGuiPlacement(GUIPlacement.of(gui -> gui.getSize() - 1))
                            .setGuiItem(new GUIItem(Material.ARROW, "Up")
                                    .addOnClick((gui) -> gui.back((Player) gui.getInventory().getViewers().getFirst()), ClickType.UNKNOWN)
                                    .addOnClick((gui) -> {
                                        if (!(gui instanceof ScrollableVerticalGUI scrollableVerticalGUI)) return;
                                        scrollableVerticalGUI.back((Player) scrollableVerticalGUI.getInventory().getViewers().getFirst(), 7);
                                    }, ClickType.SHIFT_LEFT))
                            .setVisible(true)
                            .build()
            );

    public static final RegistryReference<GUIPlaceOption> SCROLLABLE_VERTICAL_NEXT =
            GUIPlaceOptions.register("scrollable_vertical_next",
                    new GUIPlaceOption()
                            .setGuiPlacement(GUIPlacement.of(gui -> 8))
                            .setGuiItem(new GUIItem(Material.ARROW, "Down")
                                    .addOnClick((gui) -> gui.next((Player) gui.getInventory().getViewers().getFirst()), ClickType.UNKNOWN)
                                    .addOnClick((gui) -> {
                                        if (!(gui instanceof ScrollableVerticalGUI scrollableVerticalGUI)) return;
                                        scrollableVerticalGUI.next((Player) scrollableVerticalGUI.getInventory().getViewers().getFirst(), 7);
                                    }, ClickType.SHIFT_LEFT))
                            .setVisible(true)
                            .build()
            );
}

