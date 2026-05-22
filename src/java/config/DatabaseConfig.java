package config;

/**
 * Parámetros de conexión JDBC a MySQL.
 * Ajusta USER y PASS según tu instalación local.
 */
public final class DatabaseConfig {

    private DatabaseConfig() {
    }

    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL =
            "jdbc:mysql://localhost:3306/restaurante?useSSL=false&serverTimezone=UTC";
    public static final String USER = "root";
    public static final String PASS = "root123";
}
