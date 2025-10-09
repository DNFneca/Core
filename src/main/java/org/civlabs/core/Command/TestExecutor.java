package org.civlabs.core.Command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandPermission;
import co.aikar.commands.annotation.Default;
import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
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
