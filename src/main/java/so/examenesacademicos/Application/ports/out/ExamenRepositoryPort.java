/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Application.ports.out;

import java.util.Optional;
import so.examenesacademicos.Domain.models.Examen;

/**
 *
 * @author navid
 */
public interface ExamenRepositoryPort {
    Examen guardarExamen(Examen examen);
    Optional<Examen> findById(Long id);
}
