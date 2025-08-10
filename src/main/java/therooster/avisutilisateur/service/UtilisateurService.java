package therooster.avisutilisateur.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import therooster.avisutilisateur.entity.Role;
import therooster.avisutilisateur.entity.Utilisateur;
import therooster.avisutilisateur.entity.Validation;
import therooster.avisutilisateur.enums.TypeDeRole;
import therooster.avisutilisateur.repository.RoleRepository;
import therooster.avisutilisateur.repository.UtilisateurRepository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor


public class UtilisateurService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;
    private final ValidationService validationService;


    public void inscription(Utilisateur utilisateur) {

        if (!utilisateur.getEmail().contains("@") || !utilisateur.getEmail().contains(".")) {
            throw new RuntimeException("Email invalid");
        }

        var mdpCrypt = passwordEncoder.encode(utilisateur.getPassword());
        utilisateur.setMdp(mdpCrypt);

        var optionalUser = utilisateurRepository.findByEmail(utilisateur.getEmail());

        if (optionalUser.isPresent()) {
            throw new RuntimeException("Email already in use");
        }

        Role role = roleRepository.findByLibelle(TypeDeRole.UTILISATEUR)
                .orElseGet(() -> {
                    Role newRole = new Role();
                    newRole.setLibelle(TypeDeRole.UTILISATEUR);
                    return roleRepository.save(newRole); // Sauvegarde explicite
                });
        utilisateur.setRole(role);

        var user = this.utilisateurRepository.save(utilisateur);
        this.validationService.enregistrer(user);
    }

    public void activation(Map<String, String> activation) {
        Validation validation = this.validationService.lireEnFonctionDuCode(activation.get("code"));
        if (!Instant.now().isBefore(validation.getExpiration())) {
            throw new RuntimeException("Activation code expired");
        }
        var utilisateurAActiver = this.utilisateurRepository.findById(validation.getUtilisateur().getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        utilisateurAActiver.setActif(true);
        this.utilisateurRepository.save(utilisateurAActiver);
    }

    @Override
    public Utilisateur loadUserByUsername(String email) throws UsernameNotFoundException {
        return this.utilisateurRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void modifierMotDePasse(Map<String, String> params) {
        Utilisateur utilisateur = this.loadUserByUsername(params.get("email"));

        this.validationService.enregistrer(utilisateur);
    }

    public void nouveauMotDePasse(Map<String, String> params) {
        Utilisateur utilisateur = this.loadUserByUsername(params.get("email"));
        Validation validation = this.validationService.lireEnFonctionDuCode(params.get("code"));
        if (validation.getUtilisateur().getEmail().equals(utilisateur.getEmail())) {
            String mdpCrypt = this.passwordEncoder.encode(params.get("password"));
            utilisateur.setMdp(mdpCrypt);
            this.utilisateurRepository.save(utilisateur);
        }
    }

    public List<Utilisateur> liste() {
        Iterable<Utilisateur> utilisateurIterable = this.utilisateurRepository.findAll();
        List<Utilisateur> utilisateurList = new ArrayList<>();
        for (Utilisateur utilisateur : utilisateurIterable) {
            utilisateurList.add(utilisateur);
        }
        return utilisateurList;
    }
}
