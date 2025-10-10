package me.DNFneca.VBlocks.GUI.GUI;

import lombok.Getter;
import lombok.Setter;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import me.DNFneca.VBlocks.GUI.GUIItem.GUIItem;
import me.DNFneca.VBlocks.GUI.GUIOption.GUIPlaceOption.GUIPlaceOption;
import me.DNFneca.VBlocks.Registry.RegistryReference;

import java.util.ArrayList;
import java.util.List;

import static me.DNFneca.VBlocks.GUI.GUIOption.GUIPlaceOption.GUIPlaceOptions.*;

public class ScrollableHorizontalGUI extends GUI {
    @Getter
    @Setter
    private int scrollIndex = 0;
    @Getter
    private final List<GUIItem> visibleItems = new ArrayList<>(0);



    public ScrollableHorizontalGUI(Component title, int size, List<GUIItem> items, List<RegistryReference<GUIPlaceOption>> placementOptions) {
        super(title, size);
        getPlacementOptions().addFields(placementOptions);
        visibleItems.addAll(items);
    }

    public ScrollableHorizontalGUI(Component title, int size, List<GUIItem> items) {
        super(title, size);
        getPlacementOptions().addField(SHOULD_PLACE_EXIT);
        getPlacementOptions().addField(SCROLLABLE_HORIZONTAL_NEXT);
        getPlacementOptions().addField(SCROLLABLE_HORIZONTAL_BACK);
        getPlacementOptions().addField(SHOULD_PLACE_SEARCH);
        getPlacementOptions().addField(SHOULD_PLACE_BACK_TO_DIFFERENT_MENU);
        visibleItems.addAll(items);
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
                this.getItems().removeField(SCROLLABLE_HORIZONTAL_BACK.value().getGuiPlacement().getSlotFunction().apply(this));
                getPlacementOptions().removeField(SCROLLABLE_HORIZONTAL_BACK);
            } else {
                getPlacementOptions().addField(SCROLLABLE_HORIZONTAL_BACK);
            }
        }

        if (visibleItems.size() < (itemIndex + offset)) {
            this.getItems().removeField(SCROLLABLE_HORIZONTAL_BACK.value().getGuiPlacement().getSlotFunction().apply(this));
            getPlacementOptions().removeField(SCROLLABLE_HORIZONTAL_BACK);
        } else {
            getPlacementOptions().addField(SCROLLABLE_HORIZONTAL_BACK);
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
