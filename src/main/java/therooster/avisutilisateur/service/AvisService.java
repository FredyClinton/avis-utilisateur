package therooster.avisutilisateur.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import therooster.avisutilisateur.entity.Avis;
import therooster.avisutilisateur.repository.AvisRepository;

@Service
@RequiredArgsConstructor
public class AvisService {
    private final AvisRepository avisRepository;

    public  Avis creer(Avis avis) {
       return avisRepository.save(avis);
    }
}
