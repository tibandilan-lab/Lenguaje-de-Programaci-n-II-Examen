package universidad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class EstudianteDAO {

    public ArrayList<Estudiante> listar() {

        ArrayList<Estudiante> lista = new ArrayList<>();

        String sql = "SELECT * FROM estudiantes";

        try {

            try (Connection conexion = ConexionBD.conectar(); Statement statement = conexion.createStatement(); ResultSet resultado = statement.executeQuery(sql)) {
                
                
                while (resultado.next()) {
                    
                    Estudiante estudiante = new Estudiante();
                    
                    estudiante.setId(resultado.getInt("id"));
                    estudiante.setNombre(resultado.getString("nombre"));
                    estudiante.setApellido(resultado.getString("apellido"));
                    estudiante.setEdad(resultado.getInt("edad"));
                    estudiante.setCarrera(resultado.getString("carrera"));
                    estudiante.setPromedio(resultado.getDouble("promedio"));
                    
                    lista.add(estudiante);
                }
                
            }

        } catch (SQLException e) {

            System.out.println("Error al listar: " + e.getMessage());
        }

        return lista;
    }

    public Estudiante buscar(int id) {

        Estudiante estudiante = null;

        String sql = "SELECT * FROM estudiantes WHERE id = ?";

        try {

            try (Connection conexion = ConexionBD.conectar(); PreparedStatement statement = conexion.prepareStatement(sql)) {
                
                statement.setInt(1, id);
                
                try (ResultSet resultado = statement.executeQuery()) {
                    if (resultado.next()) {
                        
                        estudiante = new Estudiante();
                        
                        estudiante.setId(resultado.getInt("id"));
                        estudiante.setNombre(resultado.getString("nombre"));
                        estudiante.setApellido(resultado.getString("apellido"));
                        estudiante.setEdad(resultado.getInt("edad"));
                        estudiante.setCarrera(resultado.getString("carrera"));
                        estudiante.setPromedio(resultado.getDouble("promedio"));
                    }
                }
            }

        } catch (SQLException e) {

            System.out.println("Error al buscar: " + e.getMessage());
        }

        return estudiante;
    }
}