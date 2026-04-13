package copernic.cat.easytraza;

import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.enums.UsuariRol;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import copernic.cat.easytraza.repository.UsuariRepository;

@SpringBootApplication
public class EasytrazaApplication {

    public static void main(String[] args) {
        SpringApplication.run(EasytrazaApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(UsuariRepository repo) {
        return args -> {

            if (repo.count() == 0) {

                repo.save(new Usuari("Rafa Morante", UsuariRol.ADMIN));
                repo.save(new Usuari("Ana López", UsuariRol.TREBALLADOR));
                repo.save(new Usuari("Carlos Pérez", UsuariRol.TREBALLADOR));
                repo.save(new Usuari("Lucía Gómez", UsuariRol.TREBALLADOR));

                System.out.println("✅ Usuarios iniciales creados");
            }
        };
    }
}
