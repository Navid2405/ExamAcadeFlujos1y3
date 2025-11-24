/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import java.util.Optional;
import so.examenesacademicos.Infraestructure.entity.AlumnoEntity;

/**
 *
 * @author navid
 */
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import so.examenesacademicos.Infraestructure.entity.DetalleExamenEscritoEntity;
@Repository
public interface AlumnoJpaRepository extends JpaRepository <AlumnoEntity, Long>{
    Optional<AlumnoEntity> findByEmail(String email);
    
}
