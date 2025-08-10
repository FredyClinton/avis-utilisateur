package therooster.avisutilisateur.controller;


import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import therooster.avisutilisateur.entity.Utilisateur;
import therooster.avisutilisateur.service.UtilisateurService;

import java.util.List;

@Slf4j
@RestController
@AllArgsConstructor
public class UtilisateurController {
    private final UtilisateurService utilisateurService;

    @PreAuthorize("hasAuthority('ADMINISTRATEUR_READ')")
    @GetMapping(path = "/api/utilisateurs")
    public ResponseEntity<List<Utilisateur>> getAll() {
        return ResponseEntity.ok(this.utilisateurService.liste());
    }

}
