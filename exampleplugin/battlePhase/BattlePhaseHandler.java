package me.frodosbeutel.exampleplugin.battlePhase;

import me.frodosbeutel.exampleplugin.data.ArenaData;
import me.frodosbeutel.exampleplugin.data.Game;
import me.frodosbeutel.exampleplugin.data.PlayerData;
import me.frodosbeutel.exampleplugin.data.Server;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;

import java.util.Comparator;
import java.util.concurrent.ThreadLocalRandom;

public class BattlePhaseHandler {
    Game game;

    public BattlePhaseHandler(Game game) {
        this.game = game;
        handleBattlePhase();
    }

    private void handleBattlePhase() {
        game.getPlayers().sort(sortPlayers());

        Player randomPlayer = null;

        //Random player gets free game
        if (game.getPlayers().size() % 2 == 1) {
            randomPlayer = game.getPlayers().get(ThreadLocalRandom.current().nextInt(game.getPlayers().size()));
            game.getPlayers().remove(randomPlayer);
            randomPlayer.sendMessage("You get a free round!");
        }

        //Find Matchup
        for (int i = 0; i < game.getPlayers().size() - 1; i += 2) {
            Player player1 = game.getPlayers().get(i);
            Player player2 = game.getPlayers().get(i + 1);
            game.getMatchups().put(player1, player2);
            PlayerData.setInBattle(player1, true);
            PlayerData.setInBattle(player2, true);

            //Match Arena and Teleport
            for (ArenaData arena : Server.arenaList) {
                if (arena.isUsed()) continue;
                arena.setUsed(true);
                arena.setPlayer1(player1);
                player1.teleport(arena.getSpawnPoint1());
                arena.setPlayer2(player2);
                player2.teleport(arena.getSpawnPoint2());
                break;
            }
        }

        //Put him back in
        game.getPlayers().add(randomPlayer);

        for (Player player : game.getPlayers()){
            player.setGameMode(GameMode.ADVENTURE);
            PlayerData.setInBattle(player, true);
            game.getBattleBossBar().addPlayer(player);
        }
    }

    private Comparator<Player> sortPlayers() {
        return (p1, p2) -> Integer.compare(
                PlayerData.getHp(p2),
                PlayerData.getHp(p1)
        );
    }
}
