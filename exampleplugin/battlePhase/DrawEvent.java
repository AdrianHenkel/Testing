package me.frodosbeutel.exampleplugin.battlePhase;

import me.frodosbeutel.exampleplugin.data.Game;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

import java.util.Map;

public class DrawEvent {
    public static void handleDraw(Game game) {
        for (Map.Entry<Player, Player> match : game.getMatchups().entrySet()) {
            Player player1 = match.getKey();
            Player player2 = match.getValue();
            if (player1 == null || player2 == null) return;
            if (player1.getGameMode() == GameMode.ADVENTURE && player2.getGameMode() == GameMode.ADVENTURE){ //Both alive
                if (player1.getHealth() == player2.getHealth()) {
                    if (player1.getFoodLevel() == player2.getFoodLevel()){
                        player1.setHealth(0);
                        player2.setHealth(0);
                    }
                    else if (player1.getFoodLevel() > player2.getFoodLevel()){
                        player2.setHealth(0);
                    }
                    else{
                        player1.setHealth(0);
                    }
                }
                else if (player1.getHealth() > player2.getHealth()) player2.setHealth(0);
                else player1.setHealth(0);
            }
        }
    }
}
