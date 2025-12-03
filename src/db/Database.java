package db;

import java.sql.*;

public class Database {

    private static final String DB_URL =
            "jdbc:mysql://127.0.0.1:3306/taskmanager?useSSL=false&serverTimezone=UTC";

    private static final String DB_USER = "root";
    private static final String DB_PASS = "";



    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }


    // Tworzenie tabeli jeśli nie istnieje
    public static void init() {
        String sql = """
        CREATE TABLE IF NOT EXISTS tasks (
            id INTEGER PRIMARY KEY AUTOINCREMENT,
            title TEXT NOT NULL,
            description TEXT,
            is_done BOOLEAN NOT NULL
        );
        """;

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            System.out.println("Baza gotowa.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
