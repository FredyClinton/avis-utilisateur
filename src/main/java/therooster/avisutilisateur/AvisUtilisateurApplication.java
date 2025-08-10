package therooster.avisutilisateur;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.crypto.password.PasswordEncoder;
import therooster.avisutilisateur.entity.Role;
import therooster.avisutilisateur.entity.Utilisateur;
import therooster.avisutilisateur.enums.TypeDeRole;
import therooster.avisutilisateur.repository.RoleRepository;
import therooster.avisutilisateur.repository.UtilisateurRepository;

@EnableScheduling
@SpringBootApplication()
@RequiredArgsConstructor
public class AvisUtilisateurApplication implements CommandLineRunner {
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    public static void main(String[] args) {
        SpringApplication.run(AvisUtilisateurApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        var adminExist = this.utilisateurRepository.findByEmail("admin@gmail.com").isPresent();

        if (!adminExist) {
            Role roleAmin = roleRepository.findByLibelle(TypeDeRole.ADMINISTRATEUR)
                    .orElseGet(() -> {
                        Role newRole = new Role();
                        newRole.setLibelle(TypeDeRole.ADMINISTRATEUR);
                        return roleRepository.save(newRole); // Sauvegarde explicite
                    });
            Utilisateur admin = Utilisateur.builder()
                    .actif(true)
                    .nom("admin")
                    .mdp(passwordEncoder.encode("admin"))
                    .email("admin@gmail.com")
                    .role(roleAmin)
                    .build();

            this.utilisateurRepository.save(admin);
        }


        var managerExist = this.utilisateurRepository.findByEmail("manager@gmail.com").isPresent();

        if (!managerExist) {

            Role roleManger = roleRepository.findByLibelle(TypeDeRole.MANAGER)
                    .orElseGet(() -> {
                        Role newRole = new Role();
                        newRole.setLibelle(TypeDeRole.MANAGER);
                        return roleRepository.save(newRole); // Sauvegarde explicite
                    });

            Utilisateur manager = Utilisateur.builder()
                    .actif(true)
                    .nom("manager")
                    .mdp(passwordEncoder.encode("manager"))
                    .email("manager@gmail.com")
                    .role(roleManger)
                    .build();
            this.utilisateurRepository.save(manager);
        }


    }

}
