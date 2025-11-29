/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.examenesacademicos.domain.valueobjects;

import java.time.LocalDate;
import java.util.Date;

/**
 *
 * @author navid
 */
public class nacimiento {
     private LocalDate nacimiento;

    public nacimiento(LocalDate nacimiento) {
        if (nacimiento == null) {
            throw new IllegalArgumentException("debe registrar una fecha de nacimeiento para este registro.");
        }if (nacimiento.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento es invalida ");

        }
        this.nacimiento = nacimiento;

    }

    public LocalDate getNacimiento() {
        return nacimiento;
    }
}
