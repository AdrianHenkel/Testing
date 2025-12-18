package me.frodosbeutel.exampleplugin.battlePhase;

import me.frodosbeutel.exampleplugin.data.ArenaData;
import me.frodosbeutel.exampleplugin.data.Game;
import me.frodosbeutel.exampleplugin.data.Server;
import org.bukkit.entity.Player;

public class ClearArenasEvent {
    public static void clearArenas(Game game) {
        for (Player player : game.getPlayers()) {
            for (ArenaData arenaData : Server.arenaList){
                if (arenaData.getPlayer1() != null && arenaData.getPlayer1().equals(player) ||
                        arenaData.getPlayer2() != null && arenaData.getPlayer2().equals(player)){
                    arenaData.setPlayer1(null);
                    arenaData.setPlayer2(null);
                    arenaData.setUsed(false);
                }
            }
        }
    }
}
