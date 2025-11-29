package co.edu.udec.examenesacademicos.infrastructure.adapters.output.persistence;

import co.edu.udec.examenesacademicos.application.port.out.buscarAsigPort;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AsignaturaAdapter implements buscarAsigPort {
   private final Conexionbd bd;

    public AsignaturaAdapter(Conexionbd bd) {
        this.bd = bd;
    }


    @Override
    public boolean validarProfesorEnAsignatura(int idProfesor, int idAsignatura) {
        String sql = "SELECT COUNT(*) FROM asignatura_profesor WHERE profesor_id = ? AND asignatura_id = ?";

        try (Connection con = bd.getConexion();
             PreparedStatement s = con.prepareStatement(sql)) {

            s.setInt(1, idProfesor);
            s.setInt(2, idAsignatura);

            ResultSet rs = s.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            return false;

        } catch (Exception e) {
            throw new RuntimeException("Error validando profesor en asignatura: " + e.getMessage());
        }
    }
}
