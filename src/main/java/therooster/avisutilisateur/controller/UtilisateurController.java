package therooster.avisutilisateur.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import therooster.avisutilisateur.entity.Utilisateur;
import therooster.avisutilisateur.service.UtilisateurService;

import java.net.URI;
import java.util.Map;

@Slf4j
@RestController
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    @PostMapping(path = "/inscription")
    public ResponseEntity<Void> inscription(@RequestBody Utilisateur utilisateur) {

        this.utilisateurService.inscription(utilisateur);
        return ResponseEntity.created(URI.create("")).build();
    }

    @PostMapping(path = "/activation")
    public ResponseEntity<Void> activation(@RequestBody Map<String, String> activation) {

        this.utilisateurService.activation(activation);
        return ResponseEntity.ok().build();
    }
}
