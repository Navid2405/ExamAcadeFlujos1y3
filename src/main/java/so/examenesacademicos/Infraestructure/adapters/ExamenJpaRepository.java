/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import org.springframework.data.jpa.repository.JpaRepository;
import so.examenesacademicos.Infraestructure.entity.ExamenEntity;

/**
 *
 * @author navid
 */
public interface ExamenJpaRepository extends JpaRepository<ExamenEntity, Long> {
    
}
