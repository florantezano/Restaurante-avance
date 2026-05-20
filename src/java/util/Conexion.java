package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexión JDBC a MySQL.
 * Ajusta USER y PASS según tu instalación de MySQL.
 */
public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/restaurante?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "root123";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: No se encontró el driver MySQL.");
            System.err.println("Verifique que mysql-connector-j-8.3.0.jar esté en web/WEB-INF/lib");
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
