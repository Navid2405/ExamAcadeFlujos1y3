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
@Table(name = "Profesor")
public class ProfesorEntity {
    @Id
    @Column(name = "id_profesor")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_profesor;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "telefono")
    private String telefono;

    @Column(name = "id_departamento_academico")
    private Integer id_departamento_academico;
    
    @Column (name="id_curso")
    private Integer id_curso;

    // getters & setters
    public Integer getId_profesor(){
        return id_profesor;
    }
    public void setId_profesor(Integer id){ 
        this.id_profesor = id;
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
    public Integer getId_departamento_academico(){ 
        return id_departamento_academico;
    }
    public void setId_departamento_academico(Integer v){ 
        this.id_departamento_academico = v;
    }
    
    
}
