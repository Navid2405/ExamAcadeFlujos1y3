/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import jakarta.transaction.Transactional;
import java.util.ArrayList;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import so.examenesacademicos.Application.ports.out.ExamenRepositoryPort;
import so.examenesacademicos.Domain.models.DetalleExamenEscrito;
import so.examenesacademicos.Domain.models.DetalleExamenPractico;
import so.examenesacademicos.Domain.models.Examen;
import so.examenesacademicos.Infraestructure.entity.DetalleExamenEscritoEntity;
import so.examenesacademicos.Infraestructure.entity.DetalleExamenPracticoEntity;
import so.examenesacademicos.Infraestructure.entity.ExamenEntity;
import so.examenesacademicos.Infraestructure.entity.ExamenEscritoEntity;
import so.examenesacademicos.Infraestructure.entity.ExamenPracticoEntity;
import so.examenesacademicos.Infraestructure.mappers.ExamenMapper;

/**
 *
 * @author navid
 */
@Repository
public class ExamenRepositoryAdapter implements ExamenRepositoryPort{
    private final ExamenJpaRepository examenJpa;
    private final ExamenEscritoJpaRepository escritoJpa;
    private final DetalleEscritoJpaRepository detalleEscritoJpa;
    private final ExamenPracticoJpaRepository practicoJpa;
    private final DetallePracticoJpaRepository detallePracticoJpa;
    private final ExamenMapper mapper;

    public ExamenRepositoryAdapter(ExamenJpaRepository examenJpa,
                                   ExamenEscritoJpaRepository escritoJpa,
                                   DetalleEscritoJpaRepository detalleEscritoJpa,
                                   ExamenPracticoJpaRepository practicoJpa,
                                   DetallePracticoJpaRepository detallePracticoJpa,
                                   ExamenMapper mapper) {
        this.examenJpa = examenJpa;
        this.escritoJpa = escritoJpa;
        this.detalleEscritoJpa = detalleEscritoJpa;
        this.practicoJpa = practicoJpa;
        this.detallePracticoJpa = detallePracticoJpa;
        this.mapper = mapper;
    }

    @Override
    @Transactional
    public Examen guardarExamen(Examen examen) {
        ExamenEntity e = mapper.toEntity(examen);
        ExamenEntity saved = examenJpa.save(e);


        if ("ESCRITO".equalsIgnoreCase(examen.getTipo()) && examen.getExamenEscrito() != null) {
            ExamenEscritoEntity ee = new ExamenEscritoEntity();
            ee.setId_examen(examen.getId_examen());
            ee.setDuracion_min(examen.getExamenEscrito().getDuracion_min());
           
            ExamenEscritoEntity savedExamenEscrito = escritoJpa.save(ee);

            if (examen.getExamenEscrito().getDetalles() != null) {
                for (DetalleExamenEscrito d : examen.getExamenEscrito().getDetalles()) {
                    DetalleExamenEscritoEntity de = new DetalleExamenEscritoEntity();
                    de.setId_examen_escrito(savedExamenEscrito.getId_examen_escrito());
                    de.setTipo_pregunta(d.getTipo_pregunta());
                    de.setCantidad_preguntas(d.getCantidad_preguntas());
                    de.setPuntaje_total(d.getPuntaje_total());
                    detalleEscritoJpa.save(de);
                }
            }
        }

        
        if ("PRACTICO".equalsIgnoreCase(examen.getTipo()) && examen.getExamenPractico() != null) {
            ExamenPracticoEntity ep = new ExamenPracticoEntity();
            ep.setId(saved.getId_examen());
            ep.setHerramientas(examen.getExamenPractico().getHerramientas());
            ExamenPracticoEntity savedEp = practicoJpa.save(ep);

            if (examen.getExamenPractico().getDetalles() != null) {
                for (DetalleExamenPractico d : examen.getExamenPractico().getDetalles()) {
                    DetalleExamenPracticoEntity dp = new DetalleExamenPracticoEntity();
                    dp.setExamenPracticoId(savedEp.getId());
                    dp.setComponente(d.getComponente());
                    dp.setPeso(d.getPeso());
                    dp.setObservacion(d.getObservacion());
                    detallePracticoJpa.save(dp);
                }
            }
        }

        
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Examen> findById(Long id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
