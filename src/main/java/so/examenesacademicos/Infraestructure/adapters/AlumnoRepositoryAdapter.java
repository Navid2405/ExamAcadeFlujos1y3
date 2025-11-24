/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import java.util.Optional;
import org.springframework.stereotype.Repository;
import so.examenesacademicos.Application.ports.out.AlumnoRepositoryPort;
import so.examenesacademicos.Domain.models.Alumno;
import so.examenesacademicos.Infraestructure.mappers.AlumnoMapper;

/**
 *
 * @author navid
 */
@Repository
public class AlumnoRepositoryAdapter implements AlumnoRepositoryPort{
    
    private final AlumnoJpaRepository jpa;
    private final AlumnoMapper mapper;

    public AlumnoRepositoryAdapter(AlumnoJpaRepository jpa, AlumnoMapper mapper) {
        this.jpa = jpa;
        this.mapper = mapper;
    }

    @Override
    public Alumno guardarAlumno(Alumno alumno) {
        var entity = mapper.toEntity(alumno);
        var saved = jpa.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Alumno> findByEmail(String email) {
        return jpa.findByEmail(email).map(mapper::toDomain);
    }
}
