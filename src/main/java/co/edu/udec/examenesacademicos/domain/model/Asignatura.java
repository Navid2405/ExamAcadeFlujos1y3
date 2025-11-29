package co.edu.udec.examenesacademicos.domain.model;

import java.util.List;

public class Asignatura {
    private Integer idAsignatura;
    private Integer idProfesor;
    private String nombreAsignatura;
    private Integer creditos;
    private String descripcionAsignatura;
    private String anioAcademico;
    private String semestre;
    private String horario;
    private List<Tema> temas;
    //private List<ProfesorAsignatura> profesoresAsignados;


    public Asignatura() {
    }

    public Asignatura( Integer  idProfesor, String nombreAsignatura,
                      Integer creditos, String descripcionAsignatura,
                      String anioAcademico, String semestre, String horario) {
        this.idProfesor = idProfesor;
        this.nombreAsignatura = nombreAsignatura;
        this.creditos = creditos;
        this.descripcionAsignatura = descripcionAsignatura;
        this.anioAcademico = anioAcademico;
        this.semestre = semestre;
        this.horario = horario;
    }

    public Asignatura(Integer idAsignatura,  Integer idProfesor, String nombreAsignatura,
                      Integer creditos, String descripcionAsignatura,
                      String anioAcademico, String semestre, String horario,
                      List<Tema> temas) {
        this.idAsignatura = idAsignatura;
        this.idProfesor = idProfesor;
        this.nombreAsignatura = nombreAsignatura;
        this.creditos = creditos;
        this.descripcionAsignatura = descripcionAsignatura;
        this.anioAcademico = anioAcademico;
        this.semestre = semestre;
        this.horario = horario;
        this.temas = temas;
        
    }


    public Integer getIdAsignatura() {
        return idAsignatura;
    }

    public void setIdAsignatura(Integer idAsignatura) {
        this.idAsignatura = idAsignatura;
    }

    public Integer getIdProfesor() {
        return idProfesor;
    }

    public void setIdProfesor(Integer idProfesor) {
        this.idProfesor = idProfesor;
    }

    public String getNombreAsignatura() {
        return nombreAsignatura;
    }

    public void setNombreAsignatura(String nombreAsignatura) {
        this.nombreAsignatura = nombreAsignatura;
    }

    public Integer getCreditos() {
        return creditos;
    }

    public void setCreditos(Integer creditos) {
        this.creditos = creditos;
    }

    public String getDescripcionAsignatura() {
        return descripcionAsignatura;
    }

    public void setDescripcionAsignatura(String descripcionAsignatura) {
        this.descripcionAsignatura = descripcionAsignatura;
    }

    public String getAnioAcademico() {
        return anioAcademico;
    }

    public void setAnioAcademico(String anioAcademico) {
        this.anioAcademico = anioAcademico;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public List<Tema> getTemas() {
        return temas;
    }

    public void setTemas(List<Tema> temas) {
        this.temas = temas;
    }

//    public List<ProfesorAsignatura> getProfesoresAsignados() {
   //     return profesoresAsignados;
    //}

    //public void setProfesoresAsignados(List<ProfesorAsignatura> profesoresAsignados) {
      //  this.profesoresAsignados = profesoresAsignados;
    //}

    @Override
    public String toString() {
        return "Asignatura{" +
                "idAsignatura=" + idAsignatura +
                ", idProfesor=" + idProfesor +
                ", nombreAsignatura='" + nombreAsignatura + '\'' +
                ", creditos=" + creditos +
                ", descripcionAsignatura='" + descripcionAsignatura + '\'' +
                ", anioAcademico='" + anioAcademico + '\'' +
                ", semestre='" + semestre + '\'' +
                ", horario='" + horario + '\'' +
                ", temas=" + (temas != null ? temas.size() : 0) +
                '}';
    }
}
