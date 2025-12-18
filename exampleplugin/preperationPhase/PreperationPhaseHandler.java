package me.frodosbeutel.exampleplugin.preperationPhase;

import me.frodosbeutel.exampleplugin.data.Game;
import me.frodosbeutel.exampleplugin.data.PlayerData;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

import static me.frodosbeutel.exampleplugin.ExamplePlugin.gameSpawn;

public class PreperationPhaseHandler {
    Game game;

    public PreperationPhaseHandler(Game game) {
        this.game = game;
        handlePreperationPhase();
    }

    private void handlePreperationPhase(){
        for (Player player : game.getPlayers()){
            player.setHealth(20);
            player.setFoodLevel(20);
            player.setGameMode(GameMode.ADVENTURE);

            player.teleport(gameSpawn);
            player.getInventory().clear();
            player.getInventory().addItem(new ItemStack(Material.DIAMOND_SWORD));
            player.getInventory().setItem(EquipmentSlot.HEAD, new ItemStack(Material.DIAMOND_HELMET));
            player.getInventory().setItem(EquipmentSlot.CHEST, new ItemStack(Material.DIAMOND_CHESTPLATE));
            player.getInventory().setItem(EquipmentSlot.LEGS, new ItemStack(Material.DIAMOND_LEGGINGS));
            player.getInventory().setItem(EquipmentSlot.FEET, new ItemStack(Material.DIAMOND_BOOTS));

            game.getPreperationBossBar().addPlayer(player);
            game.setCurrentRound(game.getCurrentRound() + 1);
            PlayerData.setInBattle(player, false);
        }
    }
}
