package me.frodosbeutel.exampleplugin.lobby;

import me.frodosbeutel.exampleplugin.data.Game;
import me.frodosbeutel.exampleplugin.data.PlayerData;
import me.frodosbeutel.exampleplugin.preperationPhase.PreperationPhaseHandler;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.ArrayList;

import static me.frodosbeutel.exampleplugin.data.Server.*;

public class StartGameEvent {

    public static void createGame(){
        if (!(enoughPlayers())){
            return;
        }

        Game game = new Game();

        ArrayList<Player> players = new ArrayList<>();
        for (Player player : Bukkit.getOnlinePlayers()){
            if (PlayerData.getInQueue(player)) {
                players.add(player);
                int elo = setPlayerData(player, game);
                game.setEloPool(game.getEloPool() + elo);
            }
        }

        game.setPlayers(players);
        game.setPlayersMax(players.size());
        game.setPlayersLeft(players.size());
        gameList.put(game.getId(), game);
        new PreperationPhaseHandler(game);
    }

    private static boolean enoughPlayers() {
        int numberOfPlayers = 0;
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (PlayerData.getInQueue(player)) {
                numberOfPlayers += 1;
            }
        }
        return numberOfPlayers >= 2;
    }

    private static int setPlayerData(Player player, Game game){
        PlayerData.setInQueue(player, false);
        PlayerData.setGold(player, startingGold);
        PlayerData.setHp(player, startingHealth);
        PlayerData.setGameID(player, game.getId());
        PlayerData.setInBattle(player, false);

        int elo = (int) Math.floor(PlayerData.getElo(player) * eloLoss);
        PlayerData.setElo(player, PlayerData.getElo(player) - elo);
        return elo;
    }
}
