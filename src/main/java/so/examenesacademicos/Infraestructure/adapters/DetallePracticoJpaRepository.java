/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import so.examenesacademicos.Domain.models.DetalleExamenPractico;
import so.examenesacademicos.Infraestructure.entity.DetalleExamenPracticoEntity;

/**
 *
 * @author navid
 */
public interface DetallePracticoJpaRepository extends JpaRepository<DetalleExamenPracticoEntity, Long> {


    
}
