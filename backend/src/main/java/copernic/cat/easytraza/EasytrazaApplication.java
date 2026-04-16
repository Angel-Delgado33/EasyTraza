package copernic.cat.easytraza;

import copernic.cat.easytraza.entities.Usuari;
import copernic.cat.easytraza.enums.UsuariRol;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import copernic.cat.easytraza.repository.UsuariRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class EasytrazaApplication {

    public static void main(String[] args) {
        SpringApplication.run(EasytrazaApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(UsuariRepository repo, PasswordEncoder encoder) {
        return args -> {

            if (repo.count() == 0) {

                repo.save(new Usuari(
                        "Rafa Morante",
                        "admin@easytraza.com",
                        encoder.encode("1234"),
                        UsuariRol.ADMIN
                ));

                repo.save(new Usuari(
                        "Ana López",
                        "ana@easytraza.com",
                        encoder.encode("1234"),
                        UsuariRol.TREBALLADOR
                ));

                repo.save(new Usuari(
                        "Carlos Pérez",
                        "carlos@easytraza.com",
                        encoder.encode("1234"),
                        UsuariRol.TREBALLADOR
                ));

                repo.save(new Usuari(
                        "Lucía Gómez",
                        "lucia@easytraza.com",
                        encoder.encode("1234"),
                        UsuariRol.TREBALLADOR
                ));

                System.out.println("Usuarios iniciales creados");
            }
        };
    }
}
