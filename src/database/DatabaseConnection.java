package database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
   private static final String URL = "jdbc:sqlite:cuaca.db"; // otomatis membuat file
   private static Connection conn = null;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(URL);
                System.out.println("SQLite Connected: " + conn);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
