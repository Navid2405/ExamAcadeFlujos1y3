package co.edu.udec.examenesacademicos.application.port.in;

import co.edu.udec.examenesacademicos.domain.model.Examen;

import java.util.List;

public interface listarExamenesPorAsigUseCase {
    List<Examen> listarPorAsignatura(int idAsignatura, int idProfesor);
}
