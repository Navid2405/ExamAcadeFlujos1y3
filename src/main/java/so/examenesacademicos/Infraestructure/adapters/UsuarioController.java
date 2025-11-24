/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import so.examenesacademicos.Application.dto.LoginRequest;
import so.examenesacademicos.Application.dto.crearUsuarioRequest;
import so.examenesacademicos.Application.ports.in.CrearUsuarioUseCase;
import so.examenesacademicos.Application.ports.in.LoginUseCase;

/**
 *
 * @author navid
 */
@RestController
@RequestMapping("/api/user")
public class UsuarioController {
    
    private final CrearUsuarioUseCase crearUsuarioUseCase;
    private final LoginUseCase loginUseCase;

    public UsuarioController(CrearUsuarioUseCase crearUsuarioUseCase, LoginUseCase loginUseCase) {
        this.crearUsuarioUseCase = crearUsuarioUseCase;
        this.loginUseCase = loginUseCase;
    }

   
    @PostMapping("/crear")
    public ResponseEntity<String> crear(@RequestBody crearUsuarioRequest req) {
        String pwd = crearUsuarioUseCase.crearUsuario(req);
        return ResponseEntity.ok("Contraseña generada: " + pwd);
    }

   
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest req) {
        String token = loginUseCase.login(req);
        return ResponseEntity.ok(token);
    }
}
