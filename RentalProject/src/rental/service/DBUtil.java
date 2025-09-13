package rental.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBUtil {
    private static final String DB_URL = "jdbc:sqlite:rental.db";

    public static Connection getDBConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(DB_URL);
        createTableIfNotExists(conn);
        return conn;
    }

    private static void createTableIfNotExists(Connection conn) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS properties (" +
                     "propertyId INTEGER PRIMARY KEY, " +
                     "city TEXT NOT NULL, " +
                     "propertyType TEXT, " +
                     "rent REAL)";
        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }
}
