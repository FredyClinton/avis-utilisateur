package therooster.avisutilisateur.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import therooster.avisutilisateur.entity.RefreshToken;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
}
