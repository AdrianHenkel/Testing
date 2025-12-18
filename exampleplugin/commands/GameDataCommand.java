package me.frodosbeutel.exampleplugin.commands;

import me.frodosbeutel.exampleplugin.data.Game;
import me.frodosbeutel.exampleplugin.data.PlayerData;
import me.frodosbeutel.exampleplugin.data.Server;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class GameDataCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (!(sender instanceof Player player)) return true;
        if (!(player.hasPermission("OP"))) return true;
        if (!(PlayerData.getInGame(player))) {
            player.sendMessage("You are not in a game!");
            return true;
        }

        int gameNumber = PlayerData.getGameID(player);
        Game game = Server.gameList.get(gameNumber);

        player.sendMessage("");
        player.sendMessage("------------------------");

        player.sendMessage("ID: " + game.getId());
        player.sendMessage("Number of Players: " + game.getPlayers().size());
        player.sendMessage("Current round: " + game.getCurrentRound());
        player.sendMessage("Elo Pool: " + game.getEloPool());

        player.sendMessage("");
        player.sendMessage("Player max: " + game.getPlayersMax());
        player.sendMessage("Players Left: " + game.getPlayersLeft());
        player.sendMessage("Preperation Time: " + game.getPreperationTime());
        player.sendMessage("Batle Time: " + game.getBattleTime());

        player.sendMessage("");
        player.sendMessage("------------------------");


        return true;
    }
}
