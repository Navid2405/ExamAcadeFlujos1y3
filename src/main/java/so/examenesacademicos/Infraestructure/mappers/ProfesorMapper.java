/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.mappers;

import org.springframework.stereotype.Component;
import so.examenesacademicos.Domain.models.profesor;
import so.examenesacademicos.Domain.valueobjects.apellido;
import so.examenesacademicos.Domain.valueobjects.email;
import so.examenesacademicos.Domain.valueobjects.nombre;
import so.examenesacademicos.Domain.valueobjects.telefono;
import so.examenesacademicos.Infraestructure.entity.ProfesorEntity;

/**
 *
 * @author navid
 */
@Component
public class ProfesorMapper {
     public profesor toDomain(ProfesorEntity e) {
        return new profesor(
                e.getId_profesor(),
                new nombre(e.getNombre()),
                new apellido(e.getApellido()),
                new email(e.getEmail()),
                new telefono(e.getTelefono()),
                e.getId_departamento_academico()
        );
    }

    public ProfesorEntity toEntity(profesor p) {
        ProfesorEntity e = new ProfesorEntity();
        e.setId_profesor(p.getId_profesor());
        e.setNombre(p.getNombre().getNombre());
        e.setApellido(p.getApellido().getApellido());
        e.setEmail(p.getEmail().getEmail());
        e.setTelefono(p.getTelfono().getTelefono());
        e.setId_departamento_academico(p.getId_departamento());
        return e;
    }
}
