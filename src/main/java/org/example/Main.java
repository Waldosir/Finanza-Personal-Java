package org.example;

import DAO.GastoDAO;
import DB.postgres.PostgresGastoDAO;
import io.github.cdimascio.dotenv.Dotenv;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    private static final Dotenv dotenv = Dotenv.load();
    private static final String Name_DB_for_URL = dotenv.get("POSTGRES_DB");
    private static final String BD_URL = dotenv.get("DB_URL")+Name_DB_for_URL;
    private static final String BD_USER = dotenv.get("DB_USER");
    private static final String BD_PASSWORD = dotenv.get("DB_PASSWORD");

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(BD_URL, BD_USER, BD_PASSWORD)) {
            System.out.println("✅ Conexión a PostgreSQL exitosa!");
            GastoDAO dao = new PostgresGastoDAO(conn);
            Menu.inicio(dao);
        } catch (SQLException e) {
            System.err.println("❌ Error en la base de datos: " + e.getMessage());
            e.printStackTrace();
        }
    }

}