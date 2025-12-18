package me.frodosbeutel.exampleplugin.other;

import me.frodosbeutel.exampleplugin.data.PlayerData;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;

public class Events implements Listener {
    @EventHandler
    public void onPlayerAttackEntity(EntityDamageByEntityEvent e){
        if (!(e.getDamager() instanceof Player player)) return;
        if (!PlayerData.getInBattle(player)) e.setCancelled(true);
    }

    @EventHandler
    public void onHungerLevelChange(FoodLevelChangeEvent e){
        if (!(e.getEntity() instanceof Player player)) return;
        if (!PlayerData.getInBattle(player)) e.setCancelled(true);
    }

    //Kills me and not the other
    //Then someone Stuck
    //And i am permanently in spectator

}
