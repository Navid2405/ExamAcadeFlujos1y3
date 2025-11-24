/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import so.examenesacademicos.Infraestructure.entity.CursoEntity;

/**
 *
 * @author navid
 */
@Repository
public interface CursoJpaRepository extends JpaRepository<CursoEntity , Integer >{
     
    @Query("""
           SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END
           FROM ProfesorEntity p
           WHERE p.email = :emailProfesor
           AND p.id_curso = :idCurso
           """)
    boolean pertenece(@Param("emailProfesor") String emailProfesor,
                      @Param("idCurso") Integer idCurso);
}
