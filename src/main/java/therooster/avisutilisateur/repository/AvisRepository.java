package therooster.avisutilisateur.repository;

import org.springframework.data.repository.CrudRepository;
import therooster.avisutilisateur.entity.Avis;

public interface AvisRepository extends CrudRepository<Avis, Integer> {
}
