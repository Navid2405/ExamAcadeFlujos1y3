/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 *
 * @author navid
 */
@Entity
@Table(name = "examen_escrito")
public class ExamenEscritoEntity {
    
     @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_examen_escrito")
    private Long id_examen_escrito;

    @Column(name = "id_examen")
    private Long id_examen;

    @Column(name = "duracion_min")
    private Integer duracion_min;

     public ExamenEscritoEntity(Long id_examen, Integer duracion_min) {
        this.id_examen = id_examen;
        this.duracion_min = duracion_min;
    }
     
     public ExamenEscritoEntity(){
         
     }
    public Long getId_examen_escrito() {
        return id_examen_escrito;
    }

    public void setId_examen_escrito(Long id_examen_escrito) {
        this.id_examen_escrito = id_examen_escrito;
    }

    public Long getId_examen() {
        return id_examen;
    }

    public void setId_examen(Long id_examen) {
        this.id_examen = id_examen;
    }

    public Integer getDuracion_min() {
        return duracion_min;
    }

    public void setDuracion_min(Integer duracion_min) {
        this.duracion_min = duracion_min;
    }

    



}
