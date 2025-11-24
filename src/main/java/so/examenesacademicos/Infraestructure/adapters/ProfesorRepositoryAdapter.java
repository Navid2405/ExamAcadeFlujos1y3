/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import java.util.Optional;
import org.springframework.stereotype.Repository;
import so.examenesacademicos.Application.ports.out.ProfesorRepositoryPort;
import so.examenesacademicos.Domain.models.profesor;
import so.examenesacademicos.Infraestructure.mappers.ProfesorMapper;

/**
 *
 * @author navid
 */
@Repository
public class ProfesorRepositoryAdapter implements ProfesorRepositoryPort {
    
    private final ProfesorJpaRepository jpa;
    private final ProfesorMapper mapper;

    public ProfesorRepositoryAdapter(ProfesorJpaRepository jpa, ProfesorMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public profesor guardarProfesor(profesor p) {
        var entity = mapper.toEntity(p);
        var saved = jpa.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<profesor> findByEmail(String email) {
        return jpa.findByEmail(email).map(mapper::toDomain);
    }
}
