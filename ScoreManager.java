import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class ScoreManager {
    public static class ScoreEntry implements Comparable<ScoreEntry> {
        public int score;
        public float distance;
        public int coins;
        public String timeStr;
        public String dateStr;

        public ScoreEntry(int score, float distance, int coins, String timeStr, String dateStr) {
            this.score = score;
            this.distance = distance;
            this.coins = coins;
            this.timeStr = timeStr;
            this.dateStr = dateStr;
        }

        @Override
        public int compareTo(ScoreEntry o) {
            // Descending order of scores
            return Integer.compare(o.score, this.score);
        }
    }

    private int score = 0;
    private float distance = 0.0f;
    private int coinsCollected = 0;
    private float comboMultiplier = 1.0f;
    private int comboCooldown = 0;

    private static final List<ScoreEntry> leaderboard = new ArrayList<>();

    public static File getUserDataDir() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        String home = System.getProperty("user.home", ".");
        File baseDir;
        if (os.contains("mac")) {
            baseDir = new File(home, "Library/Application Support/LaneZero");
        } else if (os.contains("win")) {
            String appData = System.getenv("APPDATA");
            baseDir = (appData != null && !appData.isEmpty())
                ? new File(appData, "LaneZero")
                : new File(home, "AppData/Roaming/LaneZero");
        } else {
            String xdg = System.getenv("XDG_DATA_HOME");
            baseDir = (xdg != null && !xdg.isEmpty())
                ? new File(xdg, "LaneZero")
                : new File(home, ".local/share/LaneZero");
        }
        if (!baseDir.exists()) {
            baseDir.mkdirs();
        }
        return baseDir;
    }

    private static File getUserDataDir_Unused() {
        return getUserDataDir();
    }

    static {
        loadLeaderboard();
    }

    public void update(float playerSpeed) {
        if (playerSpeed > 0) {
            // Earn distance based on speed
            distance += (playerSpeed * 0.05f);
            
            // Score grows over time with speed and multiplier
            score += Math.round(playerSpeed * comboMultiplier * 0.1f);
        }

        // Combo decay
        if (comboCooldown > 0) {
            comboCooldown--;
            if (comboCooldown == 0) {
                comboMultiplier = 1.0f;
            }
        }
    }

    public void triggerNearMiss() {
        comboMultiplier = Math.min(5.0f, comboMultiplier + 0.5f);
        comboCooldown = 150; // 2.5 seconds at 60 FPS
        score += 150 * comboMultiplier;
    }

    public void triggerOvertake() {
        comboMultiplier = Math.min(5.0f, comboMultiplier + 0.2f);
        comboCooldown = 150;
        score += 50 * comboMultiplier;
    }

    public void addScore(int amt) {
        score += amt * comboMultiplier;
    }

    public void addCoins(int count) {
        coinsCollected += count;
    }

    public void reset() {
        score = 0;
        distance = 0.0f;
        coinsCollected = 0;
        comboMultiplier = 1.0f;
        comboCooldown = 0;
    }

    public int getScore() { return score; }
    public float getDistance() { return distance; }
    public int getCoinsCollected() { return coinsCollected; }
    public float getComboMultiplier() { return comboMultiplier; }
    public int getComboCooldown() { return comboCooldown; }

    public static List<ScoreEntry> getLeaderboard() {
        return leaderboard;
    }

    public static int getHighScore() {
        if (leaderboard.isEmpty()) return 0;
        return leaderboard.get(0).score;
    }

    public static void submitScore(int score, float distance, int coins, int playTimeSeconds) {
        int mins = playTimeSeconds / 60;
        int secs = playTimeSeconds % 60;
        String timeStr = String.format("%02d:%02d", mins, secs);
        String dateStr = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());

        ScoreEntry entry = new ScoreEntry(score, distance, coins, timeStr, dateStr);
        leaderboard.add(entry);
        Collections.sort(leaderboard);

        // Keep top 10
        if (leaderboard.size() > 10) {
            leaderboard.subList(10, leaderboard.size()).clear();
        }

        DatabaseManager.insertScore(score, distance, coins, timeStr, dateStr);
    }

    private static void loadLeaderboard() {
        leaderboard.clear();
        leaderboard.addAll(DatabaseManager.loadLeaderboard());
        Collections.sort(leaderboard);
    }
}
