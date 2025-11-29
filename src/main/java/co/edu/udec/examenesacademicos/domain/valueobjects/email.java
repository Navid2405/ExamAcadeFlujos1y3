/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.examenesacademicos.domain.valueobjects;

/**
 *
 * @author navid
 */
public class email {
   private final String email;
    public email(String email) {

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Debe registrarse un email");
        }if (!email.matches("^[A-Za -z0-9+_.-]+@(.+)$")){
            throw new IllegalArgumentException("El email digitado es invalido");
        }

        this.email = email;
    }
    public String getEmail() { return email; } 
}
