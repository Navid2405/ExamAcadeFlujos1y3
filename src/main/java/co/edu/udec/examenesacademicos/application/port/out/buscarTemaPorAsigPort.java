package co.edu.udec.examenesacademicos.application.port.out;

import co.edu.udec.examenesacademicos.domain.model.Tema;

import java.util.List;

public interface buscarTemaPorAsigPort {
    List<Tema> buscarPorAsignatura(int idAsignatura);
}
