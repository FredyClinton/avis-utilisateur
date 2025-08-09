package therooster.avisutilisateur.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import therooster.avisutilisateur.entity.Utilisateur;
import therooster.avisutilisateur.service.UtilisateurService;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

@Service
@RequiredArgsConstructor
public class JwtService {
    private final UtilisateurService utilisateurService;
    @Value("${app.secret-key}")
    private String encryptioKey;

    public Map<String, String> generate(String username) {
        Utilisateur utilisateur = this.utilisateurService.loadUserByUsername(username);
        return this.generateJWT(utilisateur);
    }

    private Map<String, String> generateJWT(Utilisateur utilisateur) {
        final long currentTime = System.currentTimeMillis();
        final long expirationTime = currentTime + TimeUnit.MINUTES.toMillis(30);


        Map<String, Object> claims = Map.of(
                "nom", utilisateur.getNom(),
                "email", utilisateur.getEmail(),
                Claims.EXPIRATION, new Date(expirationTime),
                Claims.SUBJECT, utilisateur.getEmail()
        );


        var bearer = Jwts.builder()
                .issuedAt(new Date(currentTime))
                .expiration(new Date(expirationTime))
                .subject(utilisateur.getEmail())
                .claims(claims)
                .signWith(getKey(), Jwts.SIG.HS256)
                .compact();

        return Map.of("bearer", bearer);
    }

    private SecretKey getKey() {
        final byte[] decoder = Decoders.BASE64.decode(encryptioKey);
        return Keys.hmacShaKeyFor(decoder);
    }


    public String extractUsername(String token) {
        return getClaims(token, Claims::getSubject);
    }

    public boolean isTokenExpired(String token) {

        Date expiration = getExpirationDateFromToken(token);

        return expiration.before(new Date());
    }

    private Date getExpirationDateFromToken(String token) {
        return this.getClaims(token, Claims::getExpiration);
    }

    //methode generique qui recupère toutes une claim souhaité
    private <T> T getClaims(String token, Function<Claims, T> function) {
        Claims claims = getAllClaims(token);
        return function.apply(claims);
    }

    // methode pour recupere toutes les claims du token
    private Claims getAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(this.getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}










