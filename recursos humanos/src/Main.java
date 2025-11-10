import util.Conexion;
import view.FuncionarioForm;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try {
            Connection conn = Conexion.getConexion();
            System.out.println("✅ Conexión exitosa a PostgreSQL");

            // Lanzar la interfaz gráfica
            new FuncionarioForm();

        } catch (SQLException e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        }
    }
}