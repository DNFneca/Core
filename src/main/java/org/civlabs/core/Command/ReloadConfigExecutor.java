package org.civlabs.core.Command;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandPermission;
import co.aikar.commands.annotation.Default;
import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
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

public class ReloadConfigExecutor implements BasicCommand {

    @Override
    public void execute(CommandSourceStack commandSourceStack, String[] args) {
        Scheduler.runTask(ConfigFilesManager::reloadConfigFiles);
    }
}
