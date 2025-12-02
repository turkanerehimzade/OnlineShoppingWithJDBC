package az.project.onlineshoppingprojectwithjdbc.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    private static final String URL =
            "jdbc:oracle:thin:@localhost:1522/orclpdb";

    private static final String USER = "shop_user";
    private static final String PASSWORD = "Shop_12345";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
