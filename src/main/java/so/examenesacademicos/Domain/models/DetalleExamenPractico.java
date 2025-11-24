/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Domain.models;

import java.math.BigDecimal;

/**
 *
 * @author navid
 */
public class DetalleExamenPractico {
    private Long id_detalle_practico;
    private String componente;
    private BigDecimal peso;
    private String observacion;

    public DetalleExamenPractico(Long id_detalle_practico, String componente, BigDecimal peso, String observacion) {
        this.id_detalle_practico = id_detalle_practico;
        this.componente = componente;
        this.peso = peso;
        this.observacion = observacion;
    }

    public Long getId_detalle_practico() {
        return id_detalle_practico;
    }

    public void setId_detalle_practico(Long id_detalle_practico) {
        this.id_detalle_practico = id_detalle_practico;
    }

    public String getComponente() {
        return componente;
    }

    public void setComponente(String componente) {
        this.componente = componente;
    }

    public BigDecimal getPeso() {
        return peso;
    }

    public void setPeso(BigDecimal peso) {
        this.peso = peso;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    
}
