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
public class ExamenEscrito {
    private Long id_examen_escrito;
    private Integer duracion_min;
    private List<DetalleExamenEscrito> detalles;

    public ExamenEscrito(Long id_examen_escrito, Integer duracion_min, List<DetalleExamenEscrito> detalles) {
        this.id_examen_escrito = id_examen_escrito;
        this.duracion_min = duracion_min;
        this.detalles = detalles;
    }

    public Long getId_examen_escrito() {
        return id_examen_escrito;
    }

    public void setId_examen_escrito(Long id_examen_escrito) {
        this.id_examen_escrito = id_examen_escrito;
    }

    public Integer getDuracion_min() {
        return duracion_min;
    }

    public void setDuracion_min(Integer duracion_min) {
        this.duracion_min = duracion_min;
    }

    public List<DetalleExamenEscrito> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleExamenEscrito> detalles) {
        this.detalles = detalles;
    }
    
    
}
