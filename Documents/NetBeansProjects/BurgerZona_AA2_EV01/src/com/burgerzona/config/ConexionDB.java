package com.burgerzona.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de establecer la conexión con la base de datos MySQL.
 * Utiliza JDBC para la comunicación con el gestor de base de datos.
 */
public class ConexionDB {

    // URL de conexión a la base de datos
    private static final String URL =
    "jdbc:mysql://localhost:3306/burger_zona?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";


    // Credenciales de acceso
    private static final String USER = "root";
    private static final String PASSWORD = "Atlas15@36";

    /**
     * Método que obtiene una conexión activa con la base de datos.
     * 
     * @return Connection objeto de conexión
     * @throws SQLException si ocurre un error de conexión
     */
    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("No se encontró el driver de MySQL.", e);
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
