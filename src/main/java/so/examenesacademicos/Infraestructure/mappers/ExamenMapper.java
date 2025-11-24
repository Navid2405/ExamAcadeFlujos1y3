/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.mappers;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;
import so.examenesacademicos.Domain.models.Examen;
import so.examenesacademicos.Domain.models.ExamenEscrito;
import so.examenesacademicos.Domain.models.ExamenPractico;
import so.examenesacademicos.Domain.valueobjects.nombre;
import so.examenesacademicos.Infraestructure.entity.AlumnoEntity;
import so.examenesacademicos.Infraestructure.entity.ExamenEntity;

/**
 *
 * @author navid
 */
@Component
public class ExamenMapper {
        
      
      ExamenEscrito examenEscrito = null;
      ExamenPractico examenPractico = null;
      List<Integer> temasIds = new ArrayList<>();

    public ExamenEntity toEntity(Examen examen) {
         ExamenEntity e = new ExamenEntity();
        if (examen.getId_examen() != null) e.setId_examen(examen.getId_examen());
        e.setFecha(examen.getFecha());
        e.setId_curso(examen.getId_curso());
        e.setNombre(examen.getNombre());
        e.setTipo(examen.getTipo());
        return e; 
    }
    
    public Examen toDomain (ExamenEntity ee){
        nombre nombrevo = new nombre(ee.getNombre());
      return new Examen (ee.getId_examen(),
              ee.getTipo(),
              nombrevo.getNombre(),
              ee.getFecha(),
              ee.getId_curso(),
              examenEscrito,
              examenPractico,
              temasIds);
    }

    
    
}
