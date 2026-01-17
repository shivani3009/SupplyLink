package com.edutech.progressive.config;


import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConnectionManager {
    private static final Properties properties = new Properties();
    private static volatile boolean loaded = false;

    private DatabaseConnectionManager() { }

    private static void loadProperties() {
        if (loaded) return;
        synchronized (DatabaseConnectionManager.class) {
            if (loaded) return;
            try (InputStream in = DatabaseConnectionManager.class
                    .getClassLoader()
                    .getResourceAsStream("application.properties")) {
                if (in == null) {
                    throw new RuntimeException("application.properties not found in classpath");
                }
                properties.load(in);
                String driver = properties.getProperty("db.driver");
                if (driver != null && !driver.isBlank()) {
                    Class.forName(driver);
                }
                loaded = true;
            } catch (IOException e) {
                throw new RuntimeException("Failed to load application.properties", e);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException("DB driver class not found", e);
            }
        }
    }

    public static Connection getConnection() {
        loadProperties();
        try {
            String url = properties.getProperty("db.url");
            String user = properties.getProperty("db.username");
            String pass = properties.getProperty("db.password");
            if (url == null || user == null) {
                throw new RuntimeException("Missing db.url or db.username in application.properties");
            }
            return DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            throw new RuntimeException("Cannot create DB connection", e);
        }
    }
}
