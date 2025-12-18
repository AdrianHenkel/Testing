package me.frodosbeutel.exampleplugin.data;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;

import java.util.ArrayList;
import java.util.HashMap;

public class Server {
    //General Stats
    public static HashMap<Integer, Game> gameList = new HashMap<>();
    public static ArrayList<ArenaData> arenaList = new ArrayList<>();
    public static int splitSize = 50;
    public static int startingGold = 5;
    public static int startingElo = 100;
    public static double eloLoss = 0.05;
    public static int startingHealth = 3;

    //Timer
    public static int preperationTime = 10;
    public static int battleTime = 60;

    //Global Lobby BossBar
    public static int gameStartTime = 180;
    public static int currentGameStartTime = gameStartTime;
    public static BossBar gameStartBossBar = Bukkit.createBossBar("", BarColor.BLUE, BarStyle.SEGMENTED_6);
}
