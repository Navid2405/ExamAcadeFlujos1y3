/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
/**
 *
 * @author navid
 */
@Entity
@Table(name = "detalle_examen_escrito")
public class DetalleExamenEscritoEntity {
     
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_examen_escrito")
    private Long id_detalle_examen_escrito;

    @Column(name = "id_examen_escrito")
    private Long id_examen_escrito;

    @Column(name = "tipo_pregunta")
    private String tipo_pregunta;

    @Column(name = "cantidad_preguntas")
    private Integer cantidad_preguntas;

    @Column(name = "puntaje_total")
    private BigDecimal puntaje_total;
    
    @Column(name="idEstudiante")
    private Integer idEstudiante;

    public Long getId_detalle_examen_escrito() {
        return id_detalle_examen_escrito;
    }

    public void setId_detalle_examen_escrito(Long id_detalle_examen_escrito) {
        this.id_detalle_examen_escrito = id_detalle_examen_escrito;
    }

    public Long getId_examen_escrito() {
        return id_examen_escrito;
    }

    public void setId_examen_escrito(Long id_examen_escrito) {
        this.id_examen_escrito = id_examen_escrito;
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

    public Integer getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(Integer idEstudiante) {
        this.idEstudiante = idEstudiante;
    }
    
    
}
