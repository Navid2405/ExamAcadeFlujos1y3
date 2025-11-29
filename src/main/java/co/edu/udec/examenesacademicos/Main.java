package co.edu.udec.examenesacademicos;

import co.edu.udec.examenesacademicos.application.port.in.crearAlumnoUseCase;
import co.edu.udec.examenesacademicos.application.port.in.crearProfesorUseCase;
import co.edu.udec.examenesacademicos.application.port.in.loginUseCase;
import co.edu.udec.examenesacademicos.application.port.out.*;
import co.edu.udec.examenesacademicos.application.service.crearAlumnoService;
import co.edu.udec.examenesacademicos.application.service.crearExamenService;
import co.edu.udec.examenesacademicos.application.service.crearProfesorService;
import co.edu.udec.examenesacademicos.application.service.loginService;
import co.edu.udec.examenesacademicos.domain.model.Examen;
import co.edu.udec.examenesacademicos.domain.model.Profesor;
import co.edu.udec.examenesacademicos.domain.model.TipoExam;
import co.edu.udec.examenesacademicos.domain.valueobjects.apellido;
import co.edu.udec.examenesacademicos.domain.valueobjects.email;
import co.edu.udec.examenesacademicos.domain.valueobjects.nombre;
import co.edu.udec.examenesacademicos.domain.valueobjects.telefono;
import co.edu.udec.examenesacademicos.infrastructure.adapters.output.persistence.*;
import co.edu.udec.examenesacademicos.infrastructure.ui.VentanaPrincipal;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/examenesparcial";
        String user = "Navid";
        String password = "123";

        Conexionbd conexionbd = new Conexionbd(url, user, password);
        ProfesorPort profesorPort= new ProfesorAdapter(conexionbd);
        crearProfesorUseCase crearProfesorUseCase = new crearProfesorService(profesorPort);
        
        
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        

        try {
            buscarPorEmailPort buscarPorEmailPort = new BuscarxEmailAdapter(conexionbd);
            loginUseCase loginUseCase = new loginService(buscarPorEmailPort);

           
            Object user1 = loginUseCase.login("navid@gmail.com", "1234");

            if (user1 != null) {
                System.out.println("Usuario logueado exitosamente");
                System.out.println("Tipo de usuario: " + user1.getClass().getSimpleName());

                
                if (user1 instanceof Profesor) {
                    Profesor profesor = (Profesor) user1;
                    System.out.println("Bienvenido Profesor: " + profesor.getNombre() + " " + profesor.getApellido());
                    continuarConFlujoExamenes(conexionbd, profesor.getId_profesor());
                }
            } else {
                System.out.println("Usuario no encontrado o credenciales incorrectas");
                // Podemos crear un profesor de prueba si no existe
                crearProfesorDePrueba(conexionbd);
            }

        } catch (Exception e) {
            System.out.println("Error en login: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void continuarConFlujoExamenes(Conexionbd conexionbd, int idProfesor) {
        try {
            // Inicialización de adapters
            ExamenPort examenPort = new ExamenAdapter(conexionbd);
            relacionExamTemaPort relacionPort = new RelacionExamTemaAdapter(conexionbd);
            buscarAsigPort buscarAsigPort = new AsignaturaAdapter(conexionbd);
            buscarTemaPorAsigPort temasPort = new TemaAdapter(conexionbd);

            
            crearExamenService examenService = new crearExamenService(examenPort, relacionPort);

            
            int idAsignatura = 1; 

            
            if (!buscarAsigPort.validarProfesorEnAsignatura(idProfesor, idAsignatura)) {
                System.out.println("Error: El profesor no está asignado a esta asignatura");
                System.out.println("Asignando profesor a la asignatura...");
                // Aquí podrías agregar lógica para asignar el profesor a la asignatura
                return;
            }

            
            var temasDisponibles = temasPort.buscarPorAsignatura(idAsignatura);
            System.out.println("Temas disponibles: " + temasDisponibles.size());

            if (temasDisponibles.isEmpty()) {
                System.out.println("No hay temas disponibles para esta asignatura");
                return;
            }

          
            List<Integer> temasSeleccionados = Arrays.asList(1, 2);

            Examen examen = new Examen(
                    idProfesor,
                    idAsignatura,
                    TipoExam.ESCRITO,
                    LocalDate.now(),
                    temasSeleccionados
            );

            int idExamenCreado = examenService.crearExamen(examen);
            System.out.println("Examen creado con ID: " + idExamenCreado);
            System.out.println("Ponderaciones: Escrito=" + examen.ponderacionEscrito() +
                    ", Práctico=" + examen.ponderacionPractico());

        } catch (Exception e) {
            System.out.println("Error creando examen: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void crearProfesorDePrueba(Conexionbd conexionbd) {
        try {
            System.out.println("Creando profesor de prueba...");

            ProfesorPort profesorPort = new ProfesorAdapter(conexionbd);
            crearProfesorUseCase crearProfesorUseCase = new crearProfesorService(profesorPort);

            
            
            Profesor profesorPrueba = new Profesor(
                new nombre("Navid"),  // Ajusta según tus value objects
                new apellido("Test"),
                new email("navid@gmail.com"),
                new telefono("123456789"),
                1, // id_departamento
                "1234"
            );
            System.out.println("Profesor de prueba creado con ID: " + profesorPrueba.getId_profesor());
            

        } catch (Exception e) {
            System.out.println("Error creando profesor de prueba: " + e.getMessage());
        }

    }
}