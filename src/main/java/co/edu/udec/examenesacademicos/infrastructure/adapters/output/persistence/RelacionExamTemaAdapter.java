package co.edu.udec.examenesacademicos.infrastructure.adapters.output.persistence;

import co.edu.udec.examenesacademicos.application.port.out.relacionExamTemaPort;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RelacionExamTemaAdapter implements relacionExamTemaPort {
    private final Conexionbd bd;

    public RelacionExamTemaAdapter(Conexionbd bd) {
        this.bd = bd;
    }

    @Override
    public void guardarRelacion(int idExamen, int idTema) {
        String sql = "INSERT INTO examen_tema (examen_id, tema_id) VALUES (?, ?)";

        try (Connection con = bd.getConexion();
             PreparedStatement s = con.prepareStatement(sql)) {

            s.setInt(1, idExamen);
            s.setInt(2, idTema);
            s.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException("Error guardando relación examen-tema: " + e.getMessage());
        }
    }
}
