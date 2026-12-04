package co.edu.sena.proyecto.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Administra la conexión JDBC con la base de datos MySQL.
 * Los datos de conexión se leen del archivo db.properties para no
 * escribir credenciales en el código fuente.
 */
public class Conexion {

    private static final String ARCHIVO_CONFIG = "db.properties";

    private Conexion() {
    }

    /**
     * Abre una nueva conexión con la base de datos.
     *
     * @return conexión activa
     * @throws SQLException si no es posible conectarse
     */
    public static Connection obtenerConexion() throws SQLException {
        Properties config = new Properties();
        try (InputStream entrada = Conexion.class.getClassLoader().getResourceAsStream(ARCHIVO_CONFIG)) {
            if (entrada == null) {
                throw new SQLException("No se encontró el archivo " + ARCHIVO_CONFIG);
            }
            config.load(entrada);
        } catch (IOException e) {
            throw new SQLException("No se pudo leer la configuración: " + e.getMessage(), e);
        }
        return DriverManager.getConnection(
                config.getProperty("db.url"),
                config.getProperty("db.usuario"),
                config.getProperty("db.clave"));
    }
}
