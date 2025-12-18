package me.frodosbeutel.exampleplugin.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static me.frodosbeutel.exampleplugin.data.Server.*;

public class ServerDataCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) return true;
        if (!(player.hasPermission("OP"))) return true;

        player.sendMessage("");
        player.sendMessage("------------------------");

        player.sendMessage("Number of Games: " + gameList.size());
        player.sendMessage("Number of Arenas: " + arenaList.size());
        player.sendMessage("Split Size: " + splitSize);
        player.sendMessage("Starting Gold: " + startingGold);
        player.sendMessage("Starting Elo: " + startingElo);
        player.sendMessage("Elo Loss: " + eloLoss);

        player.sendMessage("");
        player.sendMessage("Game Start Time: " + gameStartTime);
        player.sendMessage("Current Game Start Time: " + currentGameStartTime);
        player.sendMessage("BossBar Title: " + gameStartBossBar.getTitle());

        player.sendMessage("");
        player.sendMessage("------------------------");

        return true;
    }
}
