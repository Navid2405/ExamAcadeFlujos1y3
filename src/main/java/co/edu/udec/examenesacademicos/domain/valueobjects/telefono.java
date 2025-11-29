/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.examenesacademicos.domain.valueobjects;

/**
 *
 * @author navid
 */
public class telefono {
     private String telefono;

    public telefono(String telefono) {
        if (telefono.length() != 10) {
            throw new IllegalArgumentException("Telefono debe tener 10 digitos");
        }if (telefono.matches("^[a-zA-Z]+$")){
            throw new IllegalArgumentException(("Deben ser solo numeros"));
        }

        this.telefono = telefono;
    }
    public String getTelefono() {
        return telefono;
    }
}
