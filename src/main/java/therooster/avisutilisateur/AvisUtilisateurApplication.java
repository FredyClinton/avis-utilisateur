package therooster.avisutilisateur;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication()
public class AvisUtilisateurApplication {

    public static void main(String[] args) {
        SpringApplication.run(AvisUtilisateurApplication.class, args);
    }

}
