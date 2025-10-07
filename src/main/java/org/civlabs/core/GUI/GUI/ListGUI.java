package org.civlabs.core.GUI.GUI;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.civlabs.core.GUI.GUIItem.GUIItem;
import org.civlabs.core.GUI.GUIOption.GUIPlaceOption;
import org.civlabs.core.GUI.GUIOption.GUIPlacement;
import org.civlabs.core.Util.ItemUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ListGUI extends GUI {
    List<ItemStack> show = new ArrayList<>();

    public ListGUI(Component title, int size, List<ItemStack> items) {
        super(title, size);
        this.getPlacementOptions().putField(GUIPlaceOption.SHOULD_PLACE_EXIT, true);
        this.getPlacementOptions().putField(GUIPlaceOption.SHOULD_PLACE_SEARCH, true);
        this.getPlacementOptions().putField(GUIPlaceOption.SHOULD_PLACE_BACK_TO_DIFFERENT_MENU, true);
        show.addAll(items);
    }

    public ListGUI(Component title, int size, List<ItemStack> items, Map<GUIPlaceOption, Boolean> options) {
        super(title, size);
        for (Map.Entry<GUIPlaceOption, Boolean> entry : options.entrySet()) {
            getPlacementOptions().putField(entry.getKey(), entry.getValue());
        }
        show.addAll(items);
    }

    public ListGUI(Component title, int size, Map<GUIPlaceOption, Boolean> options, List<ItemStack> items) {
        super(title, size);
        getPlacementOptions().putFields(options);
        show.addAll(items);
    }

    @Override
    public void open(Player player) {
        int itemCount = 0;
        for (int placementIndex = 10; placementIndex < getSize() - 9; placementIndex++) {
            if (placementIndex % 9 != 0 && placementIndex % 9 != 8 && itemCount < show.size()) {
                if(show.get(itemCount).getType().isItem() && show.get(itemCount).getType() != Material.AIR) {
                    this.getItems().putField(placementIndex, ItemUtils.makeItemGUIItem(show.get(itemCount), ItemUtils.getFriendlyName(show.get(itemCount).getType())));
                }
                itemCount++;
            }
        }
        if (show.size() > getSize() - (18 + (getSize()/9 - 2) * 2)) {
            this.getItems().putField(getSize() - 1, new GUIItem(Material.ARROW, "Next").addOnClick((gui) -> next((Player) getInventory().getViewers().getFirst()), ClickType.UNKNOWN));
        }

        super.open(player);
    }

    public void next(Player player) {
        ArrayList<ItemStack> items = new ArrayList<>();
        for (int i = getSize() - (18 + (getSize()/9 - 2) * 2); i < show.size(); i++) {
            items.add(show.get(i));
        }
        new ListGUI(Component.text("Search Results"), 54, getPlacementOptions().all(), items).setParentGUI(this).open(player);
    }
}
