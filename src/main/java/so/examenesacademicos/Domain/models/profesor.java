/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Domain.models;

import so.examenesacademicos.Domain.valueobjects.apellido;
import so.examenesacademicos.Domain.valueobjects.email;
import so.examenesacademicos.Domain.valueobjects.nombre;
import so.examenesacademicos.Domain.valueobjects.telefono;

/**
 *
 * @author navid
 */
public class profesor {
     private int id_profesor;
    private nombre nombre;
    private apellido apellido;
    private email email;
    private telefono telfono;
    private int id_departamento;


    public profesor(int id_profesor, nombre nombre, apellido apellido, email email, telefono telfono, int id_departamento) {
        this.id_profesor = id_profesor;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telfono = telfono;
        this.id_departamento = id_departamento;
    }

    public profesor(int id_profesor, nombre nombre, apellido apellido, email email, telefono telfono) {
        this.id_profesor = id_profesor;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.telfono = telfono;
    }

    public int getId_profesor() {
        return id_profesor;
    }

    public void setId_profesor(int id_profesor) {
        this.id_profesor = id_profesor;
    }

    public nombre getNombre() {
        return nombre;
    }

    public void setNombre(nombre nombre) {
        this.nombre = nombre;
    }

    public apellido getApellido() {
        return apellido;
    }

    public void setApellido(apellido apellido) {
        this.apellido = apellido;
    }

    public email getEmail() {
        return email;
    }

    public void setEmail(email email) {
        this.email = email;
    }

    public telefono getTelfono() {
        return telfono;
    }

    public void setTelfono(telefono telfono) {
        this.telfono = telfono;
    }

    public int getId_departamento() {
        return id_departamento;
    }

    public void setId_departamento(int id_departamento) {
        this.id_departamento = id_departamento;
    }
}
