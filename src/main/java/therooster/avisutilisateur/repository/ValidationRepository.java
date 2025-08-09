package therooster.avisutilisateur.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import therooster.avisutilisateur.entity.Validation;

import java.time.Instant;
import java.util.Optional;


public interface ValidationRepository extends JpaRepository<Validation, Long> {

    Optional<Validation> findByCode(String code);

    void deleteAllByExpirationBefore(Instant now);
}
