package therooster.avisutilisateur.controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import therooster.avisutilisateur.dto.AuthenticationDTO;
import therooster.avisutilisateur.entity.Utilisateur;
import therooster.avisutilisateur.security.JwtService;
import therooster.avisutilisateur.service.UtilisateurService;

import java.net.URI;
import java.util.Map;

@Slf4j
@RestController
@AllArgsConstructor
//@RequestMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
public class UtilisateurController {

    private AuthenticationManager authenticationManager;
    private UtilisateurService utilisateurService;
    private JwtService jwtService;


    @PostMapping(path = "/inscription")
    public ResponseEntity<Void> inscription(@RequestBody Utilisateur utilisateur) {

        this.utilisateurService.inscription(utilisateur);
        return ResponseEntity.created(URI.create("")).build();
    }

    @PostMapping(path = "/activation")
    public ResponseEntity<Void> activation(@RequestBody Map<String, String> activation) {

        this.utilisateurService.activation(activation);
        return ResponseEntity.noContent().build();
    }

    @PostMapping(path = "/connexion")
    public ResponseEntity<Map<String, String>> connexion(@RequestBody AuthenticationDTO dto) {
        final Authentication authenticate = authenticationManager
                .authenticate(
                        new UsernamePasswordAuthenticationToken(
                                dto.username(),
                                dto.password()
                        )
                );
        log.info("result {}", authenticate.isAuthenticated());
        if (authenticate.isAuthenticated()) {
            var token = jwtService.generate(dto.username());
            return ResponseEntity.ok(token);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping(path = "/deconnexion")
    public ResponseEntity<Void> deconnexion() {
        // TODO: implement response entity
        this.jwtService.deconnexion();
        return ResponseEntity.noContent().build();
    }

    @PostMapping(path = "/change-password")
    public ResponseEntity<Void> modifierMotDePasse(@RequestBody Map<String, String> email) {
        // TODO: implement methode
        this.utilisateurService.modifierMotDePasse(email);
        return ResponseEntity.noContent().build();
    }

    @PostMapping(path = "/new-password")
    public ResponseEntity<Void> nouveauMotDePasse(@RequestBody Map<String, String> email) {
        // TODO: implement methode
        this.utilisateurService.nouveauMotDePasse(email);
        return ResponseEntity.noContent().build();
    }

    @PostMapping(path = "/refresh-token")
    public @ResponseBody Map<String, String> refreshToken(@RequestBody Map<String, String> params) {
        // TODO: implement methode
        return this.jwtService.refreshToken(params);
    }
}
