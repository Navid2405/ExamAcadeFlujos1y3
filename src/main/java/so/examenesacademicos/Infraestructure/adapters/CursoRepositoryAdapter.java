/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import org.springframework.stereotype.Repository;
import so.examenesacademicos.Application.ports.out.CursoRepositoryPort;

/**
 *
 * @author navid
 */
@Repository
public class CursoRepositoryAdapter implements CursoRepositoryPort {
    
    private final CursoJpaRepository repository;

    public CursoRepositoryAdapter(CursoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean profesorPerteneceAlCurso(String emailProfesor, Integer idCurso) {
        return repository.pertenece(emailProfesor, idCurso);
    }
    
}
