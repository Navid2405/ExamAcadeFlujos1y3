/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package so.examenesacademicos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 *
 * @author navid
 */
@SpringBootApplication
public class ExamenesAcademicos {

    public static void main(String[] args) {
            SpringApplication.run(ExamenesAcademicos.class, args);
            System.out.println("Iniciado de manera correcta");
    }
}
