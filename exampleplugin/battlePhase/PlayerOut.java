package me.frodosbeutel.exampleplugin.battlePhase;

import me.frodosbeutel.exampleplugin.data.Game;
import me.frodosbeutel.exampleplugin.data.PlayerData;
import org.bukkit.entity.Player;

import static me.frodosbeutel.exampleplugin.ExamplePlugin.spawn;
import static me.frodosbeutel.exampleplugin.other.JoinLeaveEvent.setJoinLooseAttributes;
import static me.frodosbeutel.exampleplugin.other.JoinLeaveEvent.setJoinReloadAttributes;

public class PlayerOut {
    public static void handlePlayerOut(Game game) {
        for (Player player : game.getPlayers()) {  //2. Nötig wegen Entfernung
            if (PlayerData.getHp(player) <= 0) {
                player.sendMessage("You are out!");
                game.setPlayersLeft(game.getPlayersLeft() - 1);
                game.getPlayers().remove(player);
                setJoinReloadAttributes(player);
                setJoinLooseAttributes(player);
            }
        }
    }
}
