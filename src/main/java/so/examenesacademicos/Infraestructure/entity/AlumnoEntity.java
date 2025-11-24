/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.entity;

/**
 *
 * @author navid
 */

import jakarta.persistence.*;
import java.util.Date;
@Entity
@Table(name = "Alumno")
public class AlumnoEntity {
    @Id
    @Column(name = "id_alumno")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_alumno;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    @Column(name = "fecha_nacimiento")
    private Date fecha_nacimiento;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "telefono")
    private String telefono;

    public Long getId_alumno(){
        return id_alumno;
    }
    
    public void setId_alumno(Long id){ 
        this.id_alumno = id;
    }
    public String getNombre(){ 
        return nombre;
    }
    public void setNombre(String n){
        this.nombre = n;
    }
    public String getApellido(){ 
        return apellido;
    }
    public void setApellido(String a){ 
        this.apellido = a;
    }
    public Date getFecha_nacimiento(){ 
        return fecha_nacimiento;
    }
    public void setFecha_nacimiento(Date d){
        this.fecha_nacimiento = d;
    }
    public String getEmail(){ 
        return email;
    }
    public void setEmail(String e){ 
        this.email = e;
    }
    public String getTelefono(){ 
        return telefono;
    }
    public void setTelefono(String t){ 
        this.telefono = t;
    }
}
