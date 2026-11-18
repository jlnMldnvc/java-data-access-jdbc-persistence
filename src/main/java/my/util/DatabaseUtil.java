package my.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DatabaseUtil {
    private static final String DB_NAME = "java-data-access-jpa-perzistencija";
    private static final String PORT = "3306";
    /*private static final String URL = "jdbc:mysql://localhost:" + PORT + "/" + DB_NAME + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";*/
    //
    /*private static final String USER = "root";
    private static final String PASSWORD = "root";*/
    //
    // Credentials come from environment variables, so no password is stored in the code
    /*private static final String USER = System.getenv().getOrDefault("DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", "root");*/
    //
    private static final String URL =
            "jdbc:mysql://localhost:" + PORT + "/" + DB_NAME
                    + "?useSSL=false"
                    + "&serverTimezone=UTC"
                    + "&allowPublicKeyRetrieval=true";

    private static final Properties properties = loadProperties();

    private static final String USER = System.getenv().getOrDefault("DB_USER", properties.getProperty("DB_USER", "root"));
    private static final String PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", properties.getProperty("DB_PASSWORD", ""));

    //
    private static Properties loadProperties() {
        Properties properties = new Properties();

        try (InputStream input =
                     DatabaseUtil.class
                             .getClassLoader()
                             .getResourceAsStream("db.properties")) {
            if (input == null) {
                System.out.println("db.properties not found. Using environment variables or defaults.");
                return properties;
            }

            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load db.properties.", e);
        }

        return properties;
    }

    //
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}