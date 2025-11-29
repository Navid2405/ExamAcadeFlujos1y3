package co.edu.udec.examenesacademicos.application.port.out;

import co.edu.udec.examenesacademicos.domain.model.Alumno;
import co.edu.udec.examenesacademicos.domain.model.Profesor;

public interface buscarPorEmailPort {
    Profesor buscarProfesorPorEmail(String email);
    Alumno buscarAlumnoPorEmail(String email);
}
