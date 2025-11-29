package co.edu.udec.examenesacademicos.infrastructure.adapters.output.persistence;

import co.edu.udec.examenesacademicos.application.port.in.loginUseCase;
import co.edu.udec.examenesacademicos.application.port.out.ProfesorPort;
import co.edu.udec.examenesacademicos.domain.model.Profesor;
import co.edu.udec.examenesacademicos.domain.valueobjects.apellido;
import co.edu.udec.examenesacademicos.domain.valueobjects.email;
import co.edu.udec.examenesacademicos.domain.valueobjects.nombre;
import co.edu.udec.examenesacademicos.domain.valueobjects.telefono;

import java.sql.*;

public class ProfesorAdapter implements ProfesorPort {

    private final Conexionbd bd;


    public ProfesorAdapter(Conexionbd bd) {
        this.bd = bd;
    }


    @Override
    public Profesor guardarProfesor(Profesor profesor) {
        String sql = "INSERT INTO profesores (nombre, apellido, email, telefono, id_departamento, password, rol) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = bd.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, profesor.getNombre().getNombre());
            ps.setString(2, profesor.getApellido().getApellido());
            ps.setString(3, profesor.getEmail().getEmail());
            ps.setString(4, profesor.getTelefono().getTelefono());
            ps.setInt(5, profesor.getId_departamento());
            ps.setString(6, profesor.getPassword());
            ps.setString(7, profesor.getRol());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                profesor.setId_profesor(rs.getInt(1));
            }
            return profesor;

        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar profesor: " + e.getMessage(), e);
        }
    }

    @Override
    public Profesor actualizarProfesor(Profesor profesor) {
        String sql = "UPDATE profesores SET nombre=?, apellido=?, email=?, telefono=?, id_departamento=?, password=?, rol=? WHERE id_profesor=?";
        try (Connection conn = bd.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, profesor.getNombre().getNombre());
            ps.setString(2, profesor.getApellido().getApellido());
            ps.setString(3, profesor.getEmail().getEmail());
            ps.setString(4, profesor.getTelefono().getTelefono());
            ps.setInt(5, profesor.getId_departamento());
            ps.setString(6, profesor.getPassword());
            ps.setString(7, profesor.getRol());
            ps.setInt(8, profesor.getId_profesor());

            ps.executeUpdate();
            return profesor;

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar profesor: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminarProfesor(int idProfesor) {
        String sql = "DELETE FROM profesores WHERE id_profesor = ?";
        try (Connection conn = bd.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idProfesor);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar profesor: " + e.getMessage(), e);
        }
    }

    @Override
    public Profesor buscarProfesorPorId(int idProfesor) {
        String sql = "SELECT * FROM profesores WHERE id_profesor = ?";
        try (Connection conn = bd.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idProfesor);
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
            throw new RuntimeException("Error buscar profesor por id: " + e.getMessage(), e);
        }
    }
}
