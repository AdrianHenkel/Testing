package me.frodosbeutel.exampleplugin.data;

import org.bukkit.Bukkit;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.HashMap;

public class Game {
    private int id = (int) (Math.random() * Integer.MAX_VALUE);
    private ArrayList<Player> players = new ArrayList<>();
    private HashMap<Player, Player> matchups = new HashMap<>();
    private int playersMax;
    private int playersLeft;
    private int currentRound = 0;
    private int eloPool = 0;
    private boolean inBattle = false;

    //Preperation Bossbar and Timer
    private int preperationTime = Server.preperationTime;
    private BossBar preperationBossBar = Bukkit.createBossBar("", BarColor.BLUE, BarStyle.SEGMENTED_6);

    //Battle Bossbar and Timer
    private int battleTime = Server.battleTime;
    private BossBar battleBossBar = Bukkit.createBossBar("", BarColor.RED, BarStyle.SEGMENTED_6);

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<Player> players) {
        this.players = players;
    }

    public int getPlayersMax() {
        return playersMax;
    }

    public void setPlayersMax(int playersMax) {
        this.playersMax = playersMax;
    }

    public int getPlayersLeft() {
        return playersLeft;
    }

    public void setPlayersLeft(int playersLeft) {
        this.playersLeft = playersLeft;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public void setCurrentRound(int currentRound) {
        this.currentRound = currentRound;
    }

    public int getEloPool() {
        return eloPool;
    }

    public void setEloPool(int eloPool) {
        this.eloPool = eloPool;
    }

    public boolean isInBattle() {
        return inBattle;
    }

    public void setInBattle(boolean inBattle) {
        this.inBattle = inBattle;
    }

    public int getPreperationTime() {
        return preperationTime;
    }

    public void setPreperationTime(int preperationTime) {
        this.preperationTime = preperationTime;
    }

    public BossBar getPreperationBossBar() {
        return preperationBossBar;
    }

    public void setPreperationBossBar(BossBar preperationBossBar) {
        this.preperationBossBar = preperationBossBar;
    }

    public int getBattleTime() {
        return battleTime;
    }

    public void setBattleTime(int battleTime) {
        this.battleTime = battleTime;
    }

    public BossBar getBattleBossBar() {
        return battleBossBar;
    }

    public void setBattleBossBar(BossBar battleBossBar) {
        this.battleBossBar = battleBossBar;
    }

    public HashMap<Player, Player> getMatchups() {
        return matchups;
    }

    public void setMatchups(HashMap<Player, Player> matchups) {
        this.matchups = matchups;
    }
}
