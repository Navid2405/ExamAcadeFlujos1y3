/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.examenesacademicos.domain.valueobjects;

/**
 *
 * @author navid
 */
public class apellido {
   private String apellido;
    public apellido(String apellido) {
        if (apellido == null || apellido.isBlank()) {
            throw new IllegalArgumentException("apellido requerido");
        } if (apellido.matches("^-?\\d+$")) {
            throw new  IllegalArgumentException("EL apellido no puede contener numeros");
        }
        this.apellido = apellido;
    }

    public String getApellido() { return apellido; } 
}
