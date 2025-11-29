package co.edu.udec.examenesacademicos.application.port.out;

import co.edu.udec.examenesacademicos.domain.model.Alumno;

public interface AlumnoPort {
    Alumno guardarAlumno(Alumno alumno);
    Alumno actualizarAlumno(Alumno alumno);
    void eliminarAlumno(Long idAlumno);
    Alumno buscarAlumnoPorId(Long idAlumno);
}
