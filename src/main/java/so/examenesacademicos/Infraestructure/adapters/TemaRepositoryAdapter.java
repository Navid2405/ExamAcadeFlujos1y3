/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import org.springframework.stereotype.Repository;
import so.examenesacademicos.Application.ports.out.TemaRepositoryPort;
import so.examenesacademicos.Infraestructure.adapters.TemaJpaRepository;

/**
 *
 * @author navid
 */
@Repository
public class TemaRepositoryAdapter implements TemaRepositoryPort {
    private final TemaJpaRepository repository;

    public TemaRepositoryAdapter(TemaJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean existeTemaEnAsignatura(Integer idTema, Integer idAsignatura) {
        return repository.existeTemaEnAsignatura(idTema, idAsignatura);
    }
}
