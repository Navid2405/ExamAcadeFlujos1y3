/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import org.springframework.data.jpa.repository.JpaRepository;
import so.examenesacademicos.Domain.models.ExamenEscrito;
import so.examenesacademicos.Infraestructure.entity.ExamenEscritoEntity;

/**
 *
 * @author navid
 */
public interface ExamenEscritoJpaRepository extends JpaRepository<ExamenEscritoEntity, Long>{
     
}
