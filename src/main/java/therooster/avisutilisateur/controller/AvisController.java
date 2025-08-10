package therooster.avisutilisateur.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;
import therooster.avisutilisateur.dto.CreerAvisDto;
import therooster.avisutilisateur.dto.GetAvisResponse;
import therooster.avisutilisateur.entity.Avis;
import therooster.avisutilisateur.service.AvisService;

import java.net.URI;
import java.util.List;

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

    @PreAuthorize("hasAnyAuthority('ROLE_ADMINISTRATEUR')")
    @GetMapping
    public ResponseEntity<List<Avis>> getAll() {
        return ResponseEntity.ok(this.avisService.liste());
    }

    @GetMapping(path = "/{requestedId}")
    public ResponseEntity<GetAvisResponse> getAvisById(@PathVariable Integer requestedId) {
        Avis avis = this.avisService.lireAvisById(requestedId);
        GetAvisResponse responseBody = new GetAvisResponse(
                avis.getId(),
                avis.getMessage(),
                avis.getStatus()
        );
        return ResponseEntity.ok(responseBody);
    }

}
