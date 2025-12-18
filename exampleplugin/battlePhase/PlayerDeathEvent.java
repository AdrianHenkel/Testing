package me.frodosbeutel.exampleplugin.battlePhase;

import me.frodosbeutel.exampleplugin.data.PlayerData;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import static me.frodosbeutel.exampleplugin.ExamplePlugin.gameSpawn;

public class PlayerDeathEvent implements Listener {
    @EventHandler
    public void onPlayerDeath(org.bukkit.event.entity.PlayerDeathEvent e){
        Player player = e.getPlayer();
        PlayerData.setHp(player, PlayerData.getHp(player) - 1);
        player.setGameMode(GameMode.SPECTATOR);
    }
}
