/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import so.examenesacademicos.Application.dto.crearExamenRequest;
import so.examenesacademicos.Application.ports.in.CrearExamenUseCase;
import so.examenesacademicos.Domain.models.Examen;

/**
 *
 * @author navid
 */
@RestController
@RequestMapping("/api/examen")
public class ExamenController {
    private final CrearExamenUseCase crearExamenUseCase;

    public ExamenController(CrearExamenUseCase crearExamenUseCase) {
        this.crearExamenUseCase = crearExamenUseCase;
    }

    @PostMapping("/crear")
    @PreAuthorize("hasRole('PROFESOR')")
    public ResponseEntity<?> crearExamen(@RequestBody crearExamenRequest request, Authentication auth) {
     
        String emailProfesor = auth.getUsername();
        Examen examen = crearExamenUseCase.crearExamen(request, emailProfesor);
        return ResponseEntity.ok(examen);
    }
}
