package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "postgres";
    private static final String PASSWORD = "A123456*";

    // Bloc static : se lance UNE SEULE FOIS au démarrage de l'application
    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ Impossible de charger le driver PostgreSQL : " + e.getMessage());
        }
    }

    private DatabaseConnection() {}

    // 💡 CORRECTION : On ne stocke plus la connexion, on en crée une nouvelle à chaque appel !
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}