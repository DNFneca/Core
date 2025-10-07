package org.civlabs.core.GUI.GUI;

import lombok.Getter;
import lombok.Setter;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.civlabs.core.GUI.GUIItem.GUIItem;
import org.civlabs.core.GUI.GUIOption.GUIPlaceOption;
import org.civlabs.core.GUI.GUIOption.GUIPlacement;
import org.civlabs.core.Options.Pair;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ScrollableVerticalGUI extends GUI {
    @Getter
    @Setter
    private int scrollIndex = 0;
    @Getter
    private final List<ItemStack> visibleItems = new ArrayList<>(0);

    private final GUIPlaceOption SCROLLABLE_VERTICAL_BACK = new GUIPlaceOption("scrollable_vertical_back",
            GUIPlacement.of(gui -> gui.getSize() - 1),
            new GUIItem(Material.ARROW, "Up")
                    .addOnClick((gui) -> back((Player) getInventory().getViewers().getFirst()), ClickType.UNKNOWN)
                    .addOnClick((gui) -> back((Player) getInventory().getViewers().getFirst(), 7), ClickType.SHIFT_LEFT));

    private final GUIPlaceOption SCROLLABLE_VERTICAL_NEXT = new GUIPlaceOption("scrollable_vertical_next",
            GUIPlacement.of(gui -> 8),
            new GUIItem(Material.ARROW, "Down")
                    .addOnClick((gui) -> next((Player) getInventory().getViewers().getFirst()), ClickType.UNKNOWN)
                    .addOnClick((gui) -> next((Player) getInventory().getViewers().getFirst(), 7), ClickType.SHIFT_LEFT));

    public ScrollableVerticalGUI(Component title, int size, List<ItemStack> items, Map<GUIPlaceOption, Boolean> placementOptions) {
        super(title, size);
        getPlacementOptions().putFields(placementOptions);
        visibleItems.addAll(items);
        overridePlacementOptions();
    }

    public ScrollableVerticalGUI(Component title, int size, List<ItemStack> items) {
        super(title, size);
        getPlacementOptions().putFields(Map.of(GUIPlaceOption.SHOULD_PLACE_EXIT, true,
                SCROLLABLE_VERTICAL_NEXT, true,
                SCROLLABLE_VERTICAL_BACK, true,
                GUIPlaceOption.SHOULD_PLACE_SEARCH, false,
                GUIPlaceOption.SHOULD_PLACE_BACK_TO_DIFFERENT_MENU, true));
        visibleItems.addAll(items);
        overridePlacementOptions();
    }

    private void overridePlacementOptions() {
        getPlacementOverride().putField(SCROLLABLE_VERTICAL_NEXT, true);
        getPlacementOverride().putField(SCROLLABLE_VERTICAL_BACK, true);
    }

    @Override
    public void open(Player player) {
        int itemIndex = 0;
        int offset = scrollIndex * 7;
        for (int placementIndex = 10; placementIndex < getSize() - 9; placementIndex++) {
            if (placementIndex % 9 != 0 && placementIndex % 9 != 8 && itemIndex < visibleItems.size()) {
                if(visibleItems.get(itemIndex + offset).getType().isItem() && visibleItems.get(itemIndex + offset).getType() != Material.AIR) {
                    this.getItems().putField(placementIndex, new GUIItem(visibleItems.get(itemIndex + offset)));
                }
                itemIndex++;
            }
        }


        if (scrollIndex == 0) {
            if (getParentGUI() == null) {
                this.getItems().removeField(SCROLLABLE_VERTICAL_BACK.getGuiPlacement().slotFunction().apply(this));
                getPlacementOverride().putField(SCROLLABLE_VERTICAL_BACK, false);
            } else {
                getPlacementOverride().putField(SCROLLABLE_VERTICAL_BACK, true);
            }
        }
        if (visibleItems.size() < (itemIndex + offset)) {
            this.getItems().removeField(SCROLLABLE_VERTICAL_NEXT.getGuiPlacement().slotFunction().apply(this));
            getPlacementOverride().putField(SCROLLABLE_VERTICAL_NEXT, false);
        } else {
            getPlacementOverride().putField(SCROLLABLE_VERTICAL_NEXT, true);
        }

        super.open(player);
    }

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
