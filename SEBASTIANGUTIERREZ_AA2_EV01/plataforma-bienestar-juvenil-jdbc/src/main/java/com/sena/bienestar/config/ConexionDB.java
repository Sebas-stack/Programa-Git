package com.sena.bienestar.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de gestionar la conexion JDBC hacia la base de datos MySQL
 * de la Plataforma de Monitoreo de Bienestar Juvenil.
 *
 * Estandares aplicados:
 * - Paquete en minusculas (com.sena.bienestar.config)
 * - Clase en PascalCase (ConexionDB)
 * - Constantes en UPPER_SNAKE_CASE
 * - Metodos y variables en camelCase
 *
 * @author Sebastian Gutierrez - Ficha 3336215
 */
public class ConexionDB {

    private static final String URL_CONEXION = "jdbc:mysql://localhost:3306/bienestar_juvenil_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO_DB = "root";
    private static final String CONTRASENA_DB = "";

    private ConexionDB() {
        // Constructor privado para evitar instanciacion directa
    }

    /**
     * Establece y retorna una conexion activa con el motor MySQL mediante JDBC.
     *
     * @return objeto Connection activo
     * @throws SQLException si ocurre un error al conectar con la base de datos
     */
    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL_CONEXION, USUARIO_DB, CONTRASENA_DB);
        } catch (ClassNotFoundException ex) {
            throw new SQLException("No se encontro el driver JDBC de MySQL en el classpath.", ex);
        }
    }
}
