/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.adapters;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import so.examenesacademicos.Application.ports.out.AuthUsuarioPort;

/**
 *
 * @author navid
 */
public class InMemoryAuthUsuarioAdapter implements AuthUsuarioPort {
    private final Map<String,String> passwords = new ConcurrentHashMap<>();
    private final Map<String,String> roles = new ConcurrentHashMap<>();

    @Override
    public void guardarPassword(String email, String password, String rol) {
        passwords.put(email, password);
        roles.put(email, rol);
    }

    @Override
    public String obtenerPassword(String email) {
        return passwords.get(email);
    }

    @Override
    public String obtenerRol(String email) {
        return roles.get(email);
    }
}
