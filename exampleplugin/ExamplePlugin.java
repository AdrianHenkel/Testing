package me.frodosbeutel.exampleplugin;

import me.frodosbeutel.exampleplugin.battlePhase.PlayerDeathEvent;
import me.frodosbeutel.exampleplugin.commands.ForceStartCommand;
import me.frodosbeutel.exampleplugin.data.ArenaData;
import me.frodosbeutel.exampleplugin.data.Game;
import me.frodosbeutel.exampleplugin.data.Server;
import me.frodosbeutel.exampleplugin.commands.GameDataCommand;
import me.frodosbeutel.exampleplugin.commands.PlayerDataCommand;
import me.frodosbeutel.exampleplugin.commands.ServerDataCommand;
import me.frodosbeutel.exampleplugin.lobby.QueueEvent;
import me.frodosbeutel.exampleplugin.other.JoinLeaveEvent;
import me.frodosbeutel.exampleplugin.other.Events;
import me.frodosbeutel.exampleplugin.other.Timer;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

import static me.frodosbeutel.exampleplugin.data.ArenaData.addArenas;
import static me.frodosbeutel.exampleplugin.data.Server.gameList;
import static me.frodosbeutel.exampleplugin.other.JoinLeaveEvent.setJoinLooseAttributes;
import static me.frodosbeutel.exampleplugin.other.JoinLeaveEvent.setJoinReloadAttributes;

public final class ExamplePlugin extends JavaPlugin {
    public static Plugin plugin;
    public static World world;
    public static Location spawn;
    public static Location gameSpawn;
    public static boolean inMinehut;

    @Override
    public void onEnable() {
        setVariables();
        handleRestart();
        handleEvents();
        handleCommands();
        handleTimer();
        addArenas();
    }

    private void setVariables() {
        plugin = this;
        world = Bukkit.getWorld("world");
        spawn = new Location(world, 1131, 130, 1094);
        spawn.setYaw(90); //West
        spawn.setPitch(0);

        Location location = new Location(world, 1130, 128, 1074);
        inMinehut = location.getBlock().getType() != Material.IRON_BLOCK;
        gameSpawn = new Location(world, 1084, 137, 1096);
    }

    private void handleRestart(){
        Collection<? extends Player> players = Bukkit.getOnlinePlayers();
        if (players.size() == 0) return;
        for (Player player : players){
            setJoinReloadAttributes(player);
            setJoinLooseAttributes(player);
        }
    }

    private void handleEvents() {
        //getServer().getPluginManager().registerEvents(new AfkDetection(), this);
        getServer().getPluginManager().registerEvents(new JoinLeaveEvent(), this);
        getServer().getPluginManager().registerEvents(new QueueEvent(), this);
        getServer().getPluginManager().registerEvents(new Events(), this);
        getServer().getPluginManager().registerEvents(new PlayerDeathEvent(), this);
    }

    private void handleCommands() {
        getCommand("getPlayerData").setExecutor(new PlayerDataCommand());
        getCommand("getServerData").setExecutor(new ServerDataCommand());
        getCommand("getGameData").setExecutor(new GameDataCommand());
        getCommand("forceStart").setExecutor(new ForceStartCommand());



        // getCommand("discord").setExecutor(new DiscordCommand());
        //getCommand("rules").setExecutor(new RulesComamnd());
    }

    private void handleTimer() {
        Timer.countDownTimer();
    }

    @Override
    public void onDisable() {
        Server.gameStartBossBar.removeAll();
        for (Player player : Bukkit.getOnlinePlayers()){
            setJoinReloadAttributes(player);
        }
        for (ArenaData arenaData : Server.arenaList){
            arenaData.setPlayer1(null);
            arenaData.setPlayer2(null);
            arenaData.setUsed(false);
        }
        for (Map.Entry<Integer, Game> entry : gameList.entrySet()) {
            Game game = entry.getValue();
            game.getPreperationBossBar().removeAll();
            game.getBattleBossBar().removeAll();
        }
    }
}