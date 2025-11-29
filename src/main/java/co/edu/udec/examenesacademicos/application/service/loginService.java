package co.edu.udec.examenesacademicos.application.service;

import co.edu.udec.examenesacademicos.application.port.in.loginUseCase;
import co.edu.udec.examenesacademicos.application.port.out.buscarPorEmailPort;
import co.edu.udec.examenesacademicos.domain.model.Alumno;
import co.edu.udec.examenesacademicos.domain.model.Profesor;

public class loginService implements loginUseCase {

    private final buscarPorEmailPort buscarPorEmailPort;

    public loginService(buscarPorEmailPort buscarPorEmailPort) {
        this.buscarPorEmailPort = buscarPorEmailPort;
    }


    @Override
    public Object login (String email, String password) {
        Profesor profesor = buscarPorEmailPort.buscarProfesorPorEmail(email);
        Alumno alumno = buscarPorEmailPort.buscarAlumnoPorEmail(email);

        if (profesor != null) {
            if (profesor.getPassword() != null && profesor.getPassword().equals(password)) {
                return profesor;
            }else {
                return null;
            }
        }

        if (alumno != null) {
            if (alumno.getPassword().equals(password) && alumno.getPassword() != null) {
                return alumno;
            }else {
                return null;
            }
        }

        return null;
    }
}
