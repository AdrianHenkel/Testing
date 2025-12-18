package me.frodosbeutel.exampleplugin.commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static me.frodosbeutel.exampleplugin.data.PlayerData.*;

public class PlayerDataCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) return true;
        if (!(player.hasPermission("OP"))) return true;

        player.sendMessage("");
        player.sendMessage("------------------------");

        player.sendMessage("Base Stats:");
        player.sendMessage("Elo: " + getElo(player));
        player.sendMessage("In game: " + getInGame(player));
        player.sendMessage("In Queue: " + getInQueue(player));
        player.sendMessage("Click Cooldown: " + getClickCooldown(player));


        player.sendMessage("");
        player.sendMessage("In Game Stats:");
        player.sendMessage("HP: " + getHp(player));
        player.sendMessage("Gold: " + getGold(player));
        player.sendMessage("In Battle: " + getInBattle(player));
        player.sendMessage("Game ID: " + getGameID(player));

        player.sendMessage("");
        player.sendMessage("------------------------");

        return true;
    }
}
