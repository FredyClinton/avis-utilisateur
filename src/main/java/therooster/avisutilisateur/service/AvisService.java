package therooster.avisutilisateur.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import therooster.avisutilisateur.entity.Avis;
import therooster.avisutilisateur.entity.Utilisateur;
import therooster.avisutilisateur.repository.AvisRepository;

@Service
@RequiredArgsConstructor
public class AvisService {
    private final AvisRepository avisRepository;

    public Avis creer(Avis avis) {
        Utilisateur utilisateur = (Utilisateur) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        avis.setUtilisateur(utilisateur);
        return avisRepository.save(avis);
    }

    public Iterable<Avis> liste() {
        return this.avisRepository.findAll();

    }
}
