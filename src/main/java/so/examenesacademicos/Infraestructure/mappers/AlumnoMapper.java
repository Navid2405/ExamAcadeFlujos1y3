/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.mappers;

import org.springframework.stereotype.Component;
import so.examenesacademicos.Domain.models.Alumno;
import so.examenesacademicos.Domain.valueobjects.apellido;
import so.examenesacademicos.Domain.valueobjects.email;
import so.examenesacademicos.Domain.valueobjects.nacimiento;
import so.examenesacademicos.Domain.valueobjects.nombre;
import so.examenesacademicos.Domain.valueobjects.telefono;
import so.examenesacademicos.Infraestructure.entity.AlumnoEntity;

/**
 *
 * @author navid
 */
@Component
public class AlumnoMapper {
    public Alumno toDomain(AlumnoEntity e) {
        return new Alumno(
            e.getId_alumno(),
            new nombre(e.getNombre()),
            new apellido(e.getApellido()),
            new nacimiento(e.getFecha_nacimiento()),
            new telefono(e.getTelefono()),
            new email(e.getEmail())
        );
    }

    public AlumnoEntity toEntity(Alumno a) {
        AlumnoEntity e = new AlumnoEntity();
        if (a.getId_alumno() != null) e.setId_alumno(a.getId_alumno());
        e.setNombre(a.getNombre().getNombre());
        e.setApellido(a.getApellido().getApellido());
        e.setFecha_nacimiento(a.getNacimiento().getNacimiento());
        e.setTelefono(a.getTelefono().getTelefono());
        e.setEmail(a.getEmail().getEmail());
        return e;
    }
}
