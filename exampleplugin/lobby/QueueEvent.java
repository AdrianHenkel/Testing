package me.frodosbeutel.exampleplugin.lobby;

import me.frodosbeutel.exampleplugin.data.PlayerData;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

public class QueueEvent implements Listener {

    @EventHandler
    public void onQueueStart(PlayerInteractEvent e) {
        Player player = e.getPlayer();
        if ((e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK)  //Block triggers twice, once for each hand! --> 1s click cooldown?
            && player.getInventory().getItemInMainHand().getType() == Material.COMPASS && !PlayerData.getInGame(player)){
            if (PlayerData.getClickCooldown(player) == 1){
                return;
            }

            boolean changed = false;
            PlayerData.setClickCooldown(player, 1);

            if (!PlayerData.getInQueue(player)){
                PlayerData.setInQueue(player, true);
                player.sendMessage("You are now in queue and will enter once a game starts!");
                changed = true;
            }
            if (PlayerData.getInQueue(player) && !changed){
                PlayerData.setInQueue(player, false);
                player.sendMessage("You left queue and won't enter any matches!");
            }
        }
    }
}
