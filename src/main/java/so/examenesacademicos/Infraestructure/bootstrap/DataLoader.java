/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.bootstrap;

import org.springframework.boot.CommandLineRunner;
import so.examenesacademicos.Application.ports.out.AuthUsuarioPort;

/**
 *
 * @author navid
 */
public class DataLoader implements CommandLineRunner {
    private final AuthUsuarioPort authUsuarioPort;

    public DataLoader(AuthUsuarioPort authUsuarioPort) { 
        this.authUsuarioPort = authUsuarioPort; 
    }
    

    @Override
    public void run(String... args) throws Exception {
        // admin (no existe tabla) -> usuario en memoria
        authUsuarioPort.guardarPassword("admin@uni.edu", "admin123", "ADMIN");
        System.out.println("Admin creado: admin@uni.edu / admin123");
    }
}
