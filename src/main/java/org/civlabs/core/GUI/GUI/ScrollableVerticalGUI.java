package org.civlabs.core.GUI.GUI;

import lombok.Getter;
import lombok.Setter;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.civlabs.core.GUI.GUIItem.GUIItem;
import org.civlabs.core.GUI.GUIOption.GUIPlaceOption.GUIPlaceOption;
import org.civlabs.core.GUI.GUIOption.GUIPlaceOption.GUIPlaceOptions;
import org.civlabs.core.GUI.GUIOption.GUIPlacement;
import org.civlabs.core.Registry.RegistryReference;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.civlabs.core.GUI.GUIOption.GUIPlaceOption.GUIPlaceOptions.SCROLLABLE_VERTICAL_BACK;
import static org.civlabs.core.GUI.GUIOption.GUIPlaceOption.GUIPlaceOptions.SCROLLABLE_VERTICAL_NEXT;

public class ScrollableVerticalGUI extends GUI {
    @Getter
    @Setter
    private int scrollIndex = 0;
    @Getter
    private final List<ItemStack> visibleItems = new ArrayList<>(0);

    public ScrollableVerticalGUI(Component title, int size, List<ItemStack> items, List<RegistryReference<GUIPlaceOption>> placementOptions) {
        super(title, size);
        getPlacementOptions().addFields(placementOptions);
        visibleItems.addAll(items);
    }

    public ScrollableVerticalGUI(Component title, int size, List<ItemStack> items) {
        super(title, size);
        getPlacementOptions().addField(GUIPlaceOptions.SHOULD_PLACE_EXIT);
        getPlacementOptions().addField(SCROLLABLE_VERTICAL_NEXT);
        getPlacementOptions().addField(SCROLLABLE_VERTICAL_BACK);
        getPlacementOptions().addField(GUIPlaceOptions.SHOULD_PLACE_SEARCH);
        getPlacementOptions().addField(GUIPlaceOptions.SHOULD_PLACE_BACK_TO_DIFFERENT_MENU);
        visibleItems.addAll(items);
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
                this.getItems().removeField(SCROLLABLE_VERTICAL_BACK.value().getGuiPlacement().getSlotFunction().apply(this));
                getPlacementOptions().removeField(SCROLLABLE_VERTICAL_BACK);
            } else {
                getPlacementOptions().addField(SCROLLABLE_VERTICAL_BACK);
            }
        }
        if (visibleItems.size() < (itemIndex + offset)) {
            this.getItems().removeField(SCROLLABLE_VERTICAL_NEXT.value().getGuiPlacement().getSlotFunction().apply(this));
            getPlacementOptions().removeField(SCROLLABLE_VERTICAL_NEXT);
        } else {
            getPlacementOptions().addField(SCROLLABLE_VERTICAL_NEXT);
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
