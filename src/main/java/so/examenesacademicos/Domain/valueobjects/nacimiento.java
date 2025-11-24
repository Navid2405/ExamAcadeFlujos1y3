/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Domain.valueobjects;

import java.util.Date;

/**
 *
 * @author navid
 */
public class nacimiento {
     private Date nacimiento;

    public nacimiento(Date nacimiento) {
        if (nacimiento == null) {
            throw new IllegalArgumentException("debe registrar una fecha de nacimeiento para este registro.");
        }if (nacimiento.after(new Date())) {
            throw new IllegalArgumentException("La fecha de nacimiento es invalida ");

        }
        this.nacimiento = nacimiento;

    }

    public Date getNacimiento() {
        return nacimiento;
    }
}
