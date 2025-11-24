/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Application.usecase;

import java.util.Date;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import so.examenesacademicos.Application.dto.crearExamenRequest;
import so.examenesacademicos.Application.ports.in.CrearExamenUseCase;
import so.examenesacademicos.Application.ports.out.CursoRepositoryPort;
import so.examenesacademicos.Application.ports.out.ExamenRepositoryPort;
import so.examenesacademicos.Application.ports.out.TemaRepositoryPort;
import so.examenesacademicos.Domain.models.DetalleExamenEscrito;
import so.examenesacademicos.Domain.models.DetalleExamenPractico;
import so.examenesacademicos.Domain.models.Examen;
import so.examenesacademicos.Domain.models.ExamenEscrito;
import so.examenesacademicos.Domain.models.ExamenPractico;

/**
 *
 * @author navid
 */
@Service
public class CrearExamenUseCaseImpl implements CrearExamenUseCase {
    private final ExamenRepositoryPort examenRepo;
    private final CursoRepositoryPort cursoRepo;
    private final TemaRepositoryPort temaRepo;

    public CrearExamenUseCaseImpl(ExamenRepositoryPort examenRepo,
                                  CursoRepositoryPort cursoRepo,
                                  TemaRepositoryPort temaRepo) {
        this.examenRepo = examenRepo;
        this.cursoRepo = cursoRepo;
        this.temaRepo = temaRepo;
    }

    @Override
    public Examen crearExamen(crearExamenRequest request, String emailProfesor) {
        // 1. validar que el profesor pertenece al curso
        if (!cursoRepo.profesorPerteneceAlCurso(emailProfesor, request.id_curso())) {
            throw new RuntimeException("Profesor no asignado al curso.");
        }

        // 2. validar temas seleccionados pertenecen a la asignatura/curso
        if (request.temasIds() != null) {
            for (Integer idTema : request.temasIds()) {
                if (!temaRepo.existeTemaEnAsignatura(idTema, request.id_curso())) {
                    throw new RuntimeException("Tema " + idTema + " no pertenece al curso/asignatura.");
                }
            }
        }

        // 3. construir dominio
        String tipo = request.tipo().toUpperCase();
        ExamenEscrito escrito = null;
        ExamenPractico practico = null;

        if ("ESCRITO".equals(tipo)) {
            // aplicar ponderación 80/20 — esto puedes almacenarlo como regla o en la entidad
            escrito = new ExamenEscrito(null, request.duracion_min(), 
                request.detallesEscrito() == null ? null :
                request.detallesEscrito().stream().map(d ->
                    new DetalleExamenEscrito(null, d.tipo_pregunta(), d.cantidad_preguntas(), d.puntaje_total())
                ).collect(Collectors.toList())
            );
        } else if ("PRACTICO".equals(tipo)) {
            practico = new ExamenPractico(null, request.herramientas(),
                request.detallesPractico() == null ? null :
                request.detallesPractico().stream().map(d ->
                    new DetalleExamenPractico(null, d.componente(), d.peso(), d.observacion())
                ).collect(Collectors.toList())
            );
        } else {
            throw new IllegalArgumentException("Tipo de examen inválido");
        }

        Examen examen = new Examen(null, tipo, request.nombre(), request.fecha() == null ? new Date() : request.fecha(),
                request.id_curso(), escrito, practico,
                request.temasIds());

        // 4. persistir vía puerto
        return examenRepo.guardarExamen(examen);
    }
}
