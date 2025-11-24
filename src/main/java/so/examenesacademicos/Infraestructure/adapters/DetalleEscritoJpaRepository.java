/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import so.examenesacademicos.Domain.models.DetalleExamenEscrito;
import so.examenesacademicos.Infraestructure.entity.DetalleExamenEscritoEntity;
import so.examenesacademicos.Infraestructure.entity.ExamenEscritoEntity;
import so.examenesacademicos.Infraestructure.entity.ExamenPracticoEntity;

/**
 *
 * @author navid
 */
public interface DetalleEscritoJpaRepository  extends JpaRepository<DetalleExamenEscritoEntity, Long>{
   Optional<ExamenPracticoEntity> findByIdEstudiante(Integer Id);

   
           
}
