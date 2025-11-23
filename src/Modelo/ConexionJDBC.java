package Modelo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class ConexionJDBC {
    //private final String url = "jdbc:mysql://localhost:33065/mybdcomp4b9"; // URL de tu base de datos
    private final String url = "jdbc:mysql://localhost:33065/mybdcomp4x00";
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

    // Ejemplo de uso:
    /*public static void main(String[] args) {
        ConexionJDBC miConexion = new ConexionJDBC();
        Connection con = miConexion.establecerConexion();

        // Aquí puedes realizar operaciones con la conexión (consultas, inserciones, etc.)

        // Paso 7: Cerrar la conexión cuando ya no la necesites
        try {
            if (con != null) {
                con.close();
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }*/
}

