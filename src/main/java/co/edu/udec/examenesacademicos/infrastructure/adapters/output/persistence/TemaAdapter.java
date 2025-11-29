package co.edu.udec.examenesacademicos.infrastructure.adapters.output.persistence;

import co.edu.udec.examenesacademicos.application.port.out.buscarTemaPorAsigPort;
import co.edu.udec.examenesacademicos.domain.model.Tema;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class TemaAdapter implements buscarTemaPorAsigPort {

    private final  Conexionbd bd;

    public TemaAdapter(Conexionbd bd) {
        this.bd = bd;
    }

    @Override
    public List<Tema> buscarPorAsignatura(int idAsignatura) {
        String sql = "SELECT * FROM tema WHERE asignatura_id = ?";
        List<Tema> temas = new ArrayList<>();

        try (Connection con = bd.getConexion();
             PreparedStatement s = con.prepareStatement(sql)) {

            s.setInt(1, idAsignatura);
            ResultSet rs = s.executeQuery();

            while (rs.next()) {
                Tema tema = new Tema(
                        rs.getInt("id_tema"),
                        rs.getInt("asignatura_id"),
                        rs.getString("nombre_tema"),
                        rs.getString("descripcion_tema"),
                        rs.getString("recursos"),
                        rs.getString("nivel_dificultad")
                );
                temas.add(tema);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error buscando temas por asignatura: " + e.getMessage());
        }

        return temas;
    }
}
