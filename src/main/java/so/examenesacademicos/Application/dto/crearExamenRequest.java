/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package so.examenesacademicos.Application.dto;

import java.util.Date;
import java.util.List;

/**
 *
 * @author navid
 */
public record crearExamenRequest( 
        String tipo,       
    String nombre,
    Date fecha,
    Integer id_curso,
    List<Integer> temasIds,  
    Integer duracion_min,     
    String herramientas,      
    List<DetalleEscritoDto> detallesEscrito,
    List<DetallePracticoDto> detallesPractico) {

}
