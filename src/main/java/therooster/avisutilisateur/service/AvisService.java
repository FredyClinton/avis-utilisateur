package therooster.avisutilisateur.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import therooster.avisutilisateur.entity.Avis;
import therooster.avisutilisateur.entity.Utilisateur;
import therooster.avisutilisateur.repository.AvisRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AvisService {
    private final AvisRepository avisRepository;

    public Avis creer(Avis avis) {
        Utilisateur utilisateur = (Utilisateur) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        avis.setUtilisateur(utilisateur);
        return avisRepository.save(avis);
    }

    public List<Avis> liste() {
        Iterable<Avis> avisRepositoryAll = this.avisRepository.findAll();
        List<Avis> avisListe = new ArrayList<>();
        for (Avis avis : avisRepositoryAll) {

            avisListe.add(avis);
        }
        return avisListe;

    }

    public Avis lireAvisById(Integer requestedId) {
        return this.avisRepository.findById(requestedId).orElseThrow(
                () -> new EntityNotFoundException("not found")
        );
    }
}
