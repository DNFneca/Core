package org.civlabs.core.Command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandPermission;
import co.aikar.commands.annotation.Default;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.civlabs.core.Core;
import org.civlabs.core.GUI.GUI.ListGUI;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class TestExecutor implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (sender instanceof Player player && player.isOp()) {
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
            sender.sendMessage(Component.text("success"));
            return true;
        }
        sender.sendMessage(Component.text("Only oped players can execute this command!"));
        return true;
    }
}
