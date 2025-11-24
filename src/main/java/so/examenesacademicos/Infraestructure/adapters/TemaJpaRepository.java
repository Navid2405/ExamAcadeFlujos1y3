/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import so.examenesacademicos.Infraestructure.entity.TemaEntity;

/**
 *
 * @author navid
 */
@Repository
public interface TemaJpaRepository extends JpaRepository<TemaEntity, Integer>{
       @Query("SELECT CASE WHEN COUNT(t) > 0 THEN true ELSE false END " +
           "FROM TemaEntity t WHERE t.id = :idTema AND t.asignatura.id = :idAsignatura")
    boolean existeTemaEnAsignatura(@Param("idTema") Integer idTema,
                                   @Param("idAsignatura") Integer idAsignatura);
}
