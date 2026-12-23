import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:lanezero.db";
    private static boolean initialized = false;

    public static synchronized void initDatabase() {
        if (initialized) {
            return;
        }
        String createProfileSql = "CREATE TABLE IF NOT EXISTS player_profile ("
                + "id INTEGER PRIMARY KEY, "
                + "coins INTEGER NOT NULL, "
                + "engine_level INTEGER NOT NULL, "
                + "handling_level INTEGER NOT NULL, "
                + "armor_level INTEGER NOT NULL, "
                + "selected_car INTEGER NOT NULL"
                + ")";

        String createLeaderboardSql = "CREATE TABLE IF NOT EXISTS leaderboard ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "score INTEGER NOT NULL, "
                + "distance REAL NOT NULL, "
                + "coins INTEGER NOT NULL, "
                + "time_str TEXT NOT NULL, "
                + "date_str TEXT NOT NULL"
                + ")";

        String insertDefaultProfileSql = "INSERT OR IGNORE INTO player_profile "
                + "(id, coins, engine_level, handling_level, armor_level, selected_car) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            try (PreparedStatement stmt1 = conn.prepareStatement(createProfileSql)) {
                stmt1.executeUpdate();
            }
            try (PreparedStatement stmt2 = conn.prepareStatement(createLeaderboardSql)) {
                stmt2.executeUpdate();
            }
            try (PreparedStatement stmt3 = conn.prepareStatement(insertDefaultProfileSql)) {
                stmt3.setInt(1, 1);
                stmt3.setInt(2, 0);
                stmt3.setInt(3, 1);
                stmt3.setInt(4, 1);
                stmt3.setInt(5, 1);
                stmt3.setInt(6, 0);
                stmt3.executeUpdate();
            }
            initialized = true;
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }

    public static void loadPlayerProfile(Player player) {
        initDatabase();
        String sql = "SELECT coins, engine_level, handling_level, armor_level, selected_car "
                + "FROM player_profile WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, 1);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    player.setCoins(rs.getInt("coins"));
                    player.setEngineLevel(rs.getInt("engine_level"));
                    player.setHandlingLevel(rs.getInt("handling_level"));
                    player.setArmorLevel(rs.getInt("armor_level"));
                    player.setCarSkin(rs.getInt("selected_car"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error loading player profile: " + e.getMessage());
        }
    }

    public static void savePlayerProfile(Player player) {
        initDatabase();
        String sql = "UPDATE player_profile "
                + "SET coins = ?, engine_level = ?, handling_level = ?, armor_level = ?, selected_car = ? "
                + "WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, player.getCoins());
            stmt.setInt(2, player.getEngineLevel());
            stmt.setInt(3, player.getHandlingLevel());
            stmt.setInt(4, player.getArmorLevel());
            stmt.setInt(5, player.getCarSkin());
            stmt.setInt(6, 1);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving player profile: " + e.getMessage());
        }
    }

    public static List<ScoreManager.ScoreEntry> loadLeaderboard() {
        initDatabase();
        List<ScoreManager.ScoreEntry> entries = new ArrayList<>();
        String sql = "SELECT score, distance, coins, time_str, date_str "
                + "FROM leaderboard ORDER BY score DESC LIMIT 10";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                entries.add(new ScoreManager.ScoreEntry(
                        rs.getInt("score"),
                        rs.getFloat("distance"),
                        rs.getInt("coins"),
                        rs.getString("time_str"),
                        rs.getString("date_str")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error loading leaderboard: " + e.getMessage());
        }

        if (entries.isEmpty()) {
            insertScore(10000, 500.0f, 150, "03:45", "2026-01-01 12:00");
            insertScore(5000, 250.0f, 75, "02:10", "2026-01-01 12:00");
            insertScore(2000, 100.0f, 30, "01:05", "2026-01-01 12:00");
            entries.add(new ScoreManager.ScoreEntry(10000, 500.0f, 150, "03:45", "2026-01-01 12:00"));
            entries.add(new ScoreManager.ScoreEntry(5000, 250.0f, 75, "02:10", "2026-01-01 12:00"));
            entries.add(new ScoreManager.ScoreEntry(2000, 100.0f, 30, "01:05", "2026-01-01 12:00"));
        }

        return entries;
    }

    public static void insertScore(int score, float distance, int coins, String timeStr, String dateStr) {
        initDatabase();
        String sql = "INSERT INTO leaderboard (score, distance, coins, time_str, date_str) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, score);
            stmt.setFloat(2, distance);
            stmt.setInt(3, coins);
            stmt.setString(4, timeStr);
            stmt.setString(5, dateStr);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving score: " + e.getMessage());
        }
    }
}
