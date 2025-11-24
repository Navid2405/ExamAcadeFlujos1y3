/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Domain.models;

import java.util.Date;
import java.util.List;

/**
 *
 * @author navid
 */
public class Examen {
     private Long id_examen;
    private String tipo; // "ESCRITO"|"PRACTICO"
    private String nombre;
    private Date fecha;
    private Integer id_curso;
    private ExamenEscrito examenEscrito;
    private ExamenPractico examenPractico;
    private List<Integer> temasIds;

    // constructor, getters y setters
    public Examen(Long id_examen, String tipo, String nombre, Date fecha, Integer id_curso,
                  ExamenEscrito examenEscrito, ExamenPractico examenPractico, List<Integer> temasIds) {
        this.id_examen = id_examen;
        this.tipo = tipo;
        this.nombre = nombre;
        this.fecha = fecha;
        this.id_curso = id_curso;
        this.examenEscrito = examenEscrito;
        this.examenPractico = examenPractico;
        this.temasIds = temasIds;
    }

    public Long getId_examen() {
        return id_examen;
    }

    public void setId_examen(Long id_examen) {
        this.id_examen = id_examen;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Integer getId_curso() {
        return id_curso;
    }

    public void setId_curso(Integer id_curso) {
        this.id_curso = id_curso;
    }

    public ExamenEscrito getExamenEscrito() {
        return examenEscrito;
    }

    public void setExamenEscrito(ExamenEscrito examenEscrito) {
        this.examenEscrito = examenEscrito;
    }

    public ExamenPractico getExamenPractico() {
        return examenPractico;
    }

    public void setExamenPractico(ExamenPractico examenPractico) {
        this.examenPractico = examenPractico;
    }

    public List<Integer> getTemasIds() {
        return temasIds;
    }

    public void setTemasIds(List<Integer> temasIds) {
        this.temasIds = temasIds;
    }
    
    
    
}
