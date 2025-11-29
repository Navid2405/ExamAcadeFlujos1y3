package co.edu.udec.examenesacademicos.application.port.out;

import co.edu.udec.examenesacademicos.domain.model.Examen;

public interface ExamenPort {
    int guardarExamen(Examen examen);
}
