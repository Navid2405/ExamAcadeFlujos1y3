/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Application.usecase;

import org.springframework.stereotype.Service;
import so.examenesacademicos.Application.dto.LoginRequest;
import so.examenesacademicos.Application.ports.in.LoginUseCase;
import so.examenesacademicos.Application.ports.out.AuthUsuarioPort;
import so.examenesacademicos.Infraestructure.security.JwtProvedor;

/**
 *
 * @author navid
 */
@Service
public class LoginUseCaseImpl implements LoginUseCase{
    private final AuthUsuarioPort authUsuarioPort;
    private final JwtProvedor jwtProvedor;
    
     public LoginUseCaseImpl(AuthUsuarioPort authUserPort, JwtProvedor jwtProvedor) {
        this.authUsuarioPort = authUserPort;
        this.jwtProvedor = jwtProvedor;
    }

    @Override
    public String login(LoginRequest request) {
        String pwd = authUsuarioPort.obtenerPassword(request.email());
        
        if (pwd == null) throw new RuntimeException("Usuario no encontrado");
        if (!pwd.equals(request.password())) throw new RuntimeException("Credenciales inválidas");
        String rol = authUsuarioPort.obtenerRol(request.email());
        return jwtProvedor.generarToken(request.email(), rol);
    }
}
