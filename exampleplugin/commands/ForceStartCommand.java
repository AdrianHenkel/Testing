package me.frodosbeutel.exampleplugin.commands;

import me.frodosbeutel.exampleplugin.data.Server;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class ForceStartCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) return true;
        if (!(player.hasPermission("OP"))) return true;
        Server.currentGameStartTime = 3;
        return true;
    }
}
