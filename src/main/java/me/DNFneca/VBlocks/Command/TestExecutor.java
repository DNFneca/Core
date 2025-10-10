package me.DNFneca.VBlocks.Command;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import me.DNFneca.VBlocks.GUI.GUI.ListGUI;

import java.util.List;

public class TestExecutor implements BasicCommand {

    @Override
    public void execute(CommandSourceStack commandSourceStack, String[] args) {
        if (commandSourceStack.getExecutor() instanceof Player player && player.isOp()) {
            new ListGUI(Component.text("List"), 27, List.of(
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING),
                    ItemStack.of(Material.STRING)
            )).open(player);
            return;
        }
        commandSourceStack.getExecutor().sendMessage(Component.text("Only oped players can execute this command!"));
    }
}
