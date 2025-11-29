package co.edu.udec.examenesacademicos.application.port.out;

import co.edu.udec.examenesacademicos.domain.model.Profesor;

public interface ProfesorPort {
    Profesor guardarProfesor(Profesor profesor);
    Profesor actualizarProfesor(Profesor profesor);
    void eliminarProfesor(int idProfesor);
    Profesor buscarProfesorPorId(int idProfesor);
}
