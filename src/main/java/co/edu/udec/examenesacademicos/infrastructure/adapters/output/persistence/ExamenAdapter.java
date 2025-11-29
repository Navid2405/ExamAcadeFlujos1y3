package co.edu.udec.examenesacademicos.infrastructure.adapters.output.persistence;

import co.edu.udec.examenesacademicos.application.port.out.ExamenPort;
import co.edu.udec.examenesacademicos.domain.model.Examen;

import java.sql.*;

public class ExamenAdapter implements ExamenPort {

    private final Conexionbd bd;

    public ExamenAdapter(Conexionbd bd) {
        this.bd = bd;
    }

    @Override
    public int guardarExamen(Examen examen) {

        String sql = "INSERT INTO examen (profesor_id, asignatura_id, tipo, fecha, porc_escrito, porc_practico) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = bd.getConexion();
             PreparedStatement s = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            s.setInt(1, examen.getIdProfesor());
            s.setInt(2, examen.getIdAsignatura());
            s.setString(3, examen.getTipo().toString());
            s.setDate(4, Date.valueOf(examen.getFechaCreacion()));
            s.setDouble(5, examen.ponderacionEscrito());
            s.setDouble(6, examen.ponderacionPractico());

            s.executeUpdate();

            ResultSet rs = s.getGeneratedKeys();
            if (rs.next()) return rs.getInt(1);

            throw new RuntimeException("No se devolvió ID del examen.");

        } catch (SQLException e) {
            throw new RuntimeException("Error guardando examen: " + e.getMessage());
        }
    }
}
