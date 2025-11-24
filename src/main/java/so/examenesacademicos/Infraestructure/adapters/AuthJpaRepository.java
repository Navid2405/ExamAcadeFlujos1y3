/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import so.examenesacademicos.Infraestructure.entity.AuthUsuarioEntity;

/**
 *
 * @author navid
 */
@Repository
public interface AuthJpaRepository extends JpaRepository<AuthUsuarioEntity, Integer>{
     AuthUsuarioEntity findByEmail(String email);
    
}
