package me.frodosbeutel.exampleplugin.other;

import me.frodosbeutel.exampleplugin.battlePhase.BattlePhaseHandler;
import me.frodosbeutel.exampleplugin.data.Game;
import me.frodosbeutel.exampleplugin.data.PlayerData;
import me.frodosbeutel.exampleplugin.data.Server;
import me.frodosbeutel.exampleplugin.preperationPhase.PreperationPhaseHandler;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Map;

import static me.frodosbeutel.exampleplugin.ExamplePlugin.plugin;
import static me.frodosbeutel.exampleplugin.battlePhase.ClearArenasEvent.clearArenas;
import static me.frodosbeutel.exampleplugin.battlePhase.DrawEvent.handleDraw;
import static me.frodosbeutel.exampleplugin.battlePhase.GameEnd.handleGameEnd;
import static me.frodosbeutel.exampleplugin.battlePhase.PlayerOut.handlePlayerOut;
import static me.frodosbeutel.exampleplugin.data.Server.*;
import static me.frodosbeutel.exampleplugin.lobby.StartGameEvent.createGame;

public class Timer {

    public static void countDownTimer(){
        Bukkit.getScheduler().scheduleSyncRepeatingTask(plugin, () -> {
            countDownGameStart();
            countDownClickCooldown();
            countDownBattleTimer();
            countDownPreperationTimer();
        }, 0, 20);
    }

    private static void countDownGameStart() {
        Server.currentGameStartTime -= 1;
        if (Server.currentGameStartTime == 0) {
            Server.currentGameStartTime = Server.gameStartTime;
            createGame();
        }
        gameStartBossBar.setTitle("Game starts in " + Server.currentGameStartTime + " seconds!");
        gameStartBossBar.setProgress(Math.min(Server.currentGameStartTime / (gameStartTime * 1.0), 1.0));

        Bukkit.getOnlinePlayers();
        if (Bukkit.getOnlinePlayers().size() == 0) return;
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (gameStartBossBar.getPlayers().contains(player) && PlayerData.getInGame(player))
                gameStartBossBar.removePlayer(player);
            if (!gameStartBossBar.getPlayers().contains(player) && !PlayerData.getInGame(player))
                gameStartBossBar.addPlayer(player);
        }
    }

    private static void countDownPreperationTimer() {
        for (Map.Entry<Integer, Game> entry : gameList.entrySet()) {
            Game game = entry.getValue();
            if (game.isInBattle()) continue;

            game.setPreperationTime(game.getPreperationTime() - 1);
            game.getPreperationBossBar().setTitle("Preperation Time left: " + game.getPreperationTime());
            game.getPreperationBossBar().setProgress(Math.min(game.getPreperationTime() / (Server.preperationTime * 1.0), 1.0));

            if (game.getPreperationTime() == 0) {
                game.setPreperationTime(Server.preperationTime);
                game.setInBattle(true);
                game.getPreperationBossBar().removeAll(); //Clear Bossbar
                new BattlePhaseHandler(game);
            }
        }
    }

    private  static void countDownBattleTimer(){
        for (Map.Entry<Integer, Game> entry : gameList.entrySet()) {
            Game game = entry.getValue();
            if (!game.isInBattle()) continue;

            game.setBattleTime(game.getBattleTime() - 1);
            game.getBattleBossBar().setTitle("Battle Time left: " + game.getBattleTime());
            game.getBattleBossBar().setProgress(Math.min(game.getBattleTime() / (Server.battleTime * 1.0), 1.0));

            if (game.getBattleTime() == 0) {
                game.setBattleTime(Server.battleTime);
                game.setInBattle(false);
                game.getBattleBossBar().removeAll(); //Clear Bossbar
                handleDraw(game);
                clearArenas(game);
                handlePlayerOut(game);
                if (handleGameEnd(game)) continue;
                new PreperationPhaseHandler(game);
            }
        }
    }

    private static void countDownClickCooldown(){
        if (Bukkit.getOnlinePlayers().size() == 0) return;
        for (Player player : Bukkit.getOnlinePlayers()){
            PlayerData.setClickCooldown(player, 0);
        }
    }
}
