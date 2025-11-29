package co.edu.udec.examenesacademicos.domain.model;

public class Tema {
    private int idTema;
    private int idAsignatura;
    private String nombreTema;
    private String descripcionTema;
    private String recursos;
    private String nivelDificultadTema;

    // Constructoresa
    public Tema() {}

    public Tema(int idTema, int idAsignatura, String nombreTema,
                String descripcionTema, String recursos, String nivelDificultadTema) {
        this.idTema = idTema;
        this.idAsignatura = idAsignatura;
        this.nombreTema = nombreTema;
        this.descripcionTema = descripcionTema;
        this.recursos = recursos;
        this.nivelDificultadTema = nivelDificultadTema;
    }

    // Getters y Setters
    public int getIdTema() {
        return idTema;
    }

    public void setIdTema(int idTema) {
        this.idTema = idTema;
    }

    public int getIdAsignatura() {
        return idAsignatura;
    }

    public void setIdAsignatura(int idAsignatura) {
        this.idAsignatura = idAsignatura;
    }

    public String getNombreTema() {
        return nombreTema;
    }

    public void setNombreTema(String nombreTema) {
        this.nombreTema = nombreTema;
    }

    public String getDescripcionTema() {
        return descripcionTema;
    }

    public void setDescripcionTema(String descripcionTema) {
        this.descripcionTema = descripcionTema;
    }

    public String getRecursos() {
        return recursos;
    }

    public void setRecursos(String recursos) {
        this.recursos = recursos;
    }

    public String getNivelDificultadTema() {
        return nivelDificultadTema;
    }

    public void setNivelDificultadTema(String nivelDificultadTema) {
        this.nivelDificultadTema = nivelDificultadTema;
    }
}
