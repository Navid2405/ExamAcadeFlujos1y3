/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Application.ports.out;

import java.util.Optional;
import so.examenesacademicos.Domain.models.profesor;

/**
 *
 * @author navid
 */
public interface ProfesorRepositoryPort {
    profesor guardarProfesor(profesor profe);
    Optional<profesor> findByEmail (String email);
    
}
