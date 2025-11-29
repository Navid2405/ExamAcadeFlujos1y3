package co.edu.udec.examenesacademicos.domain.model;

import java.time.LocalDate;
import java.util.List;

public class Examen {
    private int idExamen;
    private int idProfesor;
    private int idAsignatura;
    private TipoExam tipo;
    private int ponderacionEscrito;
    private int ponderacionPractico;
    private LocalDate fechaCreacion;
    private List<Integer> temas;


    public Examen(int idEvaluacion, int idProfesor, int idAsignatura, TipoExam tipo,
                      int ponderacionEscrito, int ponderacionPractico,
                      LocalDate fechaCreacion, List<Integer> temas) {
        this.idExamen = idEvaluacion;
        this.idProfesor = idProfesor;
        this.idAsignatura = idAsignatura;
        this.tipo = tipo;
        this.ponderacionEscrito = ponderacionEscrito;
        this.ponderacionPractico = ponderacionPractico;
        this.fechaCreacion = fechaCreacion;
        this.temas = temas;
    }

    // Constructor para crear (sin id ni ponderaciones)
    public Examen(int idProfesor, int idAsignatura, TipoExam tipo, LocalDate fechaCreacion, List<Integer> temas) {
        this(0, idProfesor, idAsignatura, tipo, 0, 0, fechaCreacion, temas);
    }

    // Getters & setters
    public int getidExamen() { return idExamen; }
    public void setIdEvaluacion(int idEvaluacion) { this.idExamen = idExamen; }
    public int getIdProfesor() { return idProfesor; }
    public int getIdAsignatura() { return idAsignatura; }
    public TipoExam getTipo() { return tipo; }
    public int ponderacionEscrito() { return ponderacionEscrito; }
    public void setPonderacionContenido(int ponderacionEscrito) { this.ponderacionEscrito = ponderacionEscrito; }
    public int ponderacionPractico() { return ponderacionPractico; }
    public void setponderacionPractico(int ponderacionPractico) { this.ponderacionPractico = ponderacionPractico; }
    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public List<Integer> getTemas() { return temas; }
}
