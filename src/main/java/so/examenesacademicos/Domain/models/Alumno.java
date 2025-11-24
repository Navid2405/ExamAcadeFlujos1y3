/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Domain.models;

import so.examenesacademicos.Domain.valueobjects.apellido;
import so.examenesacademicos.Domain.valueobjects.email;
import so.examenesacademicos.Domain.valueobjects.nacimiento;
import so.examenesacademicos.Domain.valueobjects.nombre;
import so.examenesacademicos.Domain.valueobjects.telefono;

/**
 *
 * @author navid
 */
public class Alumno {
      private Long id_alumno;
    private nombre nombre;
    private apellido apellido;
    private nacimiento nacimiento;
    private telefono telefono;
    private email email;

    public Alumno(Long id_alumno, nombre nombre, apellido apellido, nacimiento nacimiento, telefono telefono, email email) {
        this.id_alumno = id_alumno;
        this.nombre = nombre;
        this.apellido = apellido;
        this.nacimiento = nacimiento;
        this.telefono = telefono;
        this.email = email;
    }

    public email getEmail() {
        return email;
    }

    public void setEmail(email email) {
        this.email = email;
    }

    public telefono getTelefono() {
        return telefono;
    }

    public void setTelefono(telefono telefono) {
        this.telefono = telefono;
    }

    public nacimiento getNacimiento() {
        return nacimiento;
    }

    public void setNacimiento(nacimiento nacimiento) {
        this.nacimiento = nacimiento;
    }

    public apellido getApellido() {
        return apellido;
    }

    public void setApellido(apellido apellido) {
        this.apellido = apellido;
    }

    public nombre getNombre() {
        return nombre;
    }

    public void setNombre(nombre nombre) {
        this.nombre = nombre;
    }

    public Long getId_alumno() {
        return id_alumno;
    }

    public void setId_alumno(Long id_alumno) {
        this.id_alumno = id_alumno;
    }
}
