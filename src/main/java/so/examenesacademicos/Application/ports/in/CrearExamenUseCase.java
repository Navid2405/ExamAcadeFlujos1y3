/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Application.ports.in;

import so.examenesacademicos.Application.dto.crearExamenRequest;
import so.examenesacademicos.Domain.models.Examen;

/**
 *
 * @author navid
 */
public interface CrearExamenUseCase {
    Examen crearExamen(crearExamenRequest request, String emailProfesor); 
}
