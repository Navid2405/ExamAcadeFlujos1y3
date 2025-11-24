/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Application.usecase;

import java.util.Date;
import java.util.UUID;
import org.springframework.stereotype.Service;
import so.examenesacademicos.Application.dto.crearUsuarioRequest;
import so.examenesacademicos.Application.ports.out.AlumnoRepositoryPort;
import so.examenesacademicos.Application.ports.out.AuthUsuarioPort;
import so.examenesacademicos.Application.ports.out.ProfesorRepositoryPort;
import so.examenesacademicos.Domain.models.Alumno;
import so.examenesacademicos.Domain.valueobjects.apellido;
import so.examenesacademicos.Domain.valueobjects.email;
import so.examenesacademicos.Domain.valueobjects.nacimiento;
import so.examenesacademicos.Domain.valueobjects.nombre;
import so.examenesacademicos.Domain.valueobjects.telefono;
import so.examenesacademicos.Application.ports.in.CrearUsuarioUseCase;
import so.examenesacademicos.Domain.models.profesor;

/**
 *
 * @author navid
 */
@Service
public class CrearUsuarioUseCaseImpl implements CrearUsuarioUseCase {
     private final AlumnoRepositoryPort alumnoRepositoryPort;
     private final ProfesorRepositoryPort profesorRepositoryPort;
     private final AuthUsuarioPort authUsuarioPort;
     
     
    public CrearUsuarioUseCaseImpl(AlumnoRepositoryPort alumnoRepositoryPort, ProfesorRepositoryPort profesorRepositoryPort, AuthUsuarioPort authUsuarioPort){
        this.authUsuarioPort= authUsuarioPort;
        this.profesorRepositoryPort= profesorRepositoryPort;
        this.alumnoRepositoryPort = alumnoRepositoryPort;
    }
    
    @Override
    public String crearUsuario(crearUsuarioRequest request){
        String password = UUID.randomUUID().toString().substring(0, 8);
        String tipo= request.rol() == null ? "ALUMNO" : request.rol().toUpperCase();
       
       
        
        if("ALUMNO".equals(tipo) == true){
            nacimiento nac = request.fecha_nacimiento() != null ? new nacimiento(request.fecha_nacimiento()): new nacimiento(new Date());
                    
            Alumno alumno = new Alumno(null,
                    new nombre(request.nombre()),
                    new apellido(request.apellido()),
                    nac,
                    new telefono(request.telefono()),
                    new email(request.email())
             );
            
            alumnoRepositoryPort.guardarAlumno(alumno);
            authUsuarioPort.guardarPassword(request.email(), password, "ALUMNO");
            
        
        }else if("PROFESOR".equals(tipo)){
            profesor profe = new profesor (0, new nombre(request.nombre()),
                                            new apellido(request.apellido()),
                                            new email(request.email()),
                                            new telefono(request.telefono()));
            
            profesorRepositoryPort.guardarProfesor(profe);
            authUsuarioPort.guardarPassword(request.email(), password, "PROFESOR");
        } else {
            throw new IllegalArgumentException("ROl de usuario invalido" + request.rol());
        }
        
        


        return password;
    }
}
