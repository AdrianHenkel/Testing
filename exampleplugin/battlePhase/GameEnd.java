package me.frodosbeutel.exampleplugin.battlePhase;

import me.frodosbeutel.exampleplugin.data.Game;
import me.frodosbeutel.exampleplugin.data.PlayerData;
import me.frodosbeutel.exampleplugin.data.Server;
import org.bukkit.entity.Player;

import static me.frodosbeutel.exampleplugin.other.JoinLeaveEvent.setJoinLooseAttributes;
import static me.frodosbeutel.exampleplugin.other.JoinLeaveEvent.setJoinReloadAttributes;

public class GameEnd {
    public static boolean handleGameEnd(Game game){
        if (game.getPlayers().size() <= 1 || game.getPlayersLeft() <= 1){
            if (game.getPlayers().size() == 1){
                Player player = game.getPlayers().get(0);
                player.sendMessage("You won the game and obtained " + game.getEloPool() + " elo!");
                PlayerData.setElo(player, PlayerData.getElo(player) + game.getEloPool());

                setJoinReloadAttributes(player);
                setJoinLooseAttributes(player);
            }
            game.getPreperationBossBar().removeAll();
            game.getBattleBossBar().removeAll();

            game.getPlayers().clear();
            game.getMatchups().clear();

            Server.gameList.remove(game.getId());

            return true;
        }
        return false;
    }
}
