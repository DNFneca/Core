package org.civlabs.core.GUI.GUI;

import lombok.Getter;
import lombok.Setter;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.civlabs.core.GUI.GUIItem.GUIItem;
import org.civlabs.core.GUI.GUIOption.GUIPlaceOption;
import org.civlabs.core.GUI.GUIOption.GUIPlacement;
import org.civlabs.core.Options.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ScrollableHorizontalGUI extends GUI {
    @Getter
    @Setter
    private int scrollIndex = 0;
    @Getter
    private final List<GUIItem> visibleItems = new ArrayList<>(0);

    private final GUIPlaceOption SCROLLABLE_HORIZONTAL_BACK = new GUIPlaceOption("scrollable_horizontal_back",
            GUIPlacement.of(gui -> gui.getSize() - 8),
            new GUIItem(Material.ARROW, "Back")
                    .addOnClick((gui) -> back((Player) getInventory().getViewers().getFirst()), ClickType.UNKNOWN)
                    .addOnClick((gui) -> back((Player) getInventory().getViewers().getFirst(), 7), ClickType.SHIFT_LEFT));

    private final GUIPlaceOption SCROLLABLE_HORIZONTAL_NEXT = new GUIPlaceOption("scrollable_horizontal_next",
            GUIPlacement.of(gui -> gui.getSize() - 1),
            new GUIItem(Material.ARROW, "Next")
                    .addOnClick((gui) -> next((Player) getInventory().getViewers().getFirst()), ClickType.UNKNOWN)
                    .addOnClick((gui) -> next((Player) getInventory().getViewers().getFirst(), 7), ClickType.SHIFT_LEFT));


    public ScrollableHorizontalGUI(Component title, int size, List<GUIItem> items, Map<GUIPlaceOption, Boolean> placementOptions) {
        super(title, size);
        getPlacementOptions().putFields(placementOptions);
        visibleItems.addAll(items);
        overridePlacementOptions();
    }

    public ScrollableHorizontalGUI(Component title, int size, List<GUIItem> items) {
        super(title, size);
        getPlacementOptions().putFields(Map.of(GUIPlaceOption.SHOULD_PLACE_EXIT, true,
                SCROLLABLE_HORIZONTAL_NEXT, true,
                SCROLLABLE_HORIZONTAL_BACK, true,
                GUIPlaceOption.SHOULD_PLACE_SEARCH, false,
                GUIPlaceOption.SHOULD_PLACE_BACK_TO_DIFFERENT_MENU, true));
        visibleItems.addAll(items);
        overridePlacementOptions();
    }

    private void overridePlacementOptions() {
        getPlacementOverride().putField(SCROLLABLE_HORIZONTAL_BACK, true);
        getPlacementOverride().putField(SCROLLABLE_HORIZONTAL_NEXT, true);
    }

    @Override
    public void open(Player player) {
        int itemIndex = 0;
        int rows = getSize() / 9 - 2;
        int offset = scrollIndex * rows;

        for (int row = 0; row < 7; row++) {
            for (int column = 0; column < rows; column++) {
                if (itemIndex + offset < visibleItems.size()) {
                    this.getItems().putField(row + 10 + (column * 9), visibleItems.get(itemIndex + offset));
                } else {
                    this.getItems().removeField(row + 10 + (column * 9));
                }
                itemIndex++;
            }
        }

        if (scrollIndex == 0) {
            if (getParentGUI() == null) {
                this.getItems().removeField(GUIPlaceOption.SHOULD_PLACE_BACK.getGuiPlacement().slotFunction().apply(this));
                getPlacementOverride().putField(SCROLLABLE_HORIZONTAL_BACK, false);
            } else {
                getPlacementOverride().putField(SCROLLABLE_HORIZONTAL_BACK, true);
            }
        }

        if (visibleItems.size() < (itemIndex + offset)) {
            this.getItems().removeField(GUIPlaceOption.SHOULD_PLACE_BACK.getGuiPlacement().slotFunction().apply(this));
            getPlacementOverride().putField(SCROLLABLE_HORIZONTAL_BACK, false);
        } else {
            getPlacementOverride().putField(SCROLLABLE_HORIZONTAL_BACK, true);
        }

        super.open(player);
    }

    // Help by cheetah71114 on discord what a legend!

    @Override
    public void next(Player player) {
        scrollIndex++;
        open(player);
    }

    public void next(Player player, int amount) {
        int rows = getSize() / 9 - 2;
        int offset = (scrollIndex + amount) * rows;
        int itemInCenter = rows * 7;

        if ((itemInCenter + offset) - visibleItems.size() > rows) {
            next(player, amount-1);
            return;
        }

        scrollIndex += amount;
        open(player);
    }


    @Override
    public void back(Player player) {
        if (scrollIndex > 0) {
            scrollIndex--;
            open(player);
            return;
        }
        super.back(player);
    }

    public void back(Player player, int amount) {
        if (scrollIndex - amount < 0) scrollIndex = 0;
        else scrollIndex -= amount;
        open(player);
    }
}
