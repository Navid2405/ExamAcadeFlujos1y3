package co.edu.udec.examenesacademicos.infrastructure.adapters.output.persistence;

import co.edu.udec.examenesacademicos.application.port.out.AlumnoPort;
import co.edu.udec.examenesacademicos.domain.model.Alumno;
import co.edu.udec.examenesacademicos.domain.valueobjects.*;

import java.sql.*;

public class AlumnoAdapter  implements AlumnoPort {

    private final Conexionbd bd;

    public AlumnoAdapter(Conexionbd bd) {
        this.bd = bd;
    }

    @Override
    public Alumno guardarAlumno(Alumno alumno) {
        String sql = "INSERT INTO alumnos (nombre, apellido, nacimiento, telefono, email, password, rol) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = bd.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, alumno.getNombre().getNombre());
            ps.setString(2, alumno.getApellido().getApellido());
            // asumo nacimiento.getValor() -> LocalDate
            ps.setDate(3, Date.valueOf(alumno.getNacimiento().getNacimiento()));
            ps.setString(4, alumno.getTelefono().getTelefono());
            ps.setString(5, alumno.getEmail().getEmail());
            ps.setString(6, alumno.getPassword());
            ps.setString(7, alumno.getRol());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                alumno.setId_alumno(rs.getLong(1));
            }
            return alumno;

        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar alumno: " + e.getMessage(), e);
        }
    }

    @Override
    public Alumno actualizarAlumno(Alumno alumno) {
        String sql = "UPDATE alumnos SET nombre=?, apellido=?, nacimiento=?, telefono=?, email=?, password=?, rol=? WHERE id_alumno=?";
        try (Connection conn = bd.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, alumno.getNombre().getNombre());
            ps.setString(2, alumno.getApellido().getApellido());
            ps.setDate(3, Date.valueOf(alumno.getNacimiento().getNacimiento()));
            ps.setString(4, alumno.getTelefono().getTelefono());
            ps.setString(5, alumno.getEmail().getEmail());
            ps.setString(6, alumno.getPassword());
            ps.setString(7, alumno.getRol());
            ps.setLong(8, alumno.getId_alumno());

            ps.executeUpdate();
            return alumno;

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar alumno: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminarAlumno(Long idAlumno) {
        String sql = "DELETE FROM alumnos WHERE id_alumno = ?";
        try (Connection conn = bd.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idAlumno);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar alumno: " + e.getMessage(), e);
        }
    }

    @Override
    public Alumno buscarAlumnoPorId(Long idAlumno) {
        String sql = "SELECT * FROM alumnos WHERE id_alumno = ?";
        try (Connection conn = bd.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idAlumno);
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
            throw new RuntimeException("Error buscar alumno por id: " + e.getMessage(), e);
        }
    }

}
