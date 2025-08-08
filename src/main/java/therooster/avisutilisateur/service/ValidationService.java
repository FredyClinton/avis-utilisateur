package therooster.avisutilisateur.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import therooster.avisutilisateur.entity.Utilisateur;
import therooster.avisutilisateur.entity.Validation;
import therooster.avisutilisateur.repository.ValidationRepository;

import java.time.Instant;
import java.util.Random;

import static java.time.temporal.ChronoUnit.MINUTES;

@Service
@RequiredArgsConstructor
public class ValidationService {
    private final ValidationRepository validationRepository;
    private final NotificationService notificationService;


    public void enregistrer(Utilisateur utilisateur) {
        Validation validation = new Validation();
        validation.setUtilisateur(utilisateur);


        var creation = Instant.now();
        validation.setCreation(creation);
        var expiration = creation.plus(30, MINUTES);
        validation.setExpiration(expiration);

        Random random = new Random();
        int randomInteger = random.nextInt(999999);
        String code = String.format("%06d", randomInteger);
        validation.setCode(code);

        this.validationRepository.save(validation);
        this.notificationService.envoyer(validation);

    }

    public Validation lireEnFonctionDuCode(String code) {
        return this.validationRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Code invalide"));
    }
}
