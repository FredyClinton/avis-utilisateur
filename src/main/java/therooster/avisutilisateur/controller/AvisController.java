package therooster.avisutilisateur.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;
import therooster.avisutilisateur.dto.CreerAvisDto;
import therooster.avisutilisateur.entity.Avis;
import therooster.avisutilisateur.service.AvisService;

import java.net.URI;

@RestController
@RequestMapping("/api/avis")
@RequiredArgsConstructor
public class AvisController {

    private final AvisService avisService;

    @PostMapping
    public ResponseEntity<Void> creer(@RequestBody CreerAvisDto creerAvisDto, UriComponentsBuilder ucb) {

        var newAvis = new Avis(null, creerAvisDto.message(), creerAvisDto.status(), null);

        var savedAvis = this.avisService.creer(newAvis);
        URI locationOfNewCashCard = ucb
                .path("api/avis/{id}")
                .buildAndExpand(savedAvis.getId())
                .toUri();

        return ResponseEntity.created(locationOfNewCashCard).build();

    }

}
