package co.edu.udec.examenesacademicos.application.service;

import co.edu.udec.examenesacademicos.application.port.in.crearAlumnoUseCase;
import co.edu.udec.examenesacademicos.application.port.out.AlumnoPort;
import co.edu.udec.examenesacademicos.domain.model.Alumno;

public class crearAlumnoService implements crearAlumnoUseCase {

    private final AlumnoPort port;


    public crearAlumnoService(AlumnoPort port) {
        this.port = port;
    }

    @Override
    public Alumno crearAlumno(Alumno alumno ){
        if (alumno.getEmail() == null || alumno.getPassword() == null){
            throw new IllegalArgumentException("Email y contraseña vacios, por favor digitar los comapos");
        }
        return port.guardarAlumno(alumno);
    }

}
