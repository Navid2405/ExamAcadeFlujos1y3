/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.config;

import org.springframework.context.annotation.Bean;
import so.examenesacademicos.Application.ports.out.AlumnoRepositoryPort;
import so.examenesacademicos.Application.ports.out.AuthUsuarioPort;
import so.examenesacademicos.Application.ports.out.ProfesorRepositoryPort;
import so.examenesacademicos.Application.usecase.CrearUsuarioUseCaseImpl;
import so.examenesacademicos.Application.usecase.LoginUseCaseImpl;
import so.examenesacademicos.Infraestructure.mappers.AlumnoMapper;
import so.examenesacademicos.Infraestructure.mappers.ProfesorMapper;
import so.examenesacademicos.Infraestructure.security.JwtProvedor;

/**
 *
 * @author navid
 */
public class AppConfig {
    
    @Bean
    public AlumnoMapper alumnoMapper(){ return new AlumnoMapper(); }

    @Bean
    public ProfesorMapper profesorMapper(){ return new ProfesorMapper(); }

    @Bean
    public CrearUsuarioUseCaseImpl crearUsuarioUseCase(AlumnoRepositoryPort alumnoRepo,
                                                      ProfesorRepositoryPort profesorRepo,
                                                      AuthUsuarioPort authUsuarioPort) {
        return new CrearUsuarioUseCaseImpl(alumnoRepo, profesorRepo, authUsuarioPort);
    }

    @Bean
    public LoginUseCaseImpl loginUseCase(AuthUsuarioPort authUsuarioPort, JwtProvedor jwtProvedor) {
        return new LoginUseCaseImpl(authUsuarioPort, jwtProvedor);
    }
}
