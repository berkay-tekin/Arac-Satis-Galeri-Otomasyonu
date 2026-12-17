package org.example.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {

    // Bağlantı bilgileri ortam değişkenlerinden okunur; tanımlı değilse yerel varsayılanlar kullanılır.
    private static final String URL = env("DB_URL", "jdbc:postgresql://localhost:5432/AracSatisDb");
    private static final String USER = env("DB_USER", "postgres");
    private static final String PASSWORD = env("DB_PASSWORD", "");

    private static String env(String key, String fallback) {
        String value = System.getenv(key);
        return (value == null || value.isBlank()) ? fallback : value;
    }

    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("BAŞARILI: Veritabanına bağlandı!");
        } catch (SQLException e) {
            System.out.println("HATA: Bağlantı başarısız!");
            e.printStackTrace();
        }
        return conn;
    }
}