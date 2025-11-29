package co.edu.udec.examenesacademicos.application.service;

import co.edu.udec.examenesacademicos.application.port.in.listarExamenesPorAsigUseCase;
import co.edu.udec.examenesacademicos.application.port.out.ExamenPort;
import co.edu.udec.examenesacademicos.application.port.out.buscarAsigPort;
import co.edu.udec.examenesacademicos.domain.model.Examen;

import java.util.List;

public class listarExamenesService implements listarExamenesPorAsigUseCase {
    private final ExamenPort examenPort;
    private final buscarAsigPort buscarAsigPort;

    public listarExamenesService(ExamenPort examenPort, buscarAsigPort buscarAsigPort) {
        this.examenPort = examenPort;
        this.buscarAsigPort = buscarAsigPort;
    }


    @Override
    public List<Examen> listarPorAsignatura(int idAsignatura, int idProfesor) {
        // Validar que el profesor tiene acceso a la asignatura
        if (!buscarAsigPort.validarProfesorEnAsignatura(idProfesor, idAsignatura)) {
            throw new SecurityException("El profesor no está asignado a esta asignatura");
        }

        // Aquí necesitarías implementar un método en ExamenPort para buscar por asignatura
        // Por ahora retornamos una lista vacía como placeholder
        return List.of();
    }
}
