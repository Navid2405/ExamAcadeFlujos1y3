/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import so.examenesacademicos.Infraestructure.entity.ProfesorEntity;

/**
 *
 * @author navid
 */
@Repository
public interface ProfesorJpaRepository extends JpaRepository<ProfesorEntity, Integer>{
     Optional<ProfesorEntity> findByEmail(String email);
}
