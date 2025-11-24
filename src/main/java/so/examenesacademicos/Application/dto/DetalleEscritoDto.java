/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package so.examenesacademicos.Application.dto;

/**
 *
 * @author navid
 */
public record DetalleEscritoDto(String tipo_pregunta,
    Integer cantidad_preguntas,
    java.math.BigDecimal puntaje_total) {

}
