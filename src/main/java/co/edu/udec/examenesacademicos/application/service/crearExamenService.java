package co.edu.udec.examenesacademicos.application.service;

import co.edu.udec.examenesacademicos.application.port.in.crearExamenUseCase;
import co.edu.udec.examenesacademicos.application.port.out.ExamenPort;
import co.edu.udec.examenesacademicos.application.port.out.relacionExamTemaPort;
import co.edu.udec.examenesacademicos.domain.model.Examen;

public class crearExamenService implements crearExamenUseCase {
    private final ExamenPort examenPort;
    private final relacionExamTemaPort relacionPort;

    public crearExamenService(ExamenPort examenPort, relacionExamTemaPort relacionPort) {
        this.examenPort = examenPort;
        this.relacionPort = relacionPort;
    }

    @Override
    public int crearExamen(Examen examen) {

        int idExamen = examenPort.guardarExamen(examen);

        if (examen.getTemas() != null) {
            for (Integer idTema : examen.getTemas()) {
                relacionPort.guardarRelacion(idExamen, idTema);
            }
        }

        return idExamen;
    }
}
