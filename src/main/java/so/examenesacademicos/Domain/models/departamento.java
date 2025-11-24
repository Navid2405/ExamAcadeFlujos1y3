/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Domain.models;

import so.examenesacademicos.Domain.valueobjects.nombre;

/**
 *
 * @author navid
 */
public class departamento {
    private int id_departamento;
    private nombre nombre;
    private String descripcion;


    public departamento(int id_departamento, nombre nombre, String descripcion) {
        this.id_departamento = id_departamento;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getId_departamento() {
        return id_departamento;
    }

    public void setId_departamento(int id_departamento) {
        this.id_departamento = id_departamento;
    }

    public nombre getNombre() {
        return nombre;
    }

    public void setNombre(nombre nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
