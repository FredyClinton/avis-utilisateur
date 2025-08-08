package therooster.avisutilisateur.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import therooster.avisutilisateur.entity.Role;
import therooster.avisutilisateur.enums.TypeDeRole;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByLibelle(TypeDeRole libelle);
}
