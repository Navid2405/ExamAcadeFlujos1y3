/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import org.springframework.stereotype.Service;
import so.examenesacademicos.Application.ports.out.AuthUsuarioPort;
import so.examenesacademicos.Infraestructure.entity.AuthUsuarioEntity;

/**
 *
 * @author navid
 */
@Service
public class AuthUsuarioAdapter implements AuthUsuarioPort {
    private final AuthJpaRepository repository;

    public AuthUsuarioAdapter(AuthJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void guardarPassword(String email, String password, String rol) {

        AuthUsuarioEntity entity = repository.findByEmail(email);

        if (entity == null) {
            entity = new AuthUsuarioEntity();
            entity.setEmail(email);
        }

        entity.setPassword(password);
        entity.setRol(rol);

        repository.save(entity);
    }

    @Override
    public String obtenerPassword(String email) {
        AuthUsuarioEntity entity = repository.findByEmail(email);
        return (entity != null) ? entity.getPassword() : null;
    }

    @Override
    public String obtenerRol(String email) {
        AuthUsuarioEntity entity = repository.findByEmail(email);
        return (entity != null) ? entity.getRol() : null;
    }
}
