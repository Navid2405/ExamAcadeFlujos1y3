/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.examenesacademicos.domain.valueobjects;

/**
 *
 * @author navid
 */
public class nombre {
     private String nombre;
    public nombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre requerido");
        } if (nombre.matches("^-?\\d+$")) {
            throw new  IllegalArgumentException("EL nombre no puede contener numeros");
        }
        this.nombre = nombre;
    }

    public String getNombre() { 
        return nombre;
    }
}
