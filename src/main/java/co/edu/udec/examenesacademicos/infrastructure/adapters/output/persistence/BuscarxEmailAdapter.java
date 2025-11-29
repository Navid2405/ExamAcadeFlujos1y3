package co.edu.udec.examenesacademicos.infrastructure.adapters.output.persistence;

import co.edu.udec.examenesacademicos.application.port.out.buscarPorEmailPort;
import co.edu.udec.examenesacademicos.domain.model.Alumno;
import co.edu.udec.examenesacademicos.domain.model.Profesor;
import co.edu.udec.examenesacademicos.domain.valueobjects.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BuscarxEmailAdapter implements buscarPorEmailPort {

    private final Conexionbd bd;

    public BuscarxEmailAdapter(Conexionbd bd) {
        this.bd = bd;
    }

    @Override
    public Profesor buscarProfesorPorEmail(String email) {
        String sql = "SELECT * FROM profesores WHERE email = ?";
        try (Connection conn = bd.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return null;

            return new Profesor(
                    rs.getInt("id_profesor"),
                    new nombre(rs.getString("nombre")),
                    new apellido(rs.getString("apellido")),
                    new email(rs.getString("email")),
                    new telefono(rs.getString("telefono")),
                    rs.getInt("id_departamento"),
                    rs.getString("password"),
                    rs.getString("rol")
            );

        } catch (SQLException e) {
            throw new RuntimeException("Error buscando profesor por email: " + e.getMessage(), e);
        }
    }

    @Override
    public Alumno buscarAlumnoPorEmail(String email) {
        String sql = "SELECT * FROM alumnos WHERE email = ?";
        try (Connection conn = bd.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return null;

            return new Alumno(
                    rs.getLong("id_alumno"),
                    new nombre(rs.getString("nombre")),
                    new apellido(rs.getString("apellido")),
                    new nacimiento(rs.getDate("nacimiento").toLocalDate()),
                    new telefono(rs.getString("telefono")),
                    new email(rs.getString("email")),
                    rs.getString("password"),
                    rs.getString("rol")
            );

        } catch (SQLException e) {
            throw new RuntimeException("Error buscando alumno por email: " + e.getMessage(), e);
        }
    }
}
