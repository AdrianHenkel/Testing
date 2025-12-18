package me.frodosbeutel.exampleplugin.other;

import me.frodosbeutel.exampleplugin.data.ArenaData;
import me.frodosbeutel.exampleplugin.data.Game;
import me.frodosbeutel.exampleplugin.data.PlayerData;
import me.frodosbeutel.exampleplugin.data.Server;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;

import static me.frodosbeutel.exampleplugin.ExamplePlugin.spawn;

public class JoinLeaveEvent implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e){
        Player player = e.getPlayer();
        player.setGameMode(GameMode.ADVENTURE);

        if (!player.hasPlayedBefore() || player.hasPermission("OP")){
            PlayerData.setElo(player, Server.startingElo);
        }

        setJoinReloadAttributes(player);
        setJoinLooseAttributes(player);
    }

        public static void setJoinReloadAttributes(Player player){
        PlayerData.setClickCooldown(player, 0);
        PlayerData.setGameID(player, 0);
        PlayerData.setInBattle(player, false);
        PlayerData.setHp(player, Server.startingHealth);
        PlayerData.setGold(player, Server.startingGold);
        PlayerData.setInQueue(player, false);
    }

    public static void setJoinLooseAttributes(Player player){
        player.setGameMode(GameMode.ADVENTURE);
        player.teleport(spawn);
        player.getInventory().clear();
        player.getInventory().addItem(new ItemStack(Material.COMPASS));
        player.sendMessage("Rightclick the compass to queue for the game!");
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent e){
        Player player = e.getPlayer();
        if (PlayerData.getInGame(player)){
            int gameId = PlayerData.getGameID(player);
            Game game = Server.gameList.get(gameId);
            game.setPlayersLeft(game.getPlayersLeft() - 1);
            game.getPlayers().remove(player);

            for (ArenaData arenaData : Server.arenaList){
                if (arenaData.getPlayer1() != null && arenaData.getPlayer1().equals(player)){
                    arenaData.setPlayer1(null);
                }
                if (arenaData.getPlayer2() != null && arenaData.getPlayer2().equals(player)){
                    arenaData.setPlayer2(null);
                }
                if (arenaData.getPlayer1() == null && arenaData.getPlayer2() == null) arenaData.setUsed(false);
            }
        }
    }
}
