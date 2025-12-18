package me.frodosbeutel.exampleplugin.data;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;

public class PlayerData {
    static NamespacedKey eloKey = key("elo");
    static NamespacedKey inQueueKey = key("in_queue");
    static NamespacedKey clickCooldownKey = key("click_cooldown");

    static NamespacedKey hpKey = key("hp");
    static NamespacedKey goldKey = key("gold");
    static NamespacedKey inBattleKey = key("in_battle");
    static NamespacedKey gameIDKey = key("game_id");

    private static NamespacedKey key(String k) {
        return java.util.Objects.requireNonNull(
                NamespacedKey.fromString("pvptournaments:" + k),
                "Invalid NamespacedKey: " + k
        );
    }

    public static int getElo(Player player) {
        return player.getPersistentDataContainer().getOrDefault(eloKey, PersistentDataType.INTEGER, 1);
    }

    public static void setElo(Player player, int elo) {
        player.getPersistentDataContainer().set(eloKey, PersistentDataType.INTEGER, elo);
    }

    public static boolean getInQueue(Player player) {
        return player.getPersistentDataContainer().getOrDefault(inQueueKey, PersistentDataType.BOOLEAN, true);
    }

    public static void setInQueue(Player player, boolean inQueue) {
        player.getPersistentDataContainer().set(inQueueKey, PersistentDataType.BOOLEAN, inQueue);
    }

    public static int getHp(Player player) {
        return player.getPersistentDataContainer().getOrDefault(hpKey, PersistentDataType.INTEGER, 5);
    }

    public static void setHp(Player player, int hp) {
        player.getPersistentDataContainer().set(hpKey, PersistentDataType.INTEGER, hp);
    }

    public static int getGold(Player player) {
        return player.getPersistentDataContainer().getOrDefault(goldKey, PersistentDataType.INTEGER, 100);
    }

    public static void setGold(Player player, int gold) {
        player.getPersistentDataContainer().set(goldKey, PersistentDataType.INTEGER, gold);
    }

    public static boolean getInBattle(Player player) {
        return player.getPersistentDataContainer().getOrDefault(inBattleKey, PersistentDataType.BOOLEAN, true);
    }

    public static void setInBattle(Player player, boolean inBattle) {
        player.getPersistentDataContainer().set(inBattleKey, PersistentDataType.BOOLEAN, inBattle);
    }

    public static int getGameID(Player player) {
        return player.getPersistentDataContainer().getOrDefault(gameIDKey, PersistentDataType.INTEGER, 0);
    }

    public static void setGameID(Player player, int gameId) {
        player.getPersistentDataContainer().set(gameIDKey, PersistentDataType.INTEGER, gameId);
    }

    public static int getClickCooldown(Player player) {
        return player.getPersistentDataContainer().getOrDefault(clickCooldownKey, PersistentDataType.INTEGER, 0);
    }

    public static void setClickCooldown(Player player, int cooldown) {
        player.getPersistentDataContainer().set(clickCooldownKey, PersistentDataType.INTEGER, cooldown);
    }

    public static boolean getInGame(Player player) {
        return getGameID(player) != 0;
    }
}
