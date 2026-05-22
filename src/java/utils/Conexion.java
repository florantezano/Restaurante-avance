package utils;

import config.DatabaseConfig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexión JDBC a MySQL (Java Web tradicional, sin Spring).
 */
public class Conexion {

    static {
        try {
            Class.forName(DatabaseConfig.DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: No se encontró el driver MySQL.");
            System.err.println("Verifique mysql-connector-j-8.3.0.jar en web/WEB-INF/lib");
            e.printStackTrace();
        }
    }

    private Conexion() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                DatabaseConfig.URL, DatabaseConfig.USER, DatabaseConfig.PASS);
    }
}
