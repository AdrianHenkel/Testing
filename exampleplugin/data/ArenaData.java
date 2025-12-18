package me.frodosbeutel.exampleplugin.data;

import org.bukkit.Location;
import org.bukkit.entity.Player;

import static me.frodosbeutel.exampleplugin.ExamplePlugin.world;

public class ArenaData {
    private boolean used = false;

    private Location spawnPoint1;
    private Player player1;

    private Location spawnPoint2;
    private Player player2;

    public ArenaData(Location spawnPoint1, Location spawnPoint2) {
        this.spawnPoint1 = spawnPoint1;
        this.spawnPoint2 = spawnPoint2;
    }

    public boolean isUsed() {
        return used;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }

    public Location getSpawnPoint1() {
        return spawnPoint1;
    }

    public void setSpawnPoint1(Location spawnPoint1) {
        this.spawnPoint1 = spawnPoint1;
    }

    public Player getPlayer1() {
        return player1;
    }

    public void setPlayer1(Player player1) {
        this.player1 = player1;
    }

    public Location getSpawnPoint2() {
        return spawnPoint2;
    }

    public void setSpawnPoint2(Location spawnPoint2) {
        this.spawnPoint2 = spawnPoint2;
    }

    public Player getPlayer2() {
        return player2;
    }

    public void setPlayer2(Player player2) {
        this.player2 = player2;
    }

    public static void addArenas(){
        Server.arenaList.add(new ArenaData(new Location(world, 1085, 139, 1151), new Location(world, 1086, 139, 1137))); //7
        Server.arenaList.add(new ArenaData(new Location(world, 1136, 131, 1145), new Location(world, 1122, 131, 1145)));  //8
        Server.arenaList.add(new ArenaData(new Location(world, 1131, 131, 1036), new Location(world, 1131, 131, 1051)));  //5
        Server.arenaList.add(new ArenaData(new Location(world, 1185, 137, 1148), new Location(world, 1173, 137, 1147)));  //2
        Server.arenaList.add(new ArenaData(new Location(world, 1088, 138, 1187), new Location(world, 1088, 138, 1202))); //9

    }
}
