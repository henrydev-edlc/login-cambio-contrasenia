/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author enriq
 */
public class Conexion2 {

    private final String url = "jdbc:mysql://localhost:33065/mysql";
    private final String usuario = "root"; // Usuario de la base de datos
    private final String contraseña = ""; // Contraseña (deja en blanco si no usas una)

    public Connection establecerConexion() {
        Connection conexion = null;
        try {
            // Paso 1: Cargar el driver (puedes usar Class.forName o DriverManager.registerDriver)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Paso 2: Establecer la conexión
            conexion = DriverManager.getConnection(url, usuario, contraseña);
            //System.out.println("Conexión exitosa");
        } catch (ClassNotFoundException e) {
            System.err.println("Error al cargar el driver: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Error al establecer la conexión: " + e.getMessage());
        }
        return conexion;
    }

}
