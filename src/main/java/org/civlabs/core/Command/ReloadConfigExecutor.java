package org.civlabs.core.Command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandPermission;
import co.aikar.commands.annotation.Default;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.civlabs.core.Config.ConfigFilesManager;
import org.civlabs.core.Core;
import org.civlabs.core.Scheduler.Scheduler;
import org.jetbrains.annotations.NotNull;

public class ReloadConfigExecutor implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        Bukkit.getGlobalRegionScheduler().execute(Core.getInstance(), () -> {
            if (sender.isOp()) {
                ConfigFilesManager.reloadConfigFiles();
                return;
            }
            sender.sendMessage("You do not have permission to reload the config");
        });
        return true;
    }
}
