/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Domain.models;

import java.util.List;

/**
 *
 * @author navid
 */
public class ExamenPractico {
    private Long id_examen_practico;
    private String herramientas;
    private List<DetalleExamenPractico> detalles;

    public ExamenPractico(Long id_examen_practico, String herramientas, List<DetalleExamenPractico> detalles) {
        this.id_examen_practico = id_examen_practico;
        this.herramientas = herramientas;
        this.detalles = detalles;
    }

    public Long getId_examen_practico() {
        return id_examen_practico;
    }

    public void setId_examen_practico(Long id_examen_practico) {
        this.id_examen_practico = id_examen_practico;
    }

    public String getHerramientas() {
        return herramientas;
    }

    public void setHerramientas(String herramientas) {
        this.herramientas = herramientas;
    }

    public List<DetalleExamenPractico> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleExamenPractico> detalles) {
        this.detalles = detalles;
    }
    
    
}
