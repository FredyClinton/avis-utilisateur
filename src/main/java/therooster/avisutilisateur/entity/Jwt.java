package therooster.avisutilisateur.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "jwt")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Jwt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private boolean desactive;
    private boolean expire;
    private String value;

    @ManyToOne(cascade = {CascadeType.DETACH, CascadeType.MERGE})
    private Utilisateur utilisateur;

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private RefreshToken refreshToken;


}

