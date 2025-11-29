package co.edu.udec.examenesacademicos.application.service;

import co.edu.udec.examenesacademicos.application.port.in.crearProfesorUseCase;
import co.edu.udec.examenesacademicos.application.port.out.ProfesorPort;
import co.edu.udec.examenesacademicos.domain.model.Profesor;

public class crearProfesorService implements crearProfesorUseCase {

    private final ProfesorPort port;

    public crearProfesorService(ProfesorPort port) {
        this.port = port;
    }

    @Override
    public Profesor crearProfesor(Profesor profesor) {
        if (profesor.getEmail() == null || profesor.getPassword() == null) {
            throw new IllegalArgumentException("Email o contraseña vacio, por favor digite los campows");

        }
        return port.guardarProfesor(profesor);

    }
}
