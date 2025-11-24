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
@Table(name = "detalle_examen_practico")
public class DetalleExamenPracticoEntity {
    
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_examen_practico")
    private Long id_detalle_examen_practico;

    @Column(name = "id_examen_practico")
    private Long examenPracticoId;

    @Column(name = "tema_id")
    private Long temaId;
    
    @Column (name="componente")
    private String componente;

    @Column(name = "peso")
    private BigDecimal peso;

    @Column(name = "observacion")
    private String observacion;

    public Long getId_detalle_examen_practico() {
        return id_detalle_examen_practico;
    }

    public void setId_detalle_examen_practico(Long id_detalle_examen_practico) {
        this.id_detalle_examen_practico = id_detalle_examen_practico;
    }

    public Long getExamenPracticoId() {
        return examenPracticoId;
    }

    public void setExamenPracticoId(Long examenPracticoId) {
        this.examenPracticoId = examenPracticoId;
    }

    public Long getTemaId() {
        return temaId;
    }

    public void setTemaId(Long temaId) {
        this.temaId = temaId;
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

    public String getComponente() {
        return componente;
    }

    public void setComponente(String componente) {
        this.componente = componente;
    }
    
    
}
