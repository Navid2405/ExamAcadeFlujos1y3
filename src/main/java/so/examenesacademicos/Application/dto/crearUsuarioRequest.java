/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package so.examenesacademicos.Application.dto;

import java.util.Date;

/**
 *
 * @author navid
 */
public record crearUsuarioRequest(
    String rol,
    String nombre,
    String apellido,
    String email,
    String telefono,
    Date fecha_nacimiento){ }
