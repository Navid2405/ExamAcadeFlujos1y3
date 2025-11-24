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
public class DetalleExamenEscrito {
    private Long id_detalle_escrito;
    private String tipo_pregunta;
    private Integer cantidad_preguntas;
    private BigDecimal puntaje_total;

    public DetalleExamenEscrito(Long id_detalle_escrito, String tipo_pregunta, Integer cantidad_preguntas, BigDecimal puntaje_total) {
        this.id_detalle_escrito = id_detalle_escrito;
        this.tipo_pregunta = tipo_pregunta;
        this.cantidad_preguntas = cantidad_preguntas;
        this.puntaje_total = puntaje_total;
    }

    public Long getId_detalle_escrito() {
        return id_detalle_escrito;
    }

    public void setId_detalle_escrito(Long id_detalle_escrito) {
        this.id_detalle_escrito = id_detalle_escrito;
    }

    public String getTipo_pregunta() {
        return tipo_pregunta;
    }

    public void setTipo_pregunta(String tipo_pregunta) {
        this.tipo_pregunta = tipo_pregunta;
    }

    public Integer getCantidad_preguntas() {
        return cantidad_preguntas;
    }

    public void setCantidad_preguntas(Integer cantidad_preguntas) {
        this.cantidad_preguntas = cantidad_preguntas;
    }

    public BigDecimal getPuntaje_total() {
        return puntaje_total;
    }

    public void setPuntaje_total(BigDecimal puntaje_total) {
        this.puntaje_total = puntaje_total;
    }
    
    
}
