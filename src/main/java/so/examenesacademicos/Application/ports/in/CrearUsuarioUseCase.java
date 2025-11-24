/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Application.ports.in;

import so.examenesacademicos.Application.dto.crearUsuarioRequest;

/**
 *
 * @author navid
 */
public interface CrearUsuarioUseCase {
        
    public String crearUsuario(crearUsuarioRequest request);
}
