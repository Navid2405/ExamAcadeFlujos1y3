/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package so.examenesacademicos.Application.ports.out;

/**
 *
 * @author navid
 */
public interface CursoRepositoryPort {
    boolean profesorPerteneceAlCurso(String emailProfesor, Integer idCurso);

}
