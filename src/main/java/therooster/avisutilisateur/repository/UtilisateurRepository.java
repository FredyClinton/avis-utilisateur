package therooster.avisutilisateur.repository;

import org.springframework.data.repository.CrudRepository;
import therooster.avisutilisateur.entity.Utilisateur;

import java.util.Optional;

public interface UtilisateurRepository extends CrudRepository<Utilisateur, Integer> {
    Optional<Utilisateur> findByEmail(String email);
}
